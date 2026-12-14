# Quiz Unit 2 — Core Java & Data
1. `ExecutorService pool = Executors.newFixedThreadPool(10)` trong service nhận 5000 req/s, mỗi task gọi API 2s. Chuyện gì xảy ra? Sửa thế nào?
2. Virtual thread có làm code CPU-bound nhanh hơn không? Vì sao?
3. `thenApply` vs `thenCompose` — viết ví dụ cần `thenCompose`.
4. 4 điều kiện của deadlock. Cách phá điều kiện nào là thực tế nhất trong code nghiệp vụ?
5. Index `(customer_id, status, created_at)`. Query nào dùng được index tốt? (a) `WHERE status=? ` (b) `WHERE customer_id=? AND created_at > ?` (c) `WHERE customer_id=? AND status=? ORDER BY created_at DESC LIMIT 20`
6. Vì sao `LIMIT 20 OFFSET 1000000` chậm? Phương án thay thế?
7. MySQL InnoDB default isolation là gì? Nó có chặn phantom read cho locking read không, bằng cơ chế nào?
8. Hai transaction cùng chuyển tiền A→B và B→A đồng thời → deadlock. Đề xuất 2 cách fix.
9. Optimistic lock với `@Version` — exception gì được ném, xử lý ở tầng nào?
10. `WHERE DATE(created_at) = '2026-01-01'` có dùng index trên `created_at` không? Viết lại.
