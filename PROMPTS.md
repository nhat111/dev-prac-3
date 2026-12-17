# PROMPTS — mẫu tin nhắn khi học với Claude

## ⚡ Bản gọn — dùng hằng ngày

**Học**
```
Mình tự học Java → AI Engineer. Hôm nay: S__ — <chủ đề>.
Làm mentor: giảng ngắn từng phần, hỏi lại mình 1 câu sau mỗi phần. Không đưa lời giải bài lab trước khi mình nộp.
<dán câu hỏi trong docs/unitX hoặc đề task trong README lab>
```

**Review**
```
Review bài S__: chỉ ra chỗ sai, chỗ hời hợt, và hỏi mình 3 câu phản biện.
<dán note / code / review-pack>
```

Hai mẫu trên là đủ cho hầu hết các ngày. Các mẫu dưới chỉ dùng **khi cần**.

---

# Mẫu chi tiết (khi cần)

Repo là bộ nhớ: Claude bản free không nhớ chat cũ → tiến độ ghi ở Tracking của [`PLAN-30.md`](PLAN-30.md); chat dài thì dùng mẫu 9 để xin tóm tắt.

## 0. Context đầy đủ (khi chat cần nhiều bối cảnh)
```
[Context] Mình đang chuyển sang Java AI Engineer theo PLAN-30.md (30 ngày rút gọn: Spring + AI cơ bản; phần còn lại học bù sau) — repo public: github.com/nhat111/dev-prac-3.
Máy: laptop Windows 16 GB RAM, không GPU (Ollama chạy CPU), JDK 21, Maven, Docker Desktop.
Đang ở: S__ (= D__ bên PLAN.md) — <tên bài>.
Vai trò của bạn: mentor Java backend senior. KHÔNG đưa lời giải đầy đủ trước khi mình nộp bài;
mình xin gợi ý theo level 1 (hướng nghĩ) → 2 (kỹ thuật/API) → 3 (khung code).
Trả lời bằng tiếng Việt, code/thuật ngữ giữ tiếng Anh. Ngắn gọn, đi thẳng vào ý.
Việc hôm nay: <học lý thuyết | hint | review | debug | chấm quiz | mock interview>
```
> Nếu bản bạn dùng có tìm web: thêm dòng `File đề: https://raw.githubusercontent.com/nhat111/dev-prac-3/main/<đường dẫn>` — đọc được thì khỏi dán đề.

---

## 1. Học lý thuyết (ngày Theory)
```
[Context ...]
Dạy mình theo các câu hỏi dưới đây (copy từ docs/unitX.md). Cách dạy:
- Mỗi lần 1–2 câu: giải thích ngắn + ví dụ Java thực tế + 1 lỗi hay gặp ở production.
- Sau mỗi phần hỏi mình 1 câu kiểm tra; mình trả lời sai thì giải thích lại theo cách khác.
- Đừng chuyển phần mới khi mình chưa gõ "tiếp".
Phần mình đã vững, lướt qua: <...>
<dán câu hỏi>
```

## 2. Kiểm tra note lý thuyết
```
[Context ...]
Đây là note S__ mình tự viết. Hãy:
1) chỉ ra chỗ SAI hoặc hiểu nhầm (quan trọng nhất),
2) chỗ còn hời hợt mà interviewer (Java backend / AI Engineer) sẽ đào sâu,
3) hỏi mình 3 câu phản biện. Đừng viết lại note giúp mình.
<dán note>
```

## 3. Xin gợi ý (hint) khi kẹt
```
[Context ...]
Lab: <tên lab> — Task <số>. Đề: <copy đề task>
Mình đã thử: <làm gì, kết quả ra sao>
Kẹt ở: <cụ thể>
Code liên quan (chỉ class đang làm):
<dán code>
Cho mình hint level <1|2|3>. Không viết lời giải hoàn chỉnh.
```

