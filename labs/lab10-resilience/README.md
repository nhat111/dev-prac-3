# Lab 10 — Resilience Patterns (Day 20, ~150–240')

Làm trong `order-service` (+ consumer của Day 18). Có thể dùng Resilience4j, nhưng **Task 1 phải tự viết trước** (đã có nền từ `lab03 RetryExecutor`).

## Tasks
1. **Retry with exponential backoff + full jitter** khi gọi `payment-gateway` giả lập (WireMock/MockWebServer: lỗi 503 ngẫu nhiên, đôi khi chậm 5s).
   - Chỉ retry lỗi transient (5xx, timeout), **không** retry 4xx. Có timeout cho mỗi attempt.
2. **Circuit breaker** (Resilience4j): failure rate 50% / window 20 call → OPEN 30s → HALF_OPEN. Fallback: order `PAYMENT_PENDING` thay vì lỗi 500. Expose state qua actuator.
3. **Idempotent API**: `POST /api/v1/orders` nhận header `Idempotency-Key`; gửi lại cùng key → trả lại kết quả cũ, không tạo order mới; cùng key khác body → 422. Xử lý 2 request cùng key **đồng thời**.
4. **Idempotent consumer**: bảng `processed_messages(message_id PK, processed_at)` insert **trong cùng transaction** với thay đổi nghiệp vụ. Test: gửi cùng message 2 lần (và song song) → side effect 1 lần.
5. **Handle duplicate + poison message**: message parse lỗi → không retry vô hạn → DLQ ngay.

## Test bắt buộc
- WireMock scenario: 503, 503, 200 → thành công sau 3 attempt, tổng thời gian nằm trong khoảng backoff kỳ vọng.
- CB chuyển OPEN sau ngưỡng; call khi OPEN không chạm downstream.
- Duplicate message test.

## Câu hỏi
- Retry ở consumer SQS (visibility timeout) + retry trong code → tổng số lần gọi payment là bao nhiêu?
- Idempotency key lưu bao lâu? Lưu Redis hay DB — trade-off?
