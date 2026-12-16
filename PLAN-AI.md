# PLAN-AI — Trục chính: Java Backend → Java AI Engineer (70 ngày)

> ⏸ **Tạm dừng — đang theo bản rút gọn [`PLAN-30.md`](PLAN-30.md); quay lại đây để học bù sau S30.**
>
> Plan đầy đủ. [`PLAN.md`](PLAN.md) (Dev3, 47 ngày) được giữ nguyên để **theo dõi**: mỗi ngày D ở đó được đánh dấu Full / Lite / ⏸ Defer theo plan này, phần ⏸ làm bù sau nếu vẫn đi đánh giá Dev3.
> **Đánh số:** ngày `A1…A70`; commit message bắt đầu bằng `a09: ...`. Cột **← D** trỏ về ngày tương ứng trong [`PLAN.md`](PLAN.md) (README lab/DoD/tiêu chí lấy ở đó).
> **Nhịp:** 5 ngày/tuần → 14 tuần. Mỗi ngày 3 bước: học → tự làm → review ([`REVIEW_WORKFLOW.md`](REVIEW_WORKFLOW.md)).

## Vì sao cắt như vậy
Java AI Engineer = **backend vững + LLM**. Giữ **Full** những gì lời gọi LLM trong production cần mỗi ngày: async/timeout/concurrency, Spring + test, **security** (agent & tool), cache/rate limit, queue + retry + idempotency, Docker/CI. **Lite** phần cần hiểu nhưng ít dùng trực tiếp (refactor sâu, MySQL deadlock, microservices split, AWS rộng, perf debugging). **Defer** phần thuần Dev3.

| Ký hiệu | Nghĩa |
|---|---|
| **Full** | Làm đủ theo [`PLAN.md`](PLAN.md) |
| **Lite** | Đọc lý thuyết + làm subset lab ghi trong bảng; quiz gộp vào A26 |
| ⏸ **Defer** | Chưa làm; ghi ⏸ ở Tracking [`PLAN.md`](PLAN.md), làm bù sau |

---

## Phase 0 — Backend foundation for AI (A1–A26)
| A | ← D | Mode | Nội dung | Ghi chú vì sao |
|---|-----|------|----------|---------------|
| 1 | D1+D3 | Lite | SOLID + Design Patterns (lý thuyết gộp) | |
| 2 | D4 | Lite | `lab02` chỉ Task 1 (Strategy), 2 (Factory), 5 (Observer) | Chính là pattern để đổi provider LLM & phát event |
| 3 | D6 | Full | Concurrency, Virtual Threads, CompletableFuture | Gọi LLM = IO chậm, song song, có deadline |
| 4 | D7 | Full | `lab03` Task 1–2 | |
| 5 | D8 | Full | `lab03` Task 3–5 (async + timeout + retry) | Nền trực tiếp cho LlmClient |
| 6 | D9 | Lite | DB index & isolation (bỏ phần gap lock chi tiết) | |
| 7 | D10 | Lite | `lab04` chỉ Q1, Q4, Q5 + deadlock scenario A | |
| 8 | D13 | Full | Spring Boot nâng cao | |
| 9 | D14 | Full | order-service API phần 1 | |
| 10 | D15 | Full | order-service API phần 2 | |
| 11 | D16+D17 | Full | Testing theory + unit/WebMvc test | Test là cách duy nhất kiểm soát code gọi LLM |
| 12 | D18 | Full | Testcontainers, e2e, JaCoCo | |
| 13 | D20 | Full | [`lab05-security`](labs/lab05-security/) phần 1 | Tool/agent chạy dưới quyền user |
| 14 | D21 | Full | [`lab05-security`](labs/lab05-security/) phần 2 | |
| 15 | D22 | Full | System design: cache, rate limit, LB | LLM gateway cần đúng những thứ này |
| 16 | D23 | Lite | `lab07` **đề biến thể AI** (xem README lab07) | Thiết kế AI support platform thay flash sale |
| 17 | D24 | Lite | Microservices/Saga/Outbox — chỉ lý thuyết | `lab08` ⏸ |
| 18 | D27 | Lite | AWS: SQS, IAM, Lambda + đọc giới thiệu Bedrock | |
| 19 | D28 | Lite | `lab09` chỉ Task 1–3 (SQS + DLQ) | Job AI chạy async qua queue |
| 20 | D30 | Full | Retry, Circuit breaker, Idempotency | |
| 21 | D31 | Full | `lab10` Task 1–2 | Provider LLM lỗi/chậm thường xuyên |
| 22 | D32 | Full | `lab10` Task 3–5 | |
| 23 | D34+D35 | Lite | DevOps lý thuyết + `lab11` Task 1, 2, 4 (Docker, compose, CI) | |
| 24 | D35 | Lite | `lab11` Task 5 structured logging + traceId | Nền observability cho LLM |
| 25 | D36+D37 | Lite | Perf lý thuyết + `lab12` bug 1–2 | |
| 26 | D5/12/19/… | — | **Buffer + quiz gộp** Unit 1–6 (chỉ câu thuộc phần Full/Lite đã học) | |

