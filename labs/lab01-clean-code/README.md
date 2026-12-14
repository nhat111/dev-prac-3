# Lab 01 — Refactor wrong code (Day 2, ~90–150')

`OrderProcessor` là god class thật sự: validate + tính giá + discount + coupon + ship + tax + tồn kho + email + audit, state static toàn cục, `String[]` thay cho object, magic number khắp nơi, logic giá **duplicate** giữa `process` và `preview` (và đã lệch nhau — tìm ra chỗ lệch!).

## Yêu cầu
1. Chạy `mvn -pl labs/lab01-clean-code test` → xanh. Đây là lưới an toàn của bạn.
2. Refactor theo **từng bước nhỏ, mỗi bước 1 commit, test luôn xanh**. Gợi ý thứ tự (không bắt buộc):
   - Introduce Parameter Object: `String[]` → `OrderItem` (record), tham số → `OrderRequest`.
   - Bỏ static mutable state → inject `InventoryRepository`, `EmailSender`, `AuditLogger` (interface).
   - Tách tính giá: `PricingService` dùng chung cho `process` & `preview` (xoá duplicate).
   - Magic number/string → enum `CustomerTier`, `Country`/config; `Clock` inject để test được XMAS.
   - Kết quả: thay `String "OK: ..."/"ERROR: ..."` bằng kiểu trả về có cấu trúc (bạn được phép sửa test ở bước này — giải thích lý do trong SUBMISSION).
   - `double` cho tiền → cân nhắc `BigDecimal` (bàn trong SUBMISSION, đổi được thì càng tốt).
3. Viết thêm test cho XMAS coupon (cần `Clock`).

## Câu hỏi phải trả lời trong SUBMISSION.md
- `process` và `preview` lệch nhau ở những điểm nào? Đó là bug hay feature? Bạn xử lý thế nào và vì sao?
- Bạn dừng refactor ở đâu — cái gì cố ý *không* tách (tránh over-engineering)?
- Nếu đây là code production đang chạy, bạn chia PR thế nào để review được?
