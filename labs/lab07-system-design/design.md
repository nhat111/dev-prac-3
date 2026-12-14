# Design Doc: <hệ thống>
1. **Requirements** — Functional / Non-functional (QPS, latency p99, availability, consistency)
2. **Back-of-the-envelope** — DAU, QPS peak, storage/năm, bandwidth
3. **API** — endpoint chính, idempotency, pagination
4. **Data model** — bảng/collection, index, partition/shard key
5. **High-level architecture** — diagram (Mermaid/draw.io)
6. **Deep dive** — cache, queue, rate limit, consistency
7. **Failure modes** — cái gì chết thì sao? (DB, cache, queue, service phụ thuộc)
8. **Scaling plan** — 10× tải thì sửa gì trước
9. **Trade-offs & ADRs**
10. **Observability** — metric, log, alert quan trọng
