# PLAN — FT_Java Dev2 → Dev3 (45 ngày tự học + OJT)

**Nhịp:** 5 ngày/tuần → 9 tuần. Theory: 1.5–2h đọc + viết note. Lab: 2–4h.
**Quy tắc vàng:** Không xem lời giải trước khi tự làm. Mỗi lab có `SUBMISSION.md` (template trong `templates/`).

> **Cách đánh số:** Cột **D** là ngày theo plan 45 ngày này — dùng cho tên branch (`d14-spring-api`) và khi nhắn "review D14".
> Cột **Syl.** là ngày trong syllabus gốc (`docs/syllabus/schedule.csv`) — các README lab/docs ghi theo số này.
> Ngày **Buffer**: sửa bài theo review, làm quiz, trả lời câu phản biện (Defense). Không có gì để sửa → học trước unit sau.

## Learning Objectives (tự suy ra từ syllabus — dùng để tự đánh giá)
| LO | Nội dung | Dấu hiệu đạt chuẩn Dev3 |
|----|----------|-------------------------|
| LO1 | OOP, SOLID, Clean Code | Chỉ ra vi phạm SOLID trong code thật và refactor an toàn (có test bảo vệ) |
| LO2 | Design Patterns | Chọn pattern vì *vấn đề*, không vì *pattern*; biết khi nào là over-engineering |
| LO3 | Concurrency | Giải thích race/deadlock bằng happens-before & lock ordering; chọn đúng pool/virtual thread |
| LO4 | DB Design & Optimization | Đọc `EXPLAIN`, thiết kế composite index, giải thích isolation & gap lock InnoDB |
| LO5 | Spring Boot nâng cao | Proxy/AOP, transaction boundary, DTO/Entity, error contract, security basics |
| LO6 | Testing Strategy | Test pyramid, mock đúng chỗ, Testcontainers cho integration |
| LO7 | System Design | Ước lượng tải, cache/rate limit/LB, trade-off CAP |
| LO8 | Microservices | Ranh giới service, Saga, eventual consistency, outbox |
| LO9 | AWS & Resilience | SQS semantics (at-least-once), DLQ, IAM, retry/CB/idempotency |
| LO10 | DevOps & Performance | CI/CD, Docker, structured log, thread dump / heap / GC / latency |
| LO11 | AI Integration | Gọi LLM an toàn: timeout, concurrency limit, structured output, evaluation, RAG, prompt injection |

---

## Unit 1 — Foundation (D1–D5)
| D | Syl. | Loại | Nội dung | Definition of Done |
|---|------|------|----------|--------------------|
| 1 | 1 | Theory | OOP, SOLID, Clean Code (`docs/unit1`) → `submissions/d01-notes.md` | Mỗi nguyên tắc SOLID có 1 ví dụ *vi phạm* từ dự án bạn từng làm |
| 2 | 2 | Lab | `lab01-clean-code` | Characterization test vẫn xanh; hết god class; commit nhỏ từng bước |
| 3 | 3 | Theory | Design Patterns | Class diagram mỗi pattern + 1 trường hợp KHÔNG nên dùng |
| 4 | 4 | Lab | `lab02-design-patterns` | Thêm MOMO = thêm 1 class, không sửa class cũ (OCP) |
| 5 | 4 | Buffer + Quiz | `quizzes/unit1.md` + sửa theo review | Mọi Must-fix của review D2, D4 đã xử lý |

## Unit 2 — Core Java & Data (D6–D12)
| 6 | 5 | Theory | Concurrency, Virtual Threads, CompletableFuture | Giải thích *pinning* & vì sao không pool virtual thread |
| 7 | 6 | Lab | `lab03` Task 1–2: race condition, deadlock | Test race xanh 20/20; `deadlock-dump.txt` có giải thích |
| 8 | 6 | Lab | `lab03` Task 3–5: async aggregator, retry, benchmark VT | Aggregator < 900ms với supplier chậm; retry không block thread |
| 9 | 7 | Theory | Index, isolation, MySQL locking | Giải thích leftmost prefix, covering index, gap/next-key lock |
| 10 | 8 | Lab | `lab04` Phần 1: 7 slow query | Mỗi query nhanh ≥10×, có `EXPLAIN ANALYZE` trước/sau |
| 11 | 8 | Lab | `lab04` Phần 2–3: deadlock A/B/C + schema review | Log `LATEST DETECTED DEADLOCK` + fix tầng ứng dụng |
| 12 | 8 | Buffer + Quiz | `quizzes/unit2.md` | |

