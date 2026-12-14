# Quiz Unit 1 — Foundation (15 phút, không tra cứu)
Ghi câu trả lời ngay dưới mỗi câu. Câu tự luận: tối đa 3–4 dòng.

1. Class `ReportService` vừa query DB, vừa format PDF, vừa gửi email. Vi phạm nguyên tắc nào? Tách thế nào?
2. Đoạn sau vi phạm SOLID nào? `if (shape instanceof Circle) ... else if (shape instanceof Square) ...`
3. (Đúng/Sai) DIP nghĩa là "dùng Spring `@Autowired`". Giải thích.
4. Khi nào Strategy pattern là over-engineering?
5. Vì sao double-checked locking cần `volatile`? Viết holder idiom.
6. Decorator khác Inheritance ở điểm nào khi cần kết hợp nhiều hành vi (vd: logging + caching + retry)?
7. Kể 3 code smell và refactoring tương ứng.
8. `@EventListener` vs `@TransactionalEventListener(phase = AFTER_COMMIT)` — khi nào cần cái sau?
9. Builder giải quyết vấn đề gì? Làm sao bảo đảm required field khi dùng Builder?
10. Tình huống: team muốn tạo `BaseService<T>` generic cho mọi CRUD service. Bạn phản biện thế nào?
