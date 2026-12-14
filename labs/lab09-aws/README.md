# Lab 09 — AWS Integration (Day 18, ~300')

```bash
cd labs/lab09-aws && docker compose up -d
export AWS_ACCESS_KEY_ID=test AWS_SECRET_ACCESS_KEY=test AWS_DEFAULT_REGION=ap-southeast-1
alias awsl='aws --endpoint-url=http://localhost:4566'
```
Code Java đặt trong `order-service` (AWS SDK v2 hoặc Spring Cloud AWS) — cấu hình endpoint override qua profile `local`.

## Tasks
1. **Hạ tầng bằng script** (`setup.sh`): queue `order-events` (Standard) + DLQ (`maxReceiveCount=3`), queue `payment-commands.fifo`, bucket `invoices`.
2. **Producer**: khi order CONFIRMED → gửi message (kèm attribute `traceId`, `eventType`). Batch send khi có nhiều.
3. **Consumer**: long polling, xử lý, **chỉ delete khi thành công**; lỗi → để visibility timeout hết hạn. Chứng minh message lỗi vào DLQ sau 3 lần.
   - Consumer xử lý lâu hơn visibility timeout → tái hiện duplicate, rồi fix bằng `ChangeMessageVisibility` (heartbeat).
4. **FIFO**: gửi 5 lệnh cho cùng `MessageGroupId=customer-1` → chứng minh thứ tự; thử dedup id trùng.
5. **Lambda** (Java 21): trigger khi có file upload vào `invoices` → ghi log/metadata. Bonus: Lambda consume SQS với `ReportBatchItemFailures`.
6. **IAM** (`iam/`): viết policy least-privilege cho consumer (chỉ `ReceiveMessage/DeleteMessage/ChangeMessageVisibility` trên đúng ARN), role + trust policy cho ECS task, và 1 kịch bản `sts assume-role` cross-account (giấy tờ — giải thích).

## Câu hỏi
- Tại sao không nên bắt exception rồi vẫn delete message?
- Payload > 256KB thì làm sao?
- LocalStack khác AWS thật ở những điểm nào cần cẩn thận (IAM không enforce mặc định!)?