## Unit 3 — Application Layer (D13–D19)
| 13 | 9 | Theory | AOP, transaction, JPA, DTO, exception, Batch, Security basics | Giải thích self-invocation & `@Transactional` |
| 14 | 10 | Lab | `order-service` mục 1–5: layering, DTO, validation, ProblemDetail, pagination | Không lộ Entity/`costPrice`; `size ≤ 100` |
| 15 | 10 | Lab | `order-service` mục 6–9: Order API, transaction, concurrency kho, N+1, AOP | 2 người mua món cuối → đúng 1 thành công |
| 16 | 11 | Theory | Testing strategy, Mockito, Testcontainers | Phân biệt mock/stub/spy/fake |
| 17 | 12 | Lab | Unit test service (Mockito) + `@WebMvcTest` | |
| 18 | 12 | Lab | `@DataJpaTest` + Testcontainers, e2e, concurrency test, JaCoCo | Coverage service ≥80% |
| 19 | 12 | Buffer + Quiz | `quizzes/unit3.md` | |

## Unit 4 — Architecture (D20–D24)
| 20 | 13 | Theory | CAP, cache, rate limit, LB, scaling | |
| 21 | 14 | Lab | `lab07-system-design` | Có số ước lượng, diagram, ≥2 ADR |
| 22 | 15 | Theory | Microservices, EDA, Saga, Outbox | |
| 23 | 16 | Lab | `lab08` phần 1: tách service, broker, outbox | |
| 24 | 16 | Lab + Quiz | `lab08` phần 2: compensation, duplicate, failure cases + `quizzes/unit4.md` | Hết hàng → order CANCELLED |

## Unit 5 — Cloud & Infrastructure (D25–D31)
| 25 | 17 | Theory | SQS, S3, RDS, ECS, Lambda, IAM | |
| 26 | 18 | Lab | `lab09` Task 1–4: SQS, DLQ, visibility, FIFO | Message lỗi 3 lần → DLQ |
| 27 | 18 | Lab | `lab09` Task 5–7: Lambda, IAM (trên giấy), Testcontainers LocalStack | |
| 28 | 19 | Theory | Retry, Circuit breaker, Idempotency | |
| 29 | 20 | Lab | `lab10` Task 1–2: retry + jitter, circuit breaker | |
| 30 | 20 | Lab | `lab10` Task 3–5: idempotent API/consumer, poison message | Duplicate → side effect 1 lần (có test) |
| 31 | 20 | Buffer + Quiz | `quizzes/unit5.md` | |

## Unit 6 — Operations (D32–D37)
| 32 | 21 | Theory | CI/CD, Git workflow, Docker, logging | |
| 33 | 22 | Lab | `lab11-devops` | Image < 250MB non-root; CI xanh; log JSON có `traceId` |
| 34 | 23 | Theory | Thread dump, heap, GC, latency | |
| 35 | 24 | Lab | `lab12` bug 1–2 | |
| 36 | 24 | Lab + Quiz | `lab12` bug 3–4 + `incident-report.md` + `quizzes/unit6.md` | Mỗi bug có số đo trước/sau |
| 37 | — | Buffer | Trả nợ kỹ thuật order-service, merge các nhánh còn treo | `main` build xanh, README chạy được từ đầu |

## Unit 7 — AI Integration (D38–D45)
| 38 | 25 | Theory | GenAI basics, prompt, structured output, RAG, security (`docs/unit7`) | Cài Ollama + chạy được model (xem lab13 Setup) |
| 39 | 26 | Lab | `lab13` **Must** 1: `LlmClient`, structured output, validate, fallback | |
| 40 | 26 | Lab | `lab13` **Must** 2: async qua queue, timeout/CB, PII mask, injection test | |
| 41 | 27 | Lab | `lab13` **Must** 3–4: eval dataset ≥30 note + concurrency limit/backpressure | Có bảng accuracy theo prompt/model |
| 42 | — | Lab | `lab13` **Should**: RAG với pgvector + cache | Không tìm được tài liệu → "không đủ thông tin" |
| 43 | — | Lab | `lab13` **Bonus**: tool calling có kiểm quyền, streaming SSE (hoặc catch-up) | |
| 44 | 27 | Review + Quiz | `submissions/final-review.md` + `quizzes/unit7.md` | Tự chấm LO1–LO11 có bằng chứng |
| 45 | — | Mock interview | Claude đóng vai interviewer 60': 15' dự án, 25' deep-dive, 20' system design/incident | Ghi lại câu trả lời yếu → kế hoạch OJT |

## OJT (sau D45) & Evaluation
- Dùng `templates/SUBMISSION.md` cho mỗi task OJT lớn → nộp review như lab.
- Mỗi 2 tuần 1 buổi mock interview; trước evaluation làm 2 buổi liên tiếp.

---

## Tracking
| D | Status | Branch/Commit | Review score | Ghi chú |
|---|--------|---------------|--------------|---------|
| 1 | ⬜ | | | |
| 2 | ⬜ | | | |
| … | | | | |
