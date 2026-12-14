# Lab 05 — API Security cho order-service (plan D20–D21, ~2 × 180')

> Bổ sung ngoài syllabus (syllabus chỉ có "Security basics" ở Day 9). Lý do: order-service đến cuối khoá vẫn **không có auth** — lỗ hổng lớn nhất khi phỏng vấn Dev3, và là nền cho bài tool calling ở Lab 13.
> Code làm trong [`labs/order-service`](../order-service/) (branch `d20-security`). Lý thuyết: [`docs/unit3-application-layer.md`](../../docs/unit3-application-layer.md) mục **Security deep-dive**.

## Bối cảnh
3 role: `CUSTOMER` (chỉ thấy đơn của mình), `STAFF` (xem mọi đơn, đổi trạng thái), `ADMIN` (quản lý sản phẩm).
Không dùng IdP ngoài để giữ lab free & nhẹ: app **tự phát JWT** (đóng vai authorization server đơn giản) và **tự verify** như một resource server. Bonus: thay bằng Keycloak.

## Phần 1 (D20) — Authentication & Authorization
1. Dependencies: `spring-boot-starter-security`, `spring-boot-starter-oauth2-resource-server` (verify JWT bằng Nimbus có sẵn).
2. Bảng `users(id, email UNIQUE, password_hash, role, customer_id)`; password hash bằng **BCrypt/Argon2** qua `PasswordEncoder`. Seed 4 user (2 customer, 1 staff, 1 admin) bằng Flyway/data script.
3. `POST /api/v1/auth/login` → access token JWT (RS256, **TTL 15'**, claims: `sub`, `role`, `customerId`, `jti`). Private key đọc từ file/env, **không commit** (`.gitignore`), có script sinh key.
4. `SecurityFilterChain`: stateless (`SessionCreationPolicy.STATELESS`), CSRF tắt **có giải thích vì sao an toàn với API dùng Bearer token**, rule theo URL + `@EnableMethodSecurity`.
   | Endpoint | Ai được |
   |---|---|
   | `GET /api/v1/products/**` | public |
   | `POST/PUT/DELETE /api/v1/products/**` | ADMIN |
   | `POST /api/v1/orders` | CUSTOMER (customerId lấy **từ token**, không từ body) |
   | `GET /api/v1/orders/{id}` | chủ đơn hoặc STAFF |
   | `PATCH /api/v1/orders/{id}/status` | STAFF |
   | `/actuator/health` | public; actuator còn lại | ADMIN hoặc chỉ mở trên management port riêng |
5. **Ownership check (chống IDOR/BOLA)** — OWASP API #1. Tự chọn cách và so sánh trong SUBMISSION: `@PreAuthorize("@orderAuthz.canRead(#id, authentication)")` vs kiểm tra trong service vs query `findByIdAndCustomerId`. Trả **403 hay 404** khi đơn không thuộc về mình? (gợi ý: lộ thông tin tồn tại).
6. Lỗi bảo mật trả **ProblemDetail** thống nhất với Day 10: 401 (thiếu/sai/hết hạn token — có header `WWW-Authenticate`) và 403. Không lộ lý do chi tiết ("user không tồn tại" vs "sai mật khẩu" → cùng 1 message).

## Phần 2 (D21) — Hardening & Test
7. **Test** (bắt buộc cho mọi rule ở bảng trên): `spring-security-test` với `jwt()` request post-processor / `@WithMockUser`; test token hết hạn, sai chữ ký, sai role, đơn của người khác.
8. Login brute-force: rate limit theo email + IP (in-memory Bucket4j hoặc tự viết token bucket — tái dùng Unit 4); khoá tạm sau N lần sai.
9. CORS cấu hình rõ origin cho 1 frontend giả định (`http://localhost:5173`), không dùng `*` kèm credentials.
10. Không log token/password; mask `Authorization` header trong log request (nối Day 22 structured logging).
11. **Service-to-service** (inventory-service ở Lab 08): viết `docs/s2s-auth.md` so sánh client-credentials JWT / mTLS / network policy + IAM (trên AWS). Không bắt buộc code.
12. **OWASP API Security Top 10 (2023)** — `owasp-review.md`: với từng mục, API của bạn đã chống chưa, bằng gì, còn hở gì.

## Bonus
- Refresh token (lưu DB, rotate, revoke khi logout) — và giải thích vì sao access token JWT không revoke được ngay.
- Thay phần tự phát token bằng **Keycloak** (Docker) — app chỉ còn là resource server; so sánh độ phức tạp.

## Câu hỏi phản biện (chuẩn bị trước)
- JWT stateless: user bị khoá tài khoản thì token cũ còn dùng được bao lâu? Giảm thiểu thế nào?
- Vì sao không đặt `customerId` trong request body cho `POST /orders`?
- HS256 vs RS256 — khi nào chọn cái nào? Khi có nhiều service verify token thì sao?
- `@PreAuthorize` trên method `private` hoặc gọi nội bộ (self-invocation) có chạy không? (nối Day 9 AOP)
