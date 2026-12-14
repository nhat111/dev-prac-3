# Quiz Unit 5 — Cloud & Resilience
1. Consumer xử lý mất 45s, visibility timeout 30s. Chuyện gì xảy ra?
2. Standard queue vs FIFO: chọn cho (a) gửi email marketing (b) cập nhật số dư ví theo thứ tự. Giải thích.
3. `maxReceiveCount = 3` nghĩa là gì? Message vào DLQ rồi thì xử lý tiếp thế nào?
4. Lambda đọc SQS batch 10 message, 1 message lỗi. Không cấu hình gì thêm → điều gì xảy ra? Cấu hình gì để tốt hơn?
5. Task role vs execution role trong ECS.
6. Viết (ý tưởng) trust policy cho role mà service account khác được AssumeRole.
7. Vì sao retry cần jitter?
8. Circuit breaker HALF_OPEN làm gì?
9. Idempotent consumer: lưu processed message id ở đâu và **vì sao phải cùng transaction** với thay đổi nghiệp vụ?
10. Retry ở client, ở API gateway và ở service đều 3 lần. Một request lỗi có thể nhân lên bao nhiêu lần ở downstream?
