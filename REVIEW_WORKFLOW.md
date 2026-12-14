# Review Workflow — cách nộp bài để được review & phản biện

1. **Branch theo ngày plan đang theo (cột A trong PLAN-AI.md):** `git checkout -b a09-spring-api` (từ `main`). Bài Lite: ghi rõ phần đã làm/bỏ trong SUBMISSION.
2. **Commit nhỏ, message rõ** (`refactor: extract DiscountPolicy from OrderProcessor`). Reviewer đọc lịch sử commit để đánh giá *quá trình*, không chỉ kết quả.
3. **Điền `SUBMISSION.md`** trong thư mục lab (copy từ [`templates/SUBMISSION.md`](templates/SUBMISSION.md)). Phần quan trọng nhất là **"Trade-off & chỗ chưa chắc"**.
4. **Chạy `mvn verify`** (hoặc lệnh của lab) — bài nộp đỏ build sẽ bị trả lại.
5. Chạy `.\tools\review-pack.ps1 -Lab <thư mục lab> -RunTests` rồi dán vào chat theo mẫu **mục 4 trong [`PROMPTS.md`](PROMPTS.md)** (hoặc nhắn "review A09" nếu Claude đọc được repo).

## Claude sẽ review theo khung
| Tiêu chí | Trọng số |
|----------|----------|
| Đúng yêu cầu & DoD (PLAN.md; bài Lite theo phạm vi ghi trong PLAN-AI.md) | 30% |
| Thiết kế / trade-off (lý do quyết định) | 25% |
| Chất lượng code & test | 25% |
| Hiểu sâu — trả lời câu hỏi phản biện | 20% |

Mỗi lần review sẽ có:
- **Điểm /10** + mức (Dev2 / Dev2.5 / Dev3).
- **Must-fix** (bug, sai concept), **Should-fix**, **Nit**.
- **3–5 câu hỏi phản biện** kiểu interviewer — trả lời bằng văn bản trong `SUBMISSION.md` mục "Defense".
- Quiz: chấm từng câu, giải thích câu sai.

> Nguyên tắc: Claude không đưa lời giải đầy đủ trước khi bạn nộp. Kẹt quá 45' thì hỏi **gợi ý** (hint level 1 → 2 → 3).
