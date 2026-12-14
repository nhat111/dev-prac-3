# Unit 5 — Cloud & Infrastructure (Day 17–20)

## Day 17 — AWS Core
1. **SQS**: Standard (at-least-once, best-effort order) vs FIFO (MessageGroupId, deduplication 5', throughput limit). Visibility timeout, `ChangeMessageVisibility`, long polling, batch, message retention, max size 256KB (→ S3 pointer pattern).
2. DLQ & redrive policy (`maxReceiveCount`), redrive về queue gốc; alarm trên DLQ.
3. **S3**: storage class, presigned URL, event notification, consistency model (strong read-after-write từ 2020).
4. **RDS**: Multi-AZ vs read replica, failover, parameter group, RDS Proxy (cho Lambda).
5. **ECS**: Fargate vs EC2, task definition, service, task role vs execution role, ALB health check.
6. **Lambda**: cold start (SnapStart cho Java), concurrency, timeout, SQS event source mapping + partial batch failure.
7. **IAM**: user/role/policy, identity-based vs resource-based policy, `sts:AssumeRole` + trust policy, least privilege, evaluation logic (explicit deny thắng).

## Day 18 — Lab: [`labs/lab09-aws`](../labs/lab09-aws/)

## Day 19 — Resilience & Messaging
1. Retry: lỗi nào retry được (transient vs permanent), exponential backoff + **jitter**, retry budget, retry ở tầng nào (tránh retry chồng tầng → amplification).
2. Timeout: connect vs read timeout; deadline propagation.
3. Circuit breaker: CLOSED/OPEN/HALF_OPEN, sliding window, failure rate threshold; fallback hợp lý.
4. Bulkhead, rate limiter (Resilience4j).
5. Idempotency: idempotency key (API) và idempotent consumer (message); lưu processed-id cùng transaction với business change; TTL.
6. Poison message, ordering, dedup.

**Tài liệu:** AWS Builders' Library — [*Timeouts, retries and backoff with jitter*](https://aws.amazon.com/builders-library/timeouts-retries-and-backoff-with-jitter/); [*Making retries safe with idempotent APIs*](https://aws.amazon.com/builders-library/making-retries-safe-with-idempotent-APIs/); Release It! 2nd (Nygard).

## Day 20 — Lab: [`labs/lab10-resilience`](../labs/lab10-resilience/) + Quiz [`quizzes/unit5.md`](../quizzes/unit5.md)
