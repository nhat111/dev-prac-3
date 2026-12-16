# PLAN-30 — Rút gọn: Spring + AI cơ bản (30 ngày)

> **Đây là plan đang theo.** Thời gian ít nên tối ưu trước, học bù sau. [`PLAN-AI.md`](PLAN-AI.md) (70 ngày) và [`PLAN.md`](PLAN.md) (Dev3, 47 ngày) giữ nguyên để làm bù.
> **Đánh số:** ngày `S1…S30`; commit message bắt đầu bằng `s09: ...`. Cột **← D** trỏ về ngày trong [`PLAN.md`](PLAN.md) (README lab / DoD lấy ở đó).
> **Nhịp:** 30 ngày học (5 ngày/tuần ≈ 6 tuần). Mỗi ngày: học → tự làm → review ([`REVIEW_WORKFLOW.md`](REVIEW_WORKFLOW.md)).

## Nguyên tắc cắt
- **Trục duy nhất:** `order-service` (Spring) → `lab13` (AI).
- **Bỏ (học bù sau):** lab01, lab02, lab04, lab07, lab08 (chỉ giữ lý thuyết microservices ở S27), lab11, lab12; Phase 1.5–4 của PLAN-AI (hybrid search, rerank, agent nhiều bước, LLMOps, Python).
- **Thay thế cho gọn:** lab09 (SQS/LocalStack) → `@Async` + bảng job trong DB; lab10 không làm riêng, Resilience4j áp thẳng vào lab13.
- **Concurrency giữ 1 ngày** (CompletableFuture + timeout) vì gọi LLM bắt buộc cần.

---

## Tuần 1 — Spring Core & Boot
| S | ← D | Nội dung |
|---|-----|----------|
| 1 | D13 | IoC/DI, bean lifecycle/scope, profiles, `@ConfigurationProperties` |
| 2 | D13 | AOP & proxy, `@Transactional` (propagation, rollback, self-invocation) |
| 3 | D13 | JPA: mapping, lazy/eager, N+1, fetch join, DTO projection |
| 4 | D14 | `order-service` mục 1–5 (layering, DTO, validation, ProblemDetail, pagination) |
| 5 | D15 | `order-service` mục 6–9 (Order API, transaction, concurrency kho, N+1, AOP) |

## Tuần 2 — Test & Security
| S | ← D | Nội dung |
|---|-----|----------|
| 6 | D16–17 | Testing theory + unit test Mockito |
| 7 | D17–18 | `@WebMvcTest`, `@DataJpaTest` + Testcontainers |
| 8 | D20 | [`lab05-security`](labs/lab05-security/) phần 1: filter chain, JWT, role, ownership check |
| 9 | D21 | [`lab05-security`](labs/lab05-security/) phần 2: security test, CORS, actuator |
| 10 | — | Buffer + [`quizzes/unit3.md`](quizzes/unit3.md) + mock interview Spring 30' |

