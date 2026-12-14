# A01 — SOLID, Clean Code & Design Patterns (Lite: D1 + D3)

> Đề: [`docs/unit1-foundation.md`](../docs/unit1-foundation.md) (Day 1 + Day 3).
> Cách làm: học xong (chat với Claude / đọc tài liệu) → **đóng chat** → tự viết bằng lời của mình. Mỗi câu 3–6 dòng là đủ.
> Ví dụ từ dự án cũ: **đổi tên class/biến**, không dán code công ty.

**Checklist trước khi nộp (Definition of Done):**
- [ ] Mỗi nguyên tắc S, O, L, I, D có 1 ví dụ **vi phạm từ dự án mình từng làm**
- [ ] Mỗi pattern (Strategy, Factory, Builder, Decorator, Observer, Singleton) có diagram ngắn + 1 trường hợp **không nên dùng**
- [ ] Không câu nào bỏ trống; câu chưa chắc thì ghi `❓` để hỏi khi review

---

# Phần 1 — OOP, SOLID, Clean Code (D1)

## 1.1 Encapsulation vs getter/setter; Anemic domain model
**Trả lời:**

**Khi nào anemic model chấp nhận được:**

## 1.2 SRP — "một lý do để thay đổi", ai là nguồn thay đổi?
**Trả lời:**

**Ví dụ vi phạm từ dự án cũ (class có ≥ 2–3 actor):**

## 1.3 OCP — interface + polymorphism vs `sealed interface` + `switch`
**Trả lời:**

**Ví dụ vi phạm từ dự án cũ:**

**Khi nào `switch` lại tốt hơn:**
```java

```

## 1.4 LSP — `Square extends Rectangle`; vi phạm LSP trong JDK
**Trả lời:**

**Vi phạm trong JDK:**

**Ví dụ vi phạm từ dự án cũ:**

## 1.5 ISP & DIP — DIP khác DI container thế nào? Spring có tự làm mình tuân thủ DIP?
**ISP — trả lời + ví dụ vi phạm từ dự án cũ:**

**DIP — trả lời + ví dụ vi phạm từ dự án cũ:**

**DIP vs DI container:**

## 1.6 Composition over inheritance — fragile base class
**Trả lời:**

**Ví dụ inheritance gây bug khi lớp cha đổi:**
```java

```

## 1.7 Clean Code — khi nào duplicate code chấp nhận được?
**Trả lời (naming, function nhỏ, side effect, comment why):**

**Duplicate chấp nhận được khi:**

## 1.8 Năm code smell hay gặp ở dự án cũ
| # | Code smell | Gặp ở đâu (mô tả, đã đổi tên) | Refactoring |
|---|-----------|-------------------------------|-------------|
| 1 | | | |
| 2 | | | |
| 3 | | | |
| 4 | | | |
| 5 | | | |

---

# Phần 2 — Design Patterns (D3)

## 2.1 Strategy vs State vs Template Method
**Khác nhau ở đâu:**

**Strategy — diagram:**
```text

```
**Không nên dùng Strategy khi:**

## 2.2 Factory Method vs Abstract Factory vs static factory (`List.of`)
**Tiêu chí chọn:**

**Factory — diagram:**
```text

```
**Không nên dùng Factory khi:**

## 2.3 Builder vs telescoping constructor; nhược điểm Lombok `@Builder`
**Trả lời:**

**Builder — diagram / code ngắn:**
```java

```
**Không nên dùng Builder khi:**

## 2.4 Decorator vs Proxy vs Spring AOP; `BufferedInputStream` là pattern gì?
**Trả lời:**

**Decorator — diagram:**
```text

```
**Không nên dùng Decorator khi:**

## 2.5 Observer → `ApplicationEventPublisher` → `@TransactionalEventListener`
**Khác nhau về thời điểm chạy:**

**Observer — diagram:**
```text

```
**Không nên dùng Observer khi:**

## 2.6 Singleton thread-safe; Spring bean scope vs GoF Singleton
**Double-checked locking — vì sao cần `volatile`:**

**Holder idiom / enum singleton:**
```java

```
**Spring singleton vs GoF singleton:**

**Không nên dùng Singleton khi:**

## 2.7 Anti-patterns: God Object, Service Locator, Pattern-itis, Singleton làm global state
**Trả lời (mỗi cái 1–2 dòng + đã gặp ở đâu chưa):**

---

# Câu hỏi còn thắc mắc (hỏi khi review)
- ❓

# Review & Defense
> Dán kết quả review (điểm, Must-fix) và trả lời 3 câu phản biện vào đây.

**Điểm:** /10
**Must-fix:**
-

**Câu phản biện & trả lời:**
1.
2.
3.
