# Lab 08 — Microservices Migration (Day 16, ~180–300')

Tách `order-service` (monolith) thành:
- **order-service**: nhận order, trạng thái `PENDING → CONFIRMED | CANCELLED`
- **inventory-service**: sở hữu bảng stock (DB riêng — schema riêng là đủ)

## Yêu cầu
1. Giao tiếp **async**: `OrderCreated` → inventory reserve → `StockReserved` / `StockRejected` → order cập nhật trạng thái (Saga choreography).
   Broker: tuỳ chọn RabbitMQ / Kafka / **SQS qua LocalStack** (khuyến nghị — tái dùng ở Day 18). Tạo `docker-compose.yml` ở thư mục này.
2. **Transactional Outbox** ở order-service (bảng `outbox` + publisher polling) — không publish message trực tiếp trong transaction.
3. Consumer phải idempotent (xử lý trùng message) — bản đơn giản, Day 20 sẽ làm kỹ.
4. API trả `202 Accepted` + `GET /orders/{id}` để client poll trạng thái.
5. Event schema có `eventId`, `eventType`, `occurredAt`, `version`, `payload`.

## SUBMISSION phải có
- Sequence diagram happy path + nhánh hết hàng.
- Điều gì xảy ra nếu inventory-service down 10 phút? Nếu outbox publisher chết sau khi gửi nhưng trước khi đánh dấu sent?
- Bạn có thực sự khuyên tách service này trong dự án thật không? (phản biện chính bạn)
