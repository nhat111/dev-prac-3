# Unit 7 — AI Integration for Backend (Day 25–27)

## Day 25 — GenAI basics
1. LLM là gì ở mức kỹ sư: token, context window, temperature/top_p, non-determinism, hallucination.
2. Prompt design: system vs user message, role/instruction/context/format, few-shot, yêu cầu **structured output** (JSON schema) & validate lại phía server.
3. Integration patterns: sync call vs async job (queue), streaming (SSE), tool/function calling, RAG (embedding + vector store) ở mức khái niệm.
4. Production concerns: latency cao & biến động → timeout, retry có kiểm soát, fallback; rate limit & chi phí (token budget, cache kết quả); observability (log prompt/response *đã che PII*, token usage).
5. Security: prompt injection (input user lẫn vào instruction), data leakage, không cho LLM quyết định hành động nguy hiểm mà không có kiểm tra; secret quản lý qua env/Secrets Manager.
6. Thư viện Java: SDK chính thức của provider, Spring AI, LangChain4j — trade-off.

## Day 26–27 — Lab: [`labs/lab13-ai-integration`](../labs/lab13-ai-integration/) + Final review (`submissions/final-review.md`)
