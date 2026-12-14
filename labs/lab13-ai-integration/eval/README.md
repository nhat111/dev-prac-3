# Eval dataset
- [`notes.jsonl`](notes.jsonl): 1 dòng = 1 note. `expected` do **bạn tự gán nhãn** — 5 dòng đầu chỉ là mẫu, bạn có quyền sửa nếu không đồng ý (ghi lý do).
- Mục tiêu ≥30 dòng, phân bố đủ 5 category; `tags` để lọc ca khó (`vi-khong-dau`, `mixed-lang`, `injection`, `ambiguous`, `long`).
- Nhãn mơ hồ: ghi thêm `"acceptable": ["DELIVERY","REFUND"]` và runner tính đúng nếu nằm trong danh sách.
- Kết quả chạy lưu ở `results.md` (không ghi đè — thêm bảng mới kèm ngày, prompt-version, model).
