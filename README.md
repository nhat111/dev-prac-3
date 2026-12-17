# Java Backend → AI Engineer — Self-Study Workspace

Workspace tự học Java backend dựa trên syllabus trong [`docs/syllabus/`](docs/syllabus/). Mục tiêu chính: **chuyển sang Java AI Engineer**. Đang theo bản rút gọn [`PLAN-30.md`](PLAN-30.md) (30 ngày, Spring + AI cơ bản); [`PLAN-AI.md`](PLAN-AI.md) (70 ngày) và [`PLAN.md`](PLAN.md) (Dev3) giữ để học bù. Mỗi ngày: học → tự làm → review ([`REVIEW_WORKFLOW.md`](REVIEW_WORKFLOW.md)).

## Cấu trúc

### Plan & cách học
| Đường dẫn | Nội dung |
|-----------|----------|
| [`PLAN-30.md`](PLAN-30.md) | ⭐ **Plan đang theo:** Spring + AI cơ bản, 30 ngày (S1–S30) |
| [`PLAN-AI.md`](PLAN-AI.md) | Java AI Engineer đầy đủ, 70 ngày (A1–A70) — học bù sau S30 |
| [`PLAN.md`](PLAN.md) | Plan Dev3 47 ngày — giữ để theo dõi (Full / Lite / ⏸) |
| [`REVIEW_WORKFLOW.md`](REVIEW_WORKFLOW.md) | Cách nộp bài để được review & phản biện |
| [`CLAUDE.md`](CLAUDE.md) | Instructions cho agent mentor (Claude Code tự đọc; claude.ai Project thì copy vào ô Instructions) |
| [`PROMPTS.md`](PROMPTS.md) | Mẫu tin nhắn khi học/review với Claude (gói Free) |
| [`tools/review-pack.ps1`](tools/review-pack.ps1) | Gom diff + kết quả test thành file để dán vào chat (chỉ khi diff code dài) |
| [`docs/syllabus/`](docs/syllabus/) | Syllabus gốc (CSV, đã bỏ thông tin người phụ trách) |
| [`docs/roadmap-java-ai.md`](docs/roadmap-java-ai.md) | Định hướng Java AI Engineer |

### Lý thuyết, quiz, template
| Unit | Theory guide | Quiz |
|------|--------------|------|
| 1 — Foundation | [`docs/unit1-foundation.md`](docs/unit1-foundation.md) | [`quizzes/unit1.md`](quizzes/unit1.md) |
| 2 — Core Java & Data | [`docs/unit2-core-java-data.md`](docs/unit2-core-java-data.md) | [`quizzes/unit2.md`](quizzes/unit2.md) |
| 3 — Application Layer (+ Security) | [`docs/unit3-application-layer.md`](docs/unit3-application-layer.md) | [`quizzes/unit3.md`](quizzes/unit3.md) |
| 4 — Architecture | [`docs/unit4-architecture.md`](docs/unit4-architecture.md) | [`quizzes/unit4.md`](quizzes/unit4.md) |
| 5 — Cloud & Infrastructure | [`docs/unit5-cloud.md`](docs/unit5-cloud.md) | [`quizzes/unit5.md`](quizzes/unit5.md) |
| 6 — Operations | [`docs/unit6-operations.md`](docs/unit6-operations.md) | [`quizzes/unit6.md`](quizzes/unit6.md) |
| 7 — AI Integration | [`docs/unit7-ai.md`](docs/unit7-ai.md) | [`quizzes/unit7.md`](quizzes/unit7.md) |

Theory guide = câu hỏi tự trả lời, không phải đáp án. Quiz không có đáp án — nộp để chấm.
Template: [`SUBMISSION`](templates/SUBMISSION.md) · [`Design Doc`](templates/DESIGN_DOC.md) · [`ADR`](templates/ADR.md) · [`Incident Report`](templates/INCIDENT_REPORT.md) — bài của bạn (note, final review) để trong [`submissions/`](submissions/).

