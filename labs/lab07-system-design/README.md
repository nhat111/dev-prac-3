# Lab 07 — Scalable Order System Design (Day 14, ~180')

## Đề bài
E-commerce flash sale. Viết `design.md` (đã copy template) + ≥2 ADR trong `adr/`.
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