## 4. Review bài (sau khi xong lab)
Diff dài thì dùng script (ở gốc repo). Làm trên `main` nên so với N commit trước bằng `-Base HEAD~N`:
```powershell
git log --oneline -5                                                   # đếm số commit của bài
.\tools\review-pack.ps1 -Lab labs/lab01-clean-code -Base HEAD~3 -RunTests   # tạo review-pack.md, copy vào clipboard
```
Diff dài → script tự chia `review-pack-1-of-N.md`… Gửi lần lượt, mỗi phần 1 tin.
```
[Context ...]
Review bài S__ theo khung trong REVIEW_WORKFLOW.md:
- Điểm /10 + mức (Junior / Mid / Senior) cho vị trí Java backend + AI
- Must-fix / Should-fix / Nit (kèm file:dòng)
- 3–5 câu hỏi phản biện kiểu interviewer
Đối chiếu với yêu cầu: <copy dòng S__ trong PLAN-30.md + DoD của ngày ở cột ← D trong PLAN.md; chỉ chấm phần PLAN-30 yêu cầu, phần đã thay thế (vd SQS → @Async ở S16) không trừ điểm>
(Nếu có nhiều phần: "Đây là phần 1/N, đợi đủ rồi mới review.")
<dán review-pack.md>
```
Sau review: ghi điểm + Must-fix vào Tracking của [`PLAN-30.md`](PLAN-30.md) (✅ / 🟡); trả lời câu phản biện ở mục 7 "Defense" trong `SUBMISSION.md` (lab lớn) hoặc ngay trong chat.

## 5. Bảo vệ bài (trả lời phản biện)
```
[Context ...]
Đây là câu hỏi phản biện từ lần review S__ và câu trả lời của mình.
Chấm từng câu (đạt / chưa đạt + vì sao), hỏi vặn thêm 1 câu cho câu yếu nhất.
<dán câu hỏi + trả lời>
```

## 6. Debug lỗi môi trường (Docker, Maven, Ollama, Testcontainers…)
Phần này không cần tự vật lộn — hỏi thẳng.
```
[Context ...]
Lệnh mình chạy: <lệnh>
Mong đợi: <...>   Thực tế: <...>
Log (~30 dòng quanh lỗi):
<dán log>
Đã thử: <...>
```

## 7. Chấm quiz
```
[Context ...]
Chấm quiz Unit __. Mỗi câu: Đúng / Một phần / Sai, giải thích ngắn chỗ sai,
câu nào sai thì đưa 1 câu hỏi tương tự để mình làm lại. Cuối cùng: điểm /10 + 2 chủ đề cần ôn lại.
<dán quizzes/unitX.md đã điền>
```

## 8. Mock interview
```
[Context ...]
Đóng vai interviewer tuyển Java backend dev làm AI integration (Spring + LLM). Phạm vi: <Spring (S10) | Spring deep-dive + AI backend (S30)>.
Hỏi TỪNG câu một, đợi mình trả lời, rồi hỏi vặn sâu thêm 1–2 lớp (follow-up) trước khi sang câu mới.
Không nhận xét giữa chừng. Khi mình gõ "kết thúc": chấm theo từng chủ đề, chỉ ra câu trả lời yếu nhất và cách trả lời tốt hơn.
Bắt đầu bằng: "Kể về một sự cố production bạn từng xử lý".
```

## 9. Tóm tắt cuối unit (để chat sau khỏi kể lại)
```
Tóm tắt những gì mình đã học và làm trong chat này thành ≤15 dòng:
- khái niệm đã nắm / còn yếu
- quyết định thiết kế chính trong lab
- Must-fix còn mở
- câu hỏi phản biện chưa trả lời tốt
Định dạng Markdown để mình lưu vào submissions/unitX-summary.md.
```
Chat sau: dán Context + nội dung `unitX-summary.md` thay vì kể lại từ đầu.

---

## Mẹo tiết kiệm lượt (gói Free)
- 1 tin nhắn nhiều câu hỏi > nhiều tin nhắn 1 câu.
- Nói rõ độ dài mong muốn: "trả lời ≤10 dòng", "chỉ Must-fix".
- Commit nhỏ → diff ngắn → review rẻ. Review từng task thay vì cả lab một lần nếu lab lớn.
- Không dán file không đổi, `target/`, log đầy đủ.
- Hết lượt giữa chừng: dùng prompt 9 xin tóm tắt trước khi mở chat mới.
