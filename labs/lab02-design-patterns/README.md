# Lab 02 — Refactor with Design Patterns (Day 4, ~180')

| Task | File | Pattern | Tiêu chí đạt |
|------|------|---------|--------------|
| 1 | `PaymentService` | Strategy | Thêm `MOMO` (fee 1%, max 50000) = thêm 1 class + 1 test, **không sửa** class cũ. Lookup strategy không dùng switch. |
| 2 | `NotificationSender`, `OrderNotifier` | Factory | Caller không biết `new` cụ thể; secret/host không hardcode trong caller. |
| 3 | `Report` | Builder | Immutable; required field bắt buộc; validate `from <= to` lúc `build()`. |
| 4 | `PriceCalculator` | Decorator | Kết hợp tuỳ ý logging/caching/rounding mà không thêm subclass. Thứ tự decorator có quan trọng không? |
| 5 | `OrderEvents` | Observer | Thêm "analytics" subscriber không sửa publisher. Một subscriber ném exception thì sao? |
| 6 | `ConfigRegistry` | Singleton thread-safe | Viết test chứng minh `constructed > 1` khi gọi đồng thời (có thể flaky — giải thích vì sao), rồi fix bằng ≥2 cách. |

## Bonus (Dev3 mindset)
- Viết lại Task 1 bằng `sealed interface` + `switch` pattern matching. So sánh với Strategy: khi nào chọn cái nào?
- Ở Spring Boot, Task 1/2/5 bạn sẽ làm thế nào (`Map<String, PaymentStrategy>` injection, `ApplicationEventPublisher`)?
- Chỉ ra 1 chỗ trong lab này mà **dùng pattern là over-engineering**.
