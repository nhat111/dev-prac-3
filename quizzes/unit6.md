# Quiz Unit 6 — Operations
1. Multi-stage Dockerfile lợi gì? Vì sao chạy container bằng non-root?
2. JVM trong container giới hạn 1GB RAM — cấu hình heap thế nào? Vì sao không đặt `-Xmx1g`?
3. Trunk-based development cần những điều kiện gì để an toàn?
4. Log có `traceId` giúp gì? Truyền traceId qua service khác/qua SQS thế nào?
5. Thread dump có 200 thread `WAITING` tại `HikariPool.getConnection`. Chẩn đoán?
6. Heap tăng dần sau mỗi lần Full GC không giảm về mức cũ. Nghi ngờ gì? Công cụ?
7. Vì sao p99 quan trọng hơn average?
8. API chậm: liệt kê thứ tự bạn điều tra (từ metric → root cause).
9. Blue-green deploy với DB migration xoá cột — rủi ro gì? Làm thế nào an toàn?
10. Khác nhau giữa metric, log, trace — mỗi loại trả lời câu hỏi gì?
