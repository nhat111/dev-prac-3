# Unit 1 — Foundation (Day 1–4)

## Day 1 — OOP, SOLID, Clean Code
**Tự trả lời trong [`submissions/`](../submissions/) (file `a01-notes.md` theo PLAN-AI, hoặc `d01-notes.md` theo PLAN) (bằng lời của mình, có code ví dụ):**
1. Encapsulation khác "getter/setter cho mọi field" thế nào? Anemic domain model có phải anti-pattern không — khi nào chấp nhận được?
2. SRP: "một lý do để thay đổi" — *ai* là nguồn thay đổi? Cho ví dụ class có 3 actor.
3. OCP với Java hiện đại: interface + polymorphism vs `sealed interface` + pattern matching `switch`. Khi nào switch lại tốt hơn?
4. LSP: vì sao `Square extends Rectangle` vi phạm? Tìm 1 vi phạm LSP trong JDK (gợi ý: `Collections.unmodifiableList`).
5. ISP & DIP: DIP khác DI container thế nào? Spring có làm bạn "tuân thủ DIP" tự động không?
6. Composition over inheritance — cho 1 ví dụ inheritance gây bug khi lớp cha thay đổi (fragile base class).
7. Clean Code: naming, function nhỏ, no side effect, comment "why" không "what". Khi nào **duplicate code chấp nhận được** (rule of three, wrong abstraction)?
8. Liệt kê 5 code smell bạn gặp nhiều nhất ở dự án cũ + refactoring tương ứng (Extract Method, Replace Conditional with Polymorphism, Introduce Parameter Object...).

**Tài liệu:** Clean Code (Martin) ch.2–3,10; Refactoring 2nd ed. (Fowler) ch.3; [*"The Wrong Abstraction"* — Sandi Metz](https://sandimetz.com/blog/2016/1/20/the-wrong-abstraction).

## Day 2 — Lab: [`labs/lab01-clean-code`](../labs/lab01-clean-code/)
Xem README trong lab.

## Day 3 — Design Patterns
1. Strategy vs State vs Template Method — khác ở đâu?
2. Factory Method vs Abstract Factory vs Static factory (`List.of`) — chọn theo tiêu chí gì?
3. Builder: vì sao tốt hơn telescoping constructor? Lombok `@Builder` có nhược điểm gì (validation, required field)?
4. Decorator vs Proxy vs AOP của Spring. `BufferedInputStream` là pattern gì?
5. Observer → Spring `ApplicationEventPublisher` → `@TransactionalEventListener`. Khác nhau về thời điểm chạy?
6. Singleton thread-safe: double-checked locking (vì sao cần `volatile`), holder idiom, enum singleton. Singleton trong Spring (bean scope) khác GoF Singleton thế nào?
7. Anti-patterns: God Object, Service Locator, Pattern-itis (over-engineering), Singleton làm global state.

**Tài liệu:** [refactoring.guru](https://refactoring.guru/design-patterns), Effective Java 3rd (Item 1, 2, 3, 18).

## Day 4 — Lab: [`labs/lab02-design-patterns`](../labs/lab02-design-patterns/) + Quiz [`quizzes/unit1.md`](../quizzes/unit1.md)
