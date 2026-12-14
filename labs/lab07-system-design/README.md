# Lab 07 — Scalable Order System Design (Day 14, ~180')

## Đề bài
E-commerce flash sale. Viết [`design.md`](design.md) (đã copy template) + ≥2 ADR trong `adr/`.
- 5M user đăng ký, 500k DAU; ngày thường 200 order/phút; **flash sale 20:00: 50k user cùng vào trong 2 phút**, 1000 sản phẩm giảm giá, mỗi sản phẩm 100 cái.
- Yêu cầu: **không oversell**; trang sản phẩm p99 < 200ms; đặt hàng p99 < 1s; thanh toán qua cổng ngoài (chậm, đôi khi lỗi); chịu được mất 1 AZ.
- Ngân sách: team 5 dev, AWS.

## Bắt buộc trả lời trong design
1. Ước lượng: QPS đọc/ghi peak, storage order/năm, số connection DB.
2. Cache gì, ở đâu (CDN/Redis/local), invalidation, chống stampede khi flash sale mở.
3. Chống oversell: DB row lock? Redis `DECR` atomic? queue hoá đơn hàng? — so sánh ≥2 phương án (ADR).
4. Rate limiting: theo user/IP, ở tầng nào; bot protection ở mức ý tưởng.
5. Scale: stateless app + ALB + auto scaling; DB: read replica? partition bảng order theo gì?
6. Failure modes: Redis chết, cổng thanh toán timeout, DB failover 30s.
7. Diagram (Mermaid OK).

> Phản biện sẽ tập trung vào **con số** và **trade-off**, không phải số lượng box trên diagram.

---

## 🔀 Đề biến thể AI (dùng cho [`PLAN-AI.md`](../../PLAN-AI.md) A16)
Thiết kế **AI Support Platform** cho shop trên (dùng cùng template [`design.md`](design.md), ≥2 ADR):
- 500k DAU; ~20k ghi chú/khiếu nại mỗi ngày, peak sau flash sale gấp 10×. Mỗi note: phân loại + tóm tắt + gợi ý câu trả lời có trích dẫn chính sách (RAG).
- LLM: model local (~1–2 request song song/GPU) **và** 1 provider cloud có rate limit theo token/phút, giá theo token, đôi khi lỗi 429/5xx, p99 ~20s.
- Yêu cầu: không mất note; CSKH thấy kết quả < 2 phút ở p95 ngày thường; chi phí cloud ≤ $X/ngày (tự đặt X và tính); không gửi PII ra ngoài.

Bắt buộc trả lời:
1. Ước lượng: token/ngày, request/phút peak, chi phí cloud/ngày, số GPU local cần nếu bỏ cloud.
2. Kiến trúc: API → queue → worker → LLM gateway (rate limit theo token, retry, fallback local↔cloud, cache) → lưu kết quả. Vẽ diagram.
3. Backpressure khi peak 10×: xếp hàng, ưu tiên (HIGH urgency trước?), xuống cấp (chỉ phân loại, bỏ gợi ý trả lời).
4. RAG: index chính sách ở đâu, cập nhật chính sách mới thì re-index thế nào, version tài liệu.
5. Failure modes: provider cloud chết 1h, vector DB chậm, model trả rác hàng loạt (phát hiện bằng metric gì?).
6. ADR gợi ý: local vs cloud vs hybrid; đồng bộ vs async; cache theo hash vs semantic cache.
