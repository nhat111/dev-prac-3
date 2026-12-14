# Lab 11 — DevOps Pipeline (Day 22, ~120–180')

## Tasks
1. **Dockerfile** cho `order-service` (đặt ở `labs/order-service/Dockerfile`):
   multi-stage, layered jar (`java -Djarmode=tools`), base image JRE nhỏ, **non-root user**, `HEALTHCHECK`, JVM flags cho container (`-XX:MaxRAMPercentage=75`). Image < 250MB.
2. `docker-compose.yml` (thư mục này): order-service + MySQL + LocalStack, app chờ DB healthy.
3. **Flyway** thay `ddl-auto`: migration V1 schema, V2 index. Viết 1 migration theo kiểu expand/contract (đổi tên cột không downtime) — chỉ cần mô tả + V3/V4.
4. **GitHub Actions** (`.github/workflows/ci.yml` ở root repo): build + test (có Testcontainers) → cache Maven → build image → (bonus) push GHCR khi tag `v*`. PR phải pass CI mới merge.
   Bonus: Jenkinsfile tương đương để so sánh.
5. **Structured logging**: JSON log (Spring Boot 3.4 có `logging.structured.format.console=ecs|logstash`), filter thêm `traceId`/`requestId` vào MDC, propagate qua SQS message attribute. Không log PII (email/phone → mask).
6. Viết `GIT_WORKFLOW.md`: branch strategy, commit convention, PR checklist bạn đề xuất cho team 5 người.

## Câu hỏi
- Vì sao `COPY . .` rồi `mvn package` trong Dockerfile là cách build chậm?
- Secret (DB password, API key) vào container bằng cách nào trên ECS?
