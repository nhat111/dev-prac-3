# Java Backend → AI Engineer — Self-Study Workspace

Workspace tự học Java backend dựa trên syllabus trong `docs/syllabus/`. Mục tiêu chính: **chuyển sang Java AI Engineer** theo `PLAN-AI.md` (64 ngày), vẫn theo dõi chuẩn Dev3 trong `PLAN.md`. Mỗi lab nộp cho Claude review & phản biện.

## Cấu trúc

```
dev-prac-3/
├── docs/syllabus/           # Syllabus gốc (CSV, đã bỏ thông tin người phụ trách)
├── PLAN-AI.md               # ⭐ Plan đang theo: Java AI Engineer, 64 ngày (A1–A64)
├── PLAN.md                  # Plan Dev3 47 ngày — giữ để theo dõi (Full/Lite/⏸)
├── REVIEW_WORKFLOW.md       # Cách nộp bài để được review/phản biện
├── PROMPTS.md               # Mẫu tin nhắn khi học/review với Claude (gói Free)
├── tools/review-pack.ps1    # Gom diff + SUBMISSION + test thành file để dán vào chat
├── docs/                    # Theory guide từng Unit (câu hỏi tự trả lời, không phải đáp án)
│   └── roadmap-java-ai.md   # Định hướng Java AI Engineer sau khoá học
├── quizzes/                 # Quiz cuối mỗi Unit (KHÔNG có đáp án — nộp để chấm)
├── templates/               # SUBMISSION, Design Doc, ADR, Incident report
├── submissions/             # Ghi chú lý thuyết + bài quiz của bạn (dayXX-*.md)
└── labs/
    ├── lab01-clean-code/        Day 2   — code "bẩn" để refactor (Java thuần)
    ├── lab02-design-patterns/   Day 4   — switch-case, singleton lỗi, constructor dài
    ├── lab03-concurrency/       Day 6   — race condition, deadlock, async, retry
    ├── lab04-db/                Day 8   — MySQL + data 500k rows, slow query, deadlock
    ├── order-service/           Day 10+ — app Spring Boot xuyên suốt (Day 10,12,18,20,22,26)
    ├── lab05-security/          D20–21  — JWT, phân quyền, OWASP API (bổ sung ngoài syllabus)
    ├── lab07-system-design/     Day 14  — design doc Order System
    ├── lab08-microservices/     Day 16  — tách order-service thành 2 service
    ├── lab09-aws/               Day 18  — LocalStack: SQS, S3, Lambda
    ├── lab10-resilience/        Day 20  — retry/backoff, idempotent consumer
    ├── lab11-devops/            Day 22  — Docker, GitHub Actions, structured logging
    ├── lab12-perf-playground/   Day 24  — app có bug hiệu năng cố ý để debug
    └── lab13-ai-integration/    Day 26–27 — tích hợp LLM API vào backend
```

> Ghi chú: "Day N" trong cây thư mục = ngày theo syllabus gốc; "DN" = ngày theo `PLAN.md` (Dev3); "AN" = ngày theo `PLAN-AI.md` (đang theo).

## Ý tưởng xuyên suốt
Từ Day 10 trở đi **chỉ có 1 domain: Order System**. App `order-service` sẽ lớn dần: API → test → design scale → tách microservice → SQS → resilience → Docker/CI → AI. Giống dự án thật: quyết định sai ở Day 10 sẽ "đau" ở Day 16/20 — và đó chính là bài học.

## Yêu cầu môi trường
- JDK 21, Maven 3.9+, Docker (MySQL, LocalStack, Testcontainers)
- IDE: IntelliJ (khuyến nghị), VisualVM / JDK Mission Control cho Day 24

```bash
mvn -q verify          # build toàn bộ module Java (lab01,02,03, order-service, lab12)
```

Bắt đầu: đọc `PLAN-AI.md` → `REVIEW_WORKFLOW.md` → `PROMPTS.md` → `docs/unit1-foundation.md`.
Sau khoá học: `docs/roadmap-java-ai.md` — định hướng Java AI Engineer.
