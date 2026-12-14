# Roadmap: Java Backend → Java AI Engineer

> Lịch theo ngày của roadmap này nằm trong **[`PLAN-AI.md`](../PLAN-AI.md)**: GĐ1 = Phase 2 (A35–A44), GĐ2 = Phase 3 (A45–A54), GĐ3 = Phase 4 (A55–A64). Mục 3 dưới đây là phần mô tả chi tiết.

> Mảng này thay đổi rất nhanh: tên thư viện, API, model đổi theo quý. Roadmap tập trung vào **kỹ năng nền ít lỗi thời**; version cụ thể luôn kiểm tra lại tài liệu chính thức lúc bắt đầu học.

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
| **MCP** (Model Context Protocol) | viết MCP server bằng Java (MCP Java SDK / Spring AI MCP) để expose dữ liệu & thao tác nội bộ cho AI client | — (mới) |
| Evaluation & LLMOps | golden dataset, LLM-as-judge (và giới hạn của nó), regression test cho prompt, A/B, versioning prompt | Lab 13 Must-3 |
| Observability | trace từng lời gọi LLM: latency, token, cost, prompt version (OpenTelemetry GenAI conventions, Langfuse…) | Lab 11/12 + Micrometer |
| Security | OWASP Top 10 for LLM Applications: prompt injection, data leakage, excessive agency, PII; guardrails | Lab 13 + Lab 05 |
| Cloud AI | **AWS Bedrock** (hợp với track AWS của khoá): Knowledge Bases, Guardrails, Agents; hoặc API trực tiếp của các provider | Lab 09 |
| Hiệu năng & chi phí | streaming, caching (exact/semantic), batching, chọn model theo tác vụ (nhỏ/rẻ vs lớn/chất lượng), rate limit | Lab 13 Must-4, Should-2 |

## 3. Lộ trình 3 giai đoạn (chi tiết; lịch ngày ở PLAN-AI.md)

### Giai đoạn 1 (A35–A44): Framework & RAG cho thật
- Viết lại `LlmClient` của Lab 13 bằng **Spring AI** *và* **LangChain4j** (2 branch) → ghi so sánh: abstraction, khả năng test, khả năng đổi provider, độ "magic".
- Nâng RAG: chunking theo heading, metadata (loại chính sách, ngày hiệu lực), hybrid search trên Postgres (pgvector + full-text), reranking.
- Mở rộng eval: đo **retrieval** (chunk đúng có nằm trong top-k?) tách riêng với **generation** (câu trả lời có đúng & có trích dẫn?).
- **Deliverable:** `ai-track/01-rag-report.md` — bảng chỉ số trước/sau mỗi cải tiến.

### Giai đoạn 2 (A45–A54): Agents, MCP, Security
- **MCP server** cho order-service: tool `getOrder`, `listMyOrders`, `createReturnRequest`, resource `policies/*`. Chạy với 1 MCP client (desktop AI app hoặc client tự viết). Quyền: tool chạy dưới danh tính user (tái dùng JWT Lab 05).
- **Agent CSKH**: đọc ghi chú → tra đơn → tra chính sách → đề xuất hành động; hành động có rủi ro (hoàn tiền) **bắt buộc người duyệt**; giới hạn số bước & chi phí mỗi phiên.
- **Red-team chính mình**: viết ≥15 test tấn công (prompt injection trực tiếp/gián tiếp qua tài liệu RAG, đòi dữ liệu người khác, ép gọi tool sai) → chạy trong CI với fake model + định kỳ với model thật.
- **Deliverable:** demo video 3' + `ai-track/02-agent-security.md`.

### Giai đoạn 3 (A55–A64): LLMOps & Production
- Observability đầy đủ: trace mỗi request (app → retrieval → LLM → tool), dashboard token/cost/latency/fallback rate theo prompt version.
- **Prompt CI**: thay prompt → pipeline chạy eval set → fail nếu accuracy giảm quá ngưỡng (giống regression test).
- Thử 1 provider cloud (Bedrock hoặc API trực tiếp, dùng free tier/credit nếu có, **đặt budget alert**) song song Ollama → so sánh chất lượng/latency/chi phí trên cùng eval set.
- Chiến lược model: router chọn model nhỏ cho phân loại, model lớn cho soạn câu trả lời; cache; fallback khi provider lỗi.
- **Deliverable:** `ai-track/03-llmops.md` + bài viết blog/LinkedIn "Đưa LLM vào hệ thống Java: những gì tôi đo được".

## 4. Portfolio cuối cùng (khi đi phỏng vấn vị trí AI backend)
1. **order-platform** (repo này): microservices + AI support có RAG, agent có human approval, MCP server, eval & observability.
2. **Một bài viết kỹ thuật** có số liệu thật (eval, latency, cost).
3. **Câu chuyện phỏng vấn** chuẩn bị sẵn: 1 lần eval cứu bạn khỏi prompt tệ; 1 lỗ hổng injection bạn tìm ra & chặn; 1 quyết định trade-off chất lượng vs chi phí.

## 5. Chứng chỉ (tuỳ chọn, không thay được portfolio)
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
