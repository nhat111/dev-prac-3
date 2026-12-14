# Quiz Unit 4 — Architecture
1. Hệ thống 2M DAU, mỗi user 20 request/ngày, peak = 5× trung bình. QPS peak ≈ ?
2. Cache-aside: thứ tự "update DB rồi delete cache" vs "delete cache rồi update DB" — race nào xảy ra với mỗi cách?
3. Cache stampede là gì? 2 cách chống.
4. Token bucket: capacity 10, refill 1 token/s. Client gửi 15 request cùng lúc sau 1 phút idle → bao nhiêu request qua?
5. Read replica có replication lag 2s. User vừa cập nhật profile, F5 thấy dữ liệu cũ. Fix thế nào?
6. Khi nào bạn khuyên **không** tách microservices?
7. Dual-write problem là gì? Outbox pattern giải quyết ra sao?
8. Saga choreography vs orchestration — chọn cái nào khi flow có 6 bước và nhiều nhánh compensation?
9. Consumer nhận event `OrderCreated` 2 lần. Hậu quả & cách xử lý?
10. CAP: trong lúc network partition, hệ thống thanh toán nên chọn C hay A? Giỏ hàng thì sao?
