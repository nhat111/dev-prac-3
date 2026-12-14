# Quiz Unit 7 — AI Integration (tự làm cuối Day 27)
1. Temperature ảnh hưởng gì? Feature phân loại ticket nên đặt bao nhiêu?
2. Vì sao phải validate structured output từ LLM dù đã yêu cầu JSON?
3. Prompt injection là gì? Ví dụ trong feature "tóm tắt ghi chú đơn hàng của khách".
4. LLM API p99 = 20s. Thiết kế API của bạn thế nào để không giữ HTTP thread/không timeout phía client?
5. Kiểm soát chi phí token: 3 kỹ thuật.
6. Log prompt/response có rủi ro gì? Xử lý thế nào?
7. RAG giải quyết vấn đề gì của LLM?
8. Khi provider LLM down, feature của bạn degrade thế nào?

## Bổ sung (sau Must-3/4, Should, Bonus)
9. Bạn đổi prompt v1 → v2, accuracy tăng 6% nhưng p95 latency tăng 40%. Bạn có ship v2 không? Cần thêm thông tin gì?
10. Vì sao eval dataset phải cố định và có version? Điều gì xảy ra nếu bạn sửa dataset mỗi lần prompt cho kết quả tệ?
11. RAG: retrieval trả về 3 chunk nhưng đều không liên quan. Hệ thống nên làm gì, và đo tỉ lệ "bịa" thế nào?
12. LLM local chỉ xử lý 1 request/lúc, 50 note đến cùng lúc. So sánh: gọi đồng bộ trong HTTP request vs queue + bulkhead.
13. Model gọi tool `getOrderStatus(orderId)` với orderId của khách khác. Lớp nào chịu trách nhiệm chặn — prompt hay backend? Vì sao?
