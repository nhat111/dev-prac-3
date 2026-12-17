# Quy trình mỗi ngày (bản gọn)

**1. Học:** mở chat mới, dán mẫu **Học** trong [`PROMPTS.md`](PROMPTS.md) + câu hỏi của ngày (trong `docs/unitX`).
**2. Tự làm:** viết note (`submissions/sNN-notes.md`) hoặc code ngay trên `main`, rồi:
```powershell
git add -A; git commit -m "s01: notes"; git push
```
**3. Review:** dán note/code vào chat bằng mẫu **Review** → sửa theo góp ý → trả lời 3 câu phản biện ngay trong chat → tick ✅ dòng của ngày đó trong [`PLAN-30.md`](PLAN-30.md).

## Quy ước
- Làm thẳng trên `main`, không cần branch. (Thử nghiệm lớn, dễ phải bỏ — ví dụ viết lại bằng Spring AI ở S21–S22 — thì mới tạo branch.)
- `SUBMISSION.md` **chỉ bắt buộc cho lab lớn:** `order-service`, `lab05-security`, `lab13-ai-integration`. Lab khác: câu hỏi trong README lab trả lời trong chat review hoặc vài dòng ở commit message.
- Diff code dài (> ~300 dòng): dùng [`tools/review-pack.ps1`](tools/review-pack.ps1) để gom và chia phần: `.\tools\review-pack.ps1 -Lab labs/<lab> -RunTests -Base HEAD~3` (so với 3 commit trước).
- Chỉ cập nhật Tracking của `PLAN-30.md`. Bảng bên [`PLAN.md`](PLAN.md) đồng bộ một lần khi nào cần đi đánh giá Dev3.
- Kẹt quá 45': xin hint (level 1 → 2 → 3). Lỗi môi trường (Docker, Maven…): hỏi luôn, không cần tự vật lộn.

## Claude review theo khung
Điểm /10 · **Must-fix** / Should-fix / Nit · 3 câu phản biện. Tiêu chí: đúng yêu cầu (dòng S__ trong `PLAN-30.md` + DoD ngày ở cột ← D trong `PLAN.md`; phần PLAN-30 đã cắt/thay thế thì không tính), lý do thiết kế, chất lượng code/test, độ hiểu sâu.
