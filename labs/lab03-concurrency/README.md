# Lab 03 — Concurrency & Async (Day 6, ~120–180')

| Task | Class | Việc cần làm | Bằng chứng nộp |
|------|-------|--------------|----------------|
| 1 | `TicketCounter` | Bỏ `@Disabled` → thấy test fail → fix. So sánh `synchronized` vs `AtomicInteger` CAS loop vs `ReentrantLock`. | Test xanh 20/20, bảng so sánh |
| 2 | `BankService` | Tái hiện deadlock (`DeadlockDemo`), lấy thread dump, fix bằng lock ordering, rồi `tryLock`. Viết test dùng `ThreadMXBean.findDeadlockedThreads()`. | `deadlock-dump.txt` + giải thích từng dòng quan trọng |
| 3 | `PriceAggregator` | Song song + deadline 800ms + chịu lỗi từng supplier. Viết test đo thời gian. | Test: 3 supplier (100ms, 300ms, 5000ms) → trả kết quả < 900ms |
| 4 | `RetryExecutor` | Implement retry async có backoff + jitter, không block thread khi chờ. | Test: fail 2 lần rồi success → đúng 3 lần gọi; non-retryable exception → không retry |
| 5 (bonus) | — | Benchmark 10.000 task `sleep(100ms)` với `newFixedThreadPool(200)` vs `newVirtualThreadPerTaskExecutor()`; thử task CPU-bound. | Bảng thời gian + kết luận |

## Câu hỏi phản biện (tự chuẩn bị)
- `synchronized` trên `Account` object có vấn đề gì nếu app chạy **2 instance** (horizontal scale)? → kết nối sang Day 7/8 (DB lock).
- Task 3 dùng `commonPool` được không? Virtual thread thì cần lưu ý gì với `synchronized` + blocking IO (pinning)?
- Khi `orTimeout` kích hoạt, task supplier bên dưới có bị huỷ thật không?
