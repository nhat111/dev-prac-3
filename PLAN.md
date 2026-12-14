# PLAN — FT_Java Dev2 → Dev3 (27 ngày học + OJT)

**Nhịp đề xuất:** 5 ngày/tuần → ~5.5 tuần. Theory day: 1.5–2h đọc + viết note. Lab day: theo duration syllabus (×1.5 vì tự học, không có trainer).
**Quy tắc vàng:** Không xem lời giải trước khi tự làm. Mỗi lab phải có `SUBMISSION.md` (template trong `templates/`).

## Learning Objectives (tự suy ra từ syllabus — dùng để tự đánh giá)
| LO | Nội dung | Dấu hiệu đạt chuẩn Dev3 |
|----|----------|-------------------------|
| LO1 | OOP, SOLID, Clean Code | Chỉ ra được vi phạm SOLID trong code thật và refactor an toàn (có test bảo vệ) |
| LO2 | Design Patterns | Chọn pattern vì *vấn đề*, không vì *pattern*; biết khi nào pattern là over-engineering |
| LO3 | Concurrency | Giải thích race/deadlock bằng happens-before & lock ordering; chọn đúng pool/virtual thread |
| LO4 | DB Design & Optimization | Đọc `EXPLAIN`, thiết kế composite index, giải thích isolation & gap lock InnoDB |
| LO5 | Spring Boot nâng cao | Proxy/AOP, transaction boundary, DTO/Entity, error contract, security basics |
| LO6 | Testing Strategy | Test pyramid, mock đúng chỗ, Testcontainers cho integration |
| LO7 | System Design | Ước lượng tải, cache/rate limit/LB, trade-off CAP |
| LO8 | Microservices | Ranh giới service, Saga, eventual consistency, outbox |
| LO9 | AWS & Resilience | SQS semantics (at-least-once), DLQ, IAM, retry/CB/idempotency |
| LO10 | DevOps & Performance | CI/CD, Docker, structured log, thread dump / heap / GC / latency |
| LO11 | AI Integration | Gọi LLM API an toàn: timeout, retry, cost, prompt injection, structured output |

---

## Unit 1 — Foundation (Day 1–4)
| Day | Loại | Nội dung | Deliverable | Definition of Done |
|-----|------|----------|-------------|--------------------|
| 1 | Theory | OOP, SOLID, Clean Code, anti-patterns | `submissions/day01-notes.md` trả lời câu hỏi trong `docs/unit1-foundation.md` | Mỗi nguyên tắc SOLID có 1 ví dụ *vi phạm* lấy từ dự án bạn từng làm |
| 2 | Lab | Refactor `lab01-clean-code` | Code refactor + `SUBMISSION.md` | Characterization test cũ vẫn xanh; không còn god class; magic number → config/enum; commit nhỏ từng bước |
| 3 | Theory | Strategy, Factory, Builder, Decorator, Observer, Singleton thread-safe, anti-patterns | `submissions/day03-notes.md` | Vẽ được class diagram mỗi pattern, nêu 1 trường hợp KHÔNG nên dùng |
| 4 | Lab + Quiz | Refactor `lab02-design-patterns`; Quiz Unit 1 | Code + `quizzes/unit1.md` đã làm | Thêm phương thức thanh toán mới = thêm 1 class, không sửa class cũ (OCP) |

## Unit 2 — Core Java & Data (Day 5–8)
| 5 | Theory | Thread vs pool, Virtual Threads, CompletableFuture, race, deadlock | `day05-notes.md` | Giải thích được *pinning* của virtual thread & vì sao không pool virtual thread |
| 6 | Lab | `lab03-concurrency` | Code + test + `SUBMISSION.md` | Race fix có test chứng minh; deadlock tái hiện được + thread dump; aggregator có timeout & fallback |
| 7 | Theory | Index strategy, isolation level, MySQL deadlock root cause | `day07-notes.md` | Giải thích leftmost prefix, covering index, gap/next-key lock |
| 8 | Lab + Quiz | `lab04-db` | `labs/lab04-db/answers.md` (EXPLAIN trước/sau, thời gian) + quiz | Mỗi query nhanh ≥10×, có `EXPLAIN` chứng minh; deadlock có log `SHOW ENGINE INNODB STATUS` + cách fix |

