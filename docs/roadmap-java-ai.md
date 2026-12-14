# Roadmap: Java Backend → Java AI Engineer

> Lịch theo ngày của roadmap này nằm trong **[`PLAN-AI.md`](../PLAN-AI.md)**: GĐ1 = Phase 2 (A37–A46), GĐ2 = Phase 3 (A47–A58), GĐ3 = Phase 4 (A59–A70). Phase 1.5 (A35–A36) là "code cùng AI". Mục 3 dưới đây là phần mô tả chi tiết.

> Mảng này thay đổi rất nhanh: tên thư viện, API, model đổi theo quý. Roadmap tập trung vào **kỹ năng nền ít lỗi thời**; version cụ thể luôn kiểm tra lại tài liệu chính thức lúc bắt đầu học.

## 0. Thị trường tuyển dụng (khảo sát nhanh 12/2026 — mẫu nhỏ, không phải nghiên cứu thị trường)
**Quốc tế** (ví dụ tin của [EPAM](https://careers.epam.com/vacancy/senior-java-engineer-ai-native-blto8lu3hvmuznw8rwr), [Mindera](https://apply.workable.com/minderacraft/jobs/view/6770BA6C6E.md), [Java AI Enabled Engineer](https://jobs.workable.com/jobs/f44cc9a2-5d97-4455-840d-3fba0f469e32.md)) thường yêu cầu:
- Java 17/21+, Spring Boot production; tích hợp LLM qua **Spring AI / LangChain4j**; **RAG + vector DB**.
- **Viết MCP server** expose service/DB nội bộ cho agent; tool calling, agent loop, multi-step orchestration.
- AWS + IAM, Spring Security, secrets; một số tin có Kafka/RabbitMQ, multi-agent / A2A, LangGraph/CrewAI.
- Loại vị trí **"AI-native engineer"**: biết dùng AI coding tool (Claude Code, Copilot…) trong công việc hằng ngày.

**Việt Nam:** tin "AI Engineer" phần lớn yêu cầu LLM, RAG, vector DB, agent nhưng **thường dùng Python/FastAPI**; vị trí có Java thường là **backend/full-stack kiêm tích hợp AI** (ví dụ 1 tin Java + React + AI ở TP.HCM ghi 3.000–3.300 USD/tháng, yêu cầu kinh nghiệm dùng Claude Code). Tra thêm trên TopCV, VietnamWorks, LinkedIn với từ khoá "Spring AI", "Java AI", "LLM backend", lọc tin mới.

**Hệ quả cho plan:**
1. Định vị: **"Java backend engineer tích hợp AI cho hệ thống doanh nghiệp"**, không cạnh tranh trực diện với AI Engineer Python.
2. Python ở mức **đọc hiểu + viết script** (A66–A67) để không bị loại vì tin có ghi Python và đọc được tài liệu/ví dụ.
3. Thể hiện được **MCP server + RAG có eval + agent có kiểm quyền** — đây là 3 điểm lặp lại nhiều nhất trong tin.
4. Kiểm tra lại mục này mỗi 2–3 tháng (lưu link 5–10 tin vào `ai-track/job-postings.md`, đánh dấu skill nào đã có).

## 1. Java AI Engineer làm gì (và không làm gì)
- **Làm:** đưa LLM vào hệ thống thật: API, dữ liệu doanh nghiệp, quyền truy cập, độ tin cậy, chi phí, đo lường chất lượng. Đây là **kỹ sư backend + hiểu LLM**, không phải data scientist.
- **Không bắt buộc:** train model, toán ML sâu, Python research. Biết đọc Python để hiểu ví dụ là đủ.
- **Lợi thế của dân Java backend:** doanh nghiệp lớn (bank, bảo hiểm, e-commerce) chạy Java; họ cần người tích hợp AI vào hệ thống sẵn có **an toàn & vận hành được**: đúng những gì khoá này dạy (transaction, queue, resilience, security, observability).

## 2. Bản đồ kỹ năng
| Nhóm | Nội dung | Đã có nền từ khoá này |
|------|----------|----------------------|
| LLM fundamentals | token, context window, sampling, structured output, tool calling, embedding, giới hạn & hallucination | Lab 13 Must-1 |
| Framework Java | **Spring AI** (hệ Spring) và **LangChain4j**; biết gọi API HTTP trần để hiểu cái framework che đi | Lab 13 (`LlmClient` tự viết) |
| RAG nâng cao | chunking, metadata filter, **hybrid search** (vector + BM25), reranking, query rewriting, đánh giá retrieval (recall@k) | Lab 13 Should-1 |
| Vector store | pgvector, OpenSearch k-NN, Qdrant/Milvus…: index (HNSW), trade-off recall/latency/chi phí | pgvector |
| Agents & tools | tool calling nhiều bước, giới hạn vòng lặp, human-in-the-loop, quyền của tool | Lab 13 Bonus + Lab 05 |
| Code cùng AI | dùng AI coding tool có kỷ luật: giao task rõ, test trước, review diff, biết khi nào không dùng | — (Phase 1.5) |
| **MCP** (Model Context Protocol) | viết MCP server bằng Java (MCP Java SDK / Spring AI MCP) để expose dữ liệu & thao tác nội bộ cho AI client | — (mới) |
| Multi-agent & A2A | orchestrator–worker, giao tiếp agent-agent, khi nào không cần nhiều agent | — (A52) |
| Messaging | Kafka (ordering, replay, consumer group) bên cạnh SQS | SQS (Lab 09), Kafka tuỳ chọn A56 |
| Python (đọc hiểu) | FastAPI, SDK của provider, đọc notebook/ví dụ | — (A66–A67) |
| Evaluation & LLMOps | golden dataset, LLM-as-judge (và giới hạn của nó), regression test cho prompt, A/B, versioning prompt | Lab 13 Must-3 |
| Observability | trace từng lời gọi LLM: latency, token, cost, prompt version (OpenTelemetry GenAI conventions, Langfuse…) | Lab 11/12 + Micrometer |
| Security | OWASP Top 10 for LLM Applications: prompt injection, data leakage, excessive agency, PII; guardrails | Lab 13 + Lab 05 |
| Cloud AI | **AWS Bedrock** (hợp với track AWS của khoá): Knowledge Bases, Guardrails, Agents; hoặc API trực tiếp của các provider | Lab 09 |
| Hiệu năng & chi phí | streaming, caching (exact/semantic), batching, chọn model theo tác vụ (nhỏ/rẻ vs lớn/chất lượng), rate limit | Lab 13 Must-4, Should-2 |

## 3. Lộ trình 3 giai đoạn (chi tiết; lịch ngày ở PLAN-AI.md)

### Giai đoạn 1.5 (A35–A36): Code cùng AI
- Học Claude Code (khoá Academy), dùng AI coding tool cho 1 feature không phải bài tập; ghi lại chỗ AI sai và cách kiểm soát. Tin "AI-native engineer" hỏi đúng kỹ năng này.

### Giai đoạn 1 (A37–A46): Framework & RAG cho thật
- Viết lại `LlmClient` của Lab 13 bằng **Spring AI** *và* **LangChain4j** (2 branch) → ghi so sánh: abstraction, khả năng test, khả năng đổi provider, độ "magic".
- Nâng RAG: chunking theo heading, metadata (loại chính sách, ngày hiệu lực), hybrid search trên Postgres (pgvector + full-text), reranking.
- Mở rộng eval: đo **retrieval** (chunk đúng có nằm trong top-k?) tách riêng với **generation** (câu trả lời có đúng & có trích dẫn?).
- **Deliverable:** `ai-track/01-rag-report.md` — bảng chỉ số trước/sau mỗi cải tiến.

### Giai đoạn 2 (A47–A58): Agents, MCP, Security
- **MCP server** cho order-service: tool `getOrder`, `listMyOrders`, `createReturnRequest`, resource `policies/*`. Chạy với 1 MCP client (desktop AI app hoặc client tự viết). Quyền: tool chạy dưới danh tính user (tái dùng JWT Lab 05).
- **Agent CSKH**: đọc ghi chú → tra đơn → tra chính sách → đề xuất hành động; hành động có rủi ro (hoàn tiền) **bắt buộc người duyệt**; giới hạn số bước & chi phí mỗi phiên.
- **Red-team chính mình**: viết ≥15 test tấn công (prompt injection trực tiếp/gián tiếp qua tài liệu RAG, đòi dữ liệu người khác, ép gọi tool sai) → chạy trong CI với fake model + định kỳ với model thật.
- **Multi-agent & A2A** (khái niệm): khi nào tách orchestrator–worker, chi phí & rủi ro; Agent Skills. *(Tuỳ chọn)* Kafka cho luồng xử lý note.
- **Deliverable:** demo video 3' + `ai-track/02-agent-security.md`.

### Giai đoạn 3 (A59–A70): LLMOps & Production
- Observability đầy đủ: trace mỗi request (app → retrieval → LLM → tool), dashboard token/cost/latency/fallback rate theo prompt version.
- **Prompt CI**: thay prompt → pipeline chạy eval set → fail nếu accuracy giảm quá ngưỡng (giống regression test).
- Thử 1 provider cloud (Bedrock hoặc API trực tiếp, dùng free tier/credit nếu có, **đặt budget alert**) song song Ollama → so sánh chất lượng/latency/chi phí trên cùng eval set.
- Chiến lược model: router chọn model nhỏ cho phân loại, model lớn cho soạn câu trả lời; cache; fallback khi provider lỗi.
- **Python đọc hiểu**: FastAPI + SDK, viết lại eval runner bằng Python — đủ để đọc tài liệu/ví dụ và không bị loại vì yêu cầu Python.
- **Deliverable:** `ai-track/03-llmops.md` + bài viết blog/LinkedIn "Đưa LLM vào hệ thống Java: những gì tôi đo được".

## 4. Portfolio cuối cùng (khi đi phỏng vấn vị trí AI backend)
1. **order-platform** (repo này): microservices + AI support có RAG, agent có human approval, MCP server, eval & observability.
2. **Một bài viết kỹ thuật** có số liệu thật (eval, latency, cost).
3. **Câu chuyện phỏng vấn** chuẩn bị sẵn: 1 lần eval cứu bạn khỏi prompt tệ; 1 lỗ hổng injection bạn tìm ra & chặn; 1 quyết định trade-off chất lượng vs chi phí.

## 5. Khoá học & chứng chỉ (tuỳ chọn, không thay được portfolio)
**Anthropic Academy** — miễn phí, có chứng chỉ khi hoàn thành ([anthropic.com/learn](https://anthropic.com/learn), catalog trên [Skilljar](https://anthropic.skilljar.com/)). Số lượng & tên khoá có thể đã thay đổi — xem catalog. Gắn vào plan:
| Khoá | Ngày | Ghi chú |
|------|------|---------|
| AI Fluency, Claude 101 | A27 | Nền tảng, nhẹ |
| Building with the Claude API | A27 | Ví dụ chủ yếu Python; bài thực hành làm bằng Ollama (API Claude tính phí riêng, gói Free claude.ai không kèm) |
| Claude Code 101 / Claude Code in Action | A35 | Phase 1.5 |
| Introduction to MCP (+ MCP nâng cao) | A47 | Trước khi viết MCP server |
| Introduction to Agent Skills | A52 | Cùng ngày multi-agent |

**AWS:**
- **AWS Certified AI Practitioner** (nền tảng) → sau đó cân nhắc chứng chỉ AWS mảng ML/GenAI cấp Associate. Kiểm tra danh mục hiện hành trên trang AWS Certification vì danh mục thay đổi.
- Ưu tiên thứ tự: portfolio > kinh nghiệm OJT có AI > chứng chỉ.

## 6. Nguồn học (ưu tiên tài liệu gốc)
- Tài liệu chính thức: [Spring AI reference](https://docs.spring.io/spring-ai/reference/), [LangChain4j docs](https://docs.langchain4j.dev/), [Model Context Protocol](https://modelcontextprotocol.io/) (spec & Java SDK), tài liệu API của provider bạn dùng, [AWS Bedrock docs](https://docs.aws.amazon.com/bedrock/).
- [OWASP Top 10 for LLM Applications](https://owasp.org/www-project-top-10-for-large-language-model-applications/); [OWASP API Security Top 10](https://owasp.org/API-Security/editions/2023/en/0x11-t10/).
- Sách: *AI Engineering* (Chip Huyen) — đọc phần evaluation & production; *Designing Data-Intensive Applications* vẫn là nền.
- Theo dõi changelog của Spring AI / LangChain4j mỗi tháng — đây là nơi API thay đổi nhanh nhất.

## 7. Cách học với Claude cho track này
Dùng [`PROMPTS.md`](../PROMPTS.md) như cũ; thêm 2 mẫu hay dùng:
- *"Mình định thiết kế <tính năng AI>. Đóng vai reviewer bảo mật: liệt kê cách tấn công, xếp theo rủi ro."*
- *"Đây là bảng eval trước/sau. Kết luận của mình là <…>. Phản biện: số liệu có đủ để kết luận chưa, thiếu gì?"*
