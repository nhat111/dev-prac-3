# Unit 6 — Operations (Day 21–24)

## Day 21 — DevOps & Deployment
1. CI vs CD (delivery vs deployment); pipeline stages: build → test → static analysis → image → deploy; fail fast.
2. Git workflow: GitFlow vs GitHub Flow vs trunk-based; feature flag; rebase vs merge; conventional commits.
3. Docker: layer cache, multi-stage build, Spring Boot layered jar / buildpacks, non-root, `.dockerignore`, JVM trong container (`-XX:MaxRAMPercentage`).
4. Deploy strategy: rolling, blue-green, canary; DB migration tương thích ngược (expand/contract) với Flyway.
5. Logging: level dùng thế nào, structured JSON log, correlation/trace id (MDC), không log PII/secret, log vs metric vs trace (3 pillars).

## Day 22 — Lab: [`labs/lab11-devops`](../labs/lab11-devops/)

## Day 23 — Performance & Monitoring
1. Thread dump: `jstack`, `jcmd <pid> Thread.print`; trạng thái RUNNABLE/BLOCKED/WAITING/TIMED_WAITING; tìm lock contention, pool cạn.
2. Heap: young/old gen, heap dump (`jcmd GC.heap_dump`), Eclipse MAT, dominator tree, leak phổ biến (static collection, cache không giới hạn, ThreadLocal).
3. GC: G1 (mặc định), ZGC; pause time vs throughput; đọc GC log; `OutOfMemoryError` các loại (heap, metaspace, direct memory, unable to create native thread).
4. Latency: p50/p95/p99, tail latency, coordinated omission; USE method (Utilization, Saturation, Errors) & RED method (Rate, Errors, Duration).
5. Công cụ: Actuator + Micrometer + Prometheus/Grafana, JFR + JMC, async-profiler (flame graph), `EXPLAIN`, HikariCP metrics.

**Tài liệu:** Brendan Gregg — [USE method](https://www.brendangregg.com/usemethod.html); Java Performance 2nd (Oaks).

## Day 24 — Lab: [`labs/lab12-perf-playground`](../labs/lab12-perf-playground/) + Quiz [`quizzes/unit6.md`](../quizzes/unit6.md)