### Labs
| Lab | Syllabus | PLAN-30 | PLAN-AI | Nội dung |
|-----|----------|---------|---------|----------|
| [`lab01-clean-code`](labs/lab01-clean-code/) | Day 2 | ⏸ | ⏸ | Code "bẩn" để refactor (Java thuần) |
| [`lab02-design-patterns`](labs/lab02-design-patterns/) | Day 4 | ⏸ | A2 (Lite) | Switch-case, singleton lỗi, constructor dài |
| [`lab03-concurrency`](labs/lab03-concurrency/) | Day 6 | S11 (Task 3–5) | A4–A5 | Race condition, deadlock, async, retry |
| [`lab04-db`](labs/lab04-db/) | Day 8 | ⏸ | A7 (Lite) | MySQL + 500k rows, slow query, deadlock |
| [`order-service`](labs/order-service/) | Day 10+ | S4–S7, S12 | A9+ | App Spring Boot xuyên suốt |
| [`lab05-security`](labs/lab05-security/) | (ngoài syllabus) | S8–S9 | A13–A14 | JWT, phân quyền, OWASP API |
| [`lab07-system-design`](labs/lab07-system-design/) | Day 14 | ⏸ | A16 (đề AI) | Design doc Order System / AI Support Platform |
| [`lab08-microservices`](labs/lab08-microservices/) | Day 16 | ⏸ (lý thuyết S27) | ⏸ | Tách order-service thành 2 service |
| [`lab09-aws`](labs/lab09-aws/) | Day 18 | ⏸ (thay `@Async` S16) | A19 (Lite) | LocalStack: SQS, S3, Lambda |
| [`lab10-resilience`](labs/lab10-resilience/) | Day 20 | ⏸ (Resilience4j ở S12, S16) | A21–A22 | Retry/backoff, circuit breaker, idempotency |
| [`lab11-devops`](labs/lab11-devops/) | Day 22 | ⏸ | A23–A24 (Lite) | Docker, GitHub Actions, structured logging |
| [`lab12-perf-playground`](labs/lab12-perf-playground/) | Day 24 | ⏸ | A25 (Lite) | App có bug hiệu năng cố ý để debug |
| [`lab13-ai-integration`](labs/lab13-ai-integration/) | Day 25–27 | S13–S26 | A27–A34 | LLM local (Ollama), eval, RAG, tool calling |

> Ghi chú: "Day N" = ngày theo syllabus gốc; "DN" = ngày theo [`PLAN.md`](PLAN.md) (Dev3); "AN" = ngày theo [`PLAN-AI.md`](PLAN-AI.md); "SN" = ngày theo [`PLAN-30.md`](PLAN-30.md) (đang theo).

## Ý tưởng xuyên suốt
Từ Day 10 trở đi **chỉ có 1 domain: Order System**. App `order-service` sẽ lớn dần: API → test → design scale → tách microservice → SQS → resilience → Docker/CI → AI. Giống dự án thật: quyết định sai ở Day 10 sẽ "đau" ở Day 16/20 — và đó chính là bài học.

## Yêu cầu môi trường
Hướng dẫn cài từng bước (Windows): [`docs/SETUP.md`](docs/SETUP.md).

- JDK 21, Maven 3.9+, Docker (MySQL, LocalStack, Testcontainers)
- Editor: VS Code (+ Extension Pack for Java) hoặc IntelliJ; VisualVM / JDK Mission Control cho Day 24

```bash
mvn -q verify          # build toàn bộ module Java (lab01,02,03, order-service, lab12)
```

Bắt đầu: đọc [`PLAN-30.md`](PLAN-30.md) → [`REVIEW_WORKFLOW.md`](REVIEW_WORKFLOW.md) → [`PROMPTS.md`](PROMPTS.md) → [`docs/unit3-application-layer.md`](docs/unit3-application-layer.md) (S1 bắt đầu từ Spring).
Sau khoá học: [`docs/roadmap-java-ai.md`](docs/roadmap-java-ai.md) — định hướng Java AI Engineer.
