# Unit 4 — Architecture (Day 13–16)

## Day 13 — System Design Fundamentals
1. CAP & PACELC — vì sao "chọn 2 trong 3" là cách nói sai lệch?
2. Caching: local (Caffeine) vs distributed (Redis); cache-aside, read/write-through, write-behind; TTL, eviction (LRU/LFU); **cache stampede**, cache penetration, cache avalanche & cách chống; invalidation khi có nhiều instance.
3. Rate limiting: fixed window, sliding log/window, token bucket, leaky bucket; triển khai phân tán với Redis (Lua script atomic); trả `429` + `Retry-After`.
4. Load balancing: L4 vs L7, round robin / least connections / consistent hashing; sticky session và vì sao nên stateless.
5. Scaling: vertical vs horizontal; DB read replica (replication lag!), sharding/partitioning, connection pool sizing khi scale app.
6. Back-of-the-envelope: 1M DAU, mỗi user 10 request/ngày → QPS trung bình & peak?

**Tài liệu:** System Design Interview (Alex Xu) vol.1 ch.1–4; Designing Data-Intensive Applications ch.1,5,9.

## Day 14 — Lab: [`labs/lab07-system-design`](../labs/lab07-system-design/)

## Day 15 — Microservices & Distributed Systems
1. Khi nào **không** nên microservices? Modular monolith là gì?
2. Ranh giới service theo bounded context (DDD); database per service; shared DB anti-pattern.
3. Sync (REST/gRPC) vs async (message/event); temporal coupling.
4. Event-driven: event notification vs event-carried state transfer vs event sourcing.
5. Saga: choreography vs orchestration; compensating transaction; vì sao không dùng 2PC.
6. Dual-write problem → Transactional Outbox (+ CDC/Debezium hoặc polling publisher).
7. Eventual consistency: UX xử lý thế nào (trạng thái PENDING), đọc-sau-ghi.
8. Idempotency & ordering của message; at-least-once vs exactly-once (thực tế là effectively-once).

**Tài liệu:** microservices.io (Chris Richardson) — [Saga](https://microservices.io/patterns/data/saga.html), [Transactional Outbox](https://microservices.io/patterns/data/transactional-outbox.html); Building Microservices 2nd (Newman).

## Day 16 — Lab: [`labs/lab08-microservices`](../labs/lab08-microservices/) + Quiz [`quizzes/unit4.md`](../quizzes/unit4.md)