## Unit 3 — Application Layer (Day 9–12)
| 9 | Theory | AOP, Spring Batch, DTO vs Entity, global exception, security basics | `day09-notes.md` | Giải thích vì sao `@Transactional` gọi nội bộ (self-invocation) không chạy |
| 10 | Lab | `order-service`: Build API, pagination, validation | Code + `SUBMISSION.md` | Không trả Entity ra ngoài; lỗi trả format thống nhất (RFC 7807 ProblemDetail); page size có giới hạn |
| 11 | Theory | Unit vs Integration, Mockito, Testcontainers | `day11-notes.md` | Phân biệt được mock / stub / spy / fake; khi nào `@DataJpaTest` vs `@SpringBootTest` |
| 12 | Lab + Quiz | Viết test cho `order-service` | Test + coverage report + quiz | Service test (Mockito), Repository test (Testcontainers MySQL), 1 integration test end-to-end; coverage service layer ≥80% |

## Unit 4 — Architecture (Day 13–16)
| 13 | Theory | CAP, caching, rate limit, LB, scaling | `day13-notes.md` | So sánh cache-aside / write-through / write-behind; token bucket vs sliding window |
| 14 | Lab | Design doc Order System scalable | `labs/lab07-system-design/design.md` | Có ước lượng QPS/storage, diagram, bottleneck, trade-off, ≥2 ADR |
| 15 | Theory | Monolith vs MS, EDA, Saga, eventual consistency | `day15-notes.md` | Choreography vs orchestration; outbox pattern giải quyết dual-write thế nào |
| 16 | Lab + Quiz | Tách `order-service` → order + inventory, giao tiếp async | Code + `docker-compose` + quiz | Đặt hàng → reserve stock qua message; hết hàng → order CANCELLED (compensation) |

## Unit 5 — Cloud & Infrastructure (Day 17–20)
| 17 | Theory | SQS Standard/FIFO, visibility timeout, DLQ, S3, RDS, ECS, Lambda, IAM AssumeRole | `day17-notes.md` | Giải thích chuyện gì xảy ra khi xử lý message lâu hơn visibility timeout |
| 18 | Lab | `lab09-aws` (LocalStack) | Producer/Consumer + Lambda + IAM policy JSON | Message lỗi 3 lần → vào DLQ; Lambda trigger từ S3 chạy được; policy least-privilege |
| 19 | Theory | Retry, Circuit breaker, Idempotency | `day19-notes.md` | Retry storm là gì; jitter để làm gì; idempotency key lưu ở đâu, bao lâu |
| 20 | Lab + Quiz | `lab10-resilience` | Code + test + quiz | Gửi cùng message 2 lần → chỉ xử lý 1 lần (có test); CB mở khi downstream lỗi |

## Unit 6 — Operations (Day 21–24)
| 21 | Theory | CI/CD, Git workflow, Docker, logging strategy | `day21-notes.md` | Trunk-based vs GitFlow; multi-stage build; log level & correlation id |
| 22 | Lab | `lab11-devops` | Dockerfile, workflow CI, log JSON | Image < 250MB, chạy non-root; CI chạy test + build image; mỗi log có `traceId` |
| 23 | Theory | Thread dump, heap, GC, latency (p50/p95/p99) | `day23-notes.md` | Đọc được thread dump: BLOCKED vs WAITING; vì sao average latency nói dối |
| 24 | Lab + Quiz | `lab12-perf-playground` | `labs/lab12-perf-playground/incident-report.md` + fix + quiz | Tìm & fix đủ 4 bug cố ý, mỗi bug có bằng chứng (dump/profile/số đo trước-sau) |

## Unit 7 — Emerging (Day 25–27)
| 25 | Theory | GenAI basics, prompt design, integration concepts | `day25-notes.md` | Token, context window, temperature, structured output, RAG ở mức khái niệm |
| 26–27 | Lab + Review | `lab13-ai-integration` + tổng ôn | Feature AI trong order-service + `submissions/final-review.md` | Có timeout/retry/fallback, không log PII, chống prompt injection cơ bản; final review tự chấm LO1–LO11 |

## OJT (Day 28–64) & Evaluation (Day 65–66)
- Dùng `templates/SUBMISSION.md` cho mỗi task OJT lớn → nộp review như lab.
- Từ tuần 6: luyện **mock interview** 1h: 15' kể dự án/OJT, 25' deep-dive kỹ thuật, 20' system design/incident. Nhờ Claude đóng vai interviewer.

---

## Tracking
| Day | Status | Commit/Tag | Review score | Ghi chú |
|-----|--------|-----------|--------------|---------|
| 1 | ⬜ | | | |
| 2 | ⬜ | | | |
| … | | | | |