## Phase 1 — AI core: Lab 13 (A27–A34)
| A | ← D | Nội dung |
|---|-----|----------|
| 27 | D40 | GenAI theory + cài Ollama (GPU). 🎓 Học kèm [Anthropic Academy](https://anthropic.skilljar.com/): *AI Fluency*, *Claude 101*, *Building with the Claude API* (xem video/bài đọc; bài thực hành làm bằng Ollama vì API Claude tính phí riêng) |
| 28 | D41 | Must-1: LlmClient, structured output, validate, fallback |
| 29 | D42 | Must-2: async qua SQS, CB, PII mask, injection test |
| 30 | D43 | Must-3: eval dataset ≥30 note + runner + so sánh prompt/model |
| 31 | D43 | Must-4: concurrency limit & backpressure |
| 32 | D44 | Should: RAG pgvector + cache |
| 33 | D45 | Bonus: tool calling có kiểm quyền + streaming SSE |
| 34 | D46+D47 | Checkpoint: `final-review.md` (bản AI) + mock interview **AI backend** |

## Phase 1.5 — Code cùng AI (A35–A36) — *tin tuyển dụng "AI-native" yêu cầu*
| A | Nội dung |
|---|----------|
| 35 | 🎓 Academy: *Claude Code 101* / *Claude Code in Action*. Cách giao việc cho AI coding tool: mô tả task, giới hạn phạm vi, bắt viết test trước, review diff |
| 36 | Dùng 1 AI coding tool làm 1 feature **không phải bài tập** của order-service (vd: export CSV đơn hàng). Ghi `ai-track/00-ai-assisted.md`: prompt đã dùng, chỗ AI làm sai bạn phải sửa, thời gian tiết kiệm/mất thêm |

> ⚠️ Quy tắc: không dùng AI coding tool để làm **bài lab** trước khi tự làm và được review — mất mục đích học.

## Phase 2 — Framework & RAG nâng cao (A37–A46) — [`docs/roadmap-java-ai.md`](docs/roadmap-java-ai.md) GĐ1
| A | Nội dung |
|---|----------|
| 37 | Viết lại LlmClient bằng **Spring AI** (branch riêng) |
| 38 | Viết lại bằng **LangChain4j** + so sánh (abstraction, test, đổi provider) |
| 39 | Chạy cùng eval set cho cả 2 → chọn 1 framework, ghi ADR |
| 40 | Chunking theo heading + metadata (loại chính sách, ngày hiệu lực) |
| 41 | Hybrid search: pgvector + Postgres full-text, trộn điểm |
| 42 | Reranking + query rewriting |
| 43 | Eval **retrieval** (recall@k, MRR) tách riêng |
| 44 | Eval **generation**: đúng/sai, có trích dẫn; LLM-as-judge + giới hạn |
| 45 | Buffer / refactor |
| 46 | Deliverable `ai-track/01-rag-report.md` + review |

## Phase 3 — Agents, MCP, AI Security (A47–A58) — GĐ2
| A | Nội dung |
|---|----------|
| 47 | 🎓 Academy: *Introduction to MCP* (+ khoá MCP nâng cao). Đọc spec, hello world bằng MCP Java SDK / Spring AI MCP |
| 48 | MCP server: tool `getOrder`, `listMyOrders` chạy dưới JWT của user |
| 49 | MCP resource `policies/*` + kết nối 1 MCP client |
| 50 | Agent loop nhiều bước: giới hạn số bước, token, thời gian |
| 51 | Human-in-the-loop: hoàn tiền cần người duyệt (state machine + queue) |
| 52 | 🎓 Academy: *Introduction to Agent Skills*. Khái niệm **multi-agent** (orchestrator–worker) & **A2A** — viết `ai-track/multi-agent-notes.md`: khi nào 1 agent là đủ, khi nào cần nhiều |
| 53 | OWASP Top 10 for LLM Applications (lý thuyết) |
| 54 | Red-team chính mình: ≥15 test tấn công (direct + indirect injection qua RAG) |
| 55 | Guardrails: lọc input/output, allowlist tool, PII |
| 56 | *(Tuỳ chọn)* **Kafka**: chạy luồng xử lý note qua Kafka thay SQS, so sánh ordering / retry / replay. Bỏ qua → buffer |
| 57 | Buffer |
| 58 | Deliverable `ai-track/02-agent-security.md` + demo 3' + review |

## Phase 4 — LLMOps, Python, Portfolio (A59–A70) — GĐ3
| A | Nội dung |
|---|----------|
| 59 | OpenTelemetry trace cho mọi lời gọi LLM/retrieval/tool |
| 60 | Dashboard token / cost / latency / fallback theo prompt version |
| 61 | Prompt CI: GitHub Actions chạy eval (fake model) + ngưỡng; model thật chạy local theo lịch |
| 62 | (Tuỳ chọn, có budget alert) thử 1 provider cloud / Bedrock |
| 63 | So sánh local vs cloud trên cùng eval set |
| 64 | Model router + semantic cache + fallback provider |
| 65 | Load test endpoint AI, tinh chỉnh backpressure |
| 66 | **Python đọc hiểu (1):** cú pháp, `uv`/venv, FastAPI hello — đối chiếu từng khái niệm với Spring Boot |
| 67 | **Python đọc hiểu (2):** viết lại eval runner bằng Python gọi Ollama; đọc lại ví dụ code trong khoá Academy |
| 68 | Deliverable `ai-track/03-llmops.md` + nháp blog |
| 69 | Portfolio: README dự án, diagram, video demo; liệt kê chứng chỉ Academy đã có |
| 70 | Mock interview vị trí **Java AI Engineer** + cập nhật CV |

## Sau A70
- Làm bù ⏸ trong [`PLAN.md`](PLAN.md) nếu vẫn đi đánh giá Dev3 (ưu tiên: `lab08`, `lab04` phần còn lại, `lab12` bug 3–4).
- Apply vị trí AI backend; mỗi 2 tuần 1 mock interview. Thị trường & cách nhắm vị trí: [`docs/roadmap-java-ai.md`](docs/roadmap-java-ai.md) mục 0.

---

## Tracking
| A | Status | Commit | Review score | Ghi chú |
|---|--------|---------------|--------------|---------|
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
| 31 | ⬜ | | | |
| 32 | ⬜ | | | |
| 33 | ⬜ | | | |
| 34 | ⬜ | | | |
| 35 | ⬜ | | | |
| 36 | ⬜ | | | |
| 37 | ⬜ | | | |
| 38 | ⬜ | | | |
| 39 | ⬜ | | | |
| 40 | ⬜ | | | |
| 41 | ⬜ | | | |
| 42 | ⬜ | | | |
| 43 | ⬜ | | | |
| 44 | ⬜ | | | |
| 45 | ⬜ | | | |
| 46 | ⬜ | | | |
| 47 | ⬜ | | | |
| 48 | ⬜ | | | |
| 49 | ⬜ | | | |
| 50 | ⬜ | | | |
| 51 | ⬜ | | | |
| 52 | ⬜ | | | |
| 53 | ⬜ | | | |
| 54 | ⬜ | | | |
| 55 | ⬜ | | | |
| 56 | ⬜ | | | |
| 57 | ⬜ | | | |
| 58 | ⬜ | | | |
| 59 | ⬜ | | | |
| 60 | ⬜ | | | |
| 61 | ⬜ | | | |
| 62 | ⬜ | | | |
| 63 | ⬜ | | | |
| 64 | ⬜ | | | |
| 65 | ⬜ | | | |
| 66 | ⬜ | | | |
| 67 | ⬜ | | | |
| 68 | ⬜ | | | |
| 69 | ⬜ | | | |
| 70 | ⬜ | | | |
