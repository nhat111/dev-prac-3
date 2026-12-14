# Lab 09 — AWS Integration (Day 18, ~300')

> 💸 **Lab này chạy free 100% trên máy local, không cần tài khoản AWS hay thẻ tín dụng.**
> AWS được giả lập bằng LocalStack (Docker). Code Java vẫn dùng AWS SDK thật, chỉ khác endpoint → lên AWS thật chỉ cần bỏ endpoint override.

## Setup (LocalStack — mặc định)
```bash
cd labs/lab09-aws && docker compose up -d
export AWS_ACCESS_KEY_ID=test AWS_SECRET_ACCESS_KEY=test AWS_DEFAULT_REGION=ap-southeast-1
alias awsl='aws --endpoint-url=http://localhost:4566'      # hoặc cài `awscli-local` (lệnh awslocal)
awsl sqs list-queues                                       # kiểm tra chạy OK
```
Code Java đặt trong `order-service` (AWS SDK v2 hoặc Spring Cloud AWS), cấu hình endpoint bằng **profile `local`**, không hardcode:
```yaml
# application-local.yml (gợi ý)
spring.cloud.aws:
  endpoint: http://localhost:4566
  region.static: ap-southeast-1
  credentials: { access-key: test, secret-key: test }
```

### Giới hạn của bản free — cần biết để không học sai
| Dịch vụ | Mức giả lập | Ảnh hưởng tới bài |
|---------|------------|-------------------|
| SQS (Standard/FIFO, DLQ, visibility) | Tốt | Làm đầy đủ |
| S3 + event notification | Tốt | Làm đầy đủ |
| Lambda (Java 21) | Chạy thật trong container (cần Docker socket — đã mount) | Lần đầu chạy chậm do pull image runtime |
| IAM / STS | API có, nhưng **KHÔNG enforce quyền** — policy sai vẫn chạy | Phần IAM chấm bằng *review*, không bằng "chạy được" |
| ECS, RDS | Không dùng | Thay bằng docker-compose (app + MySQL) ở Day 22; học lý thuyết ở Day 17 |

### Phương án dự phòng (nếu image LocalStack bắt đăng nhập / pull lỗi)
LocalStack có lộ trình yêu cầu tài khoản (vẫn có gói free) cho image mới; image đang pin `localstack/localstack:3` không bị ảnh hưởng ở thời điểm viết. Nếu gặp vấn đề:
```bash
docker compose -f docker-compose.alt.yml up -d   # ElasticMQ (SQS, port 9324) + S3Mock (S3, port 9090)
```
Bản alt **không có Lambda/IAM** → làm Task 5 dưới dạng Java handler chạy local (gọi `handleRequest` trong unit test với `S3Event` giả) và Task 6 trên giấy.

### (Tuỳ chọn) Chạm AWS thật
AWS Free Tier đủ cho bài nhỏ (SQS/Lambda có hạn mức free) nhưng **cần thẻ để đăng ký**. Nếu làm: tạo **AWS Budget alert $1** trước tiên, dùng IAM user/role riêng, xoá tài nguyên sau khi xong. Không bắt buộc.

## Tasks
1. **Hạ tầng bằng script** (`setup.sh`, idempotent): queue `order-events` (Standard) + DLQ (`maxReceiveCount=3`), queue `payment-commands.fifo`, bucket `invoices`.
2. **Producer**: khi order CONFIRMED → gửi message (attribute `traceId`, `eventType`). Batch send khi có nhiều.
3. **Consumer**: long polling, xử lý, **chỉ delete khi thành công**; lỗi → để visibility timeout hết hạn. Chứng minh message lỗi vào DLQ sau 3 lần.
   - Consumer xử lý lâu hơn visibility timeout → tái hiện duplicate, rồi fix bằng `ChangeMessageVisibility` (heartbeat).
4. **FIFO**: gửi 5 lệnh cùng `MessageGroupId=customer-1` → chứng minh thứ tự; thử deduplication id trùng.
5. **Lambda** (Java 21): trigger khi upload file vào `invoices` → log metadata. Bonus: Lambda consume SQS với `ReportBatchItemFailures`.
6. **IAM** ([`iam/`](iam/), review trên giấy vì không được enforce):
   - `consumer-policy.json`: chỉ `sqs:ReceiveMessage/DeleteMessage/ChangeMessageVisibility/GetQueueAttributes` trên **đúng ARN** queue.
   - `ecs-task-role.json` + `trust-policy.json` (principal `ecs-tasks.amazonaws.com`); giải thích task role vs execution role.
   - `cross-account-assume-role.md`: account A assume role ở account B — trust policy, `sts:ExternalId`, policy phía caller.
   - Với mỗi policy: viết 2 request **phải bị deny** và giải thích vì sao (thay cho việc chạy thật).
7. **Test tự động**: integration test dùng Testcontainers `LocalStackContainer` (producer → consumer → DLQ). Free, chạy được trên GitHub Actions.

## Câu hỏi
- Tại sao không nên bắt exception rồi vẫn delete message?
- Payload > 256KB thì làm sao?
- Những gì "pass trên LocalStack" nhưng có thể fail trên AWS thật? (IAM, quota, latency, eventual consistency của IAM...)