## Tuần 3 — Nền tảng gọi LLM
| S | ← D | Nội dung |
|---|-----|----------|
| 11 | D8 | `lab03` Task 3–5: CompletableFuture, timeout, retry |
| 12 | D30–31 | Resilience4j: retry, circuit breaker, timeout, idempotency (lý thuyết + gắn vào order-service) |
| 13 | D40 | GenAI theory ([`docs/unit7-ai.md`](docs/unit7-ai.md)): token, context, temperature, embedding, structured output, hallucination. 🎓 [Anthropic Academy](https://anthropic.skilljar.com/) *AI Fluency* + *Building with the Claude API* |
| 14 | D40 | Cài Ollama (xem [`lab13`](labs/lab13-ai-integration/) Setup), tự gọi `/v1/chat/completions` bằng `RestClient` để hiểu request/response/usage |
| 15 | D41 | `lab13` Must-1: `LlmClient` + Fake, JSON schema, validate, fallback |

## Tuần 4 — AI core
| S | ← D | Nội dung |
|---|-----|----------|
| 16 | D42 | Must-2 rút gọn: `202` + `@Async`/bảng job (thay SQS), CB, PII mask, metric latency/token |
| 17 | D42 | Prompt injection + test; đọc lướt OWASP Top 10 for LLM |
| 18 | D43 | Must-3: dataset ≥30 note + eval runner |
| 19 | D43 | Chạy eval v1/v2 × 3b/7b → `eval/results.md` |
| 20 | — | Buffer + [`quizzes/unit7.md`](quizzes/unit7.md) (phần đã học) |

## Tuần 5 — Spring AI + RAG
| S | ← D | Nội dung |
|---|-----|----------|
| 21 | (A37) | Spring AI: `ChatClient`, prompt template, `.entity()`; viết lại `LlmClient` trên branch riêng |
| 22 | (A39) | So sánh bản tự viết với Spring AI trên cùng eval → ADR ([`templates/ADR.md`](templates/ADR.md)) |
| 23 | D44 | RAG lý thuyết: chunking, embedding, vector search, pgvector |
| 24 | D44 | RAG ingest (Spring AI `VectorStore` + `nomic-embed-text`) |
| 25 | D44 | RAG query: không tìm thấy → "không đủ thông tin"; cache |

## Tuần 6 — Tool calling & tổng kết
| S | ← D | Nội dung |
|---|-----|----------|
| 26 | D45 | Tool calling (`@Tool`) chạy dưới quyền user lấy từ JWT |
| 27 | D24 | Microservices lý thuyết ([`docs/unit4-architecture.md`](docs/unit4-architecture.md) Day 15): khi nào **không** nên tách, modular monolith, sync vs async, Saga, Outbox, idempotency. Viết note: nếu tách `order-service` thì cắt ở đâu, luồng AI note đi qua service nào |
| 28 | (A47) | Đọc khái niệm Agent/MCP (🎓 Academy *Introduction to MCP*), chỉ để hiểu, không code |
| 29 | D46 | `submissions/final-review.md` bản rút gọn + README demo |
| 30 | D47 | Mock interview 60': Spring deep-dive + AI backend |

> ⚠️ S13–S15 dễ trễ nhất (cài Ollama, model nhỏ trả JSON sai). Trễ thì lấy S20 làm buffer, **không cắt eval (S18–S19)**: đó là phần có số liệu để kể khi phỏng vấn.

---

## Học bù sau S30 (theo thứ tự ưu tiên)
1. `lab09` SQS + DLQ (thay lại `@Async` ở S16) — PLAN-AI A18–A19
2. `lab11` Docker, compose, CI, structured logging — A23–A24
3. `lab07` system design (đề biến thể AI) + cache/rate limit — A15–A16
4. `lab10` đầy đủ — A21–A22
5. [`lab08-microservices`](labs/lab08-microservices/) (tách `order-service` thành 2 service, áp Saga/Outbox từ S27) — 2–3 ngày
6. Streaming SSE (bỏ ở S27)
7. Phase 2–4 của [`PLAN-AI.md`](PLAN-AI.md): RAG nâng cao, agent/MCP, AI security, LLMOps
8. Phần ⏸ còn lại trong [`PLAN.md`](PLAN.md) nếu vẫn đi đánh giá Dev3

---

## Tracking
| S | Status | Commit | Review score | Ghi chú |
|---|--------|--------|--------------|---------|
| 1 | ⬜ | | | |
| 2 | ⬜ | | | |
| 3 | ⬜ | | | |
| 4 | ⬜ | | | |
| 5 | ⬜ | | | |
| 6 | ⬜ | | | |
| 7 | ⬜ | | | |
| 8 | ⬜ | | | |
| 9 | ⬜ | | | |
| 10 | ⬜ | | | |
| 11 | ⬜ | | | |
| 12 | ⬜ | | | |
| 13 | ⬜ | | | |
| 14 | ⬜ | | | |
| 15 | ⬜ | | | |
| 16 | ⬜ | | | |
| 17 | ⬜ | | | |
| 18 | ⬜ | | | |
| 19 | ⬜ | | | |
| 20 | ⬜ | | | |
| 21 | ⬜ | | | |
| 22 | ⬜ | | | |
| 23 | ⬜ | | | |
| 24 | ⬜ | | | |
| 25 | ⬜ | | | |
| 26 | ⬜ | | | |
| 27 | ⬜ | | | |
| 28 | ⬜ | | | |
| 29 | ⬜ | | | |
| 30 | ⬜ | | | |
