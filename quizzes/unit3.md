# Quiz Unit 3 — Application Layer
1. Method `public void placeOrder()` (không transactional) gọi `this.saveOrder()` có `@Transactional`. Có transaction không? Vì sao? 3 cách sửa.
2. `@Transactional` method ném `IOException` (checked) — có rollback không?
3. Vì sao nên `spring.jpa.open-in-view=false`?
4. Nêu 3 lý do không trả JPA Entity trực tiếp từ controller.
5. Mô tả format lỗi API bạn sẽ chuẩn hoá (field nào, vì sao).
6. N+1 query là gì? Phát hiện thế nào trong test?
7. `@WebMvcTest` load những bean nào? Khi nào dùng nó thay vì `@SpringBootTest`?
8. Vì sao repository test nên chạy trên MySQL (Testcontainers) thay vì H2? Cho 2 ví dụ khác biệt.
9. Test chỉ `verify(repo).save(any())` — điểm yếu là gì?
10. JWT stateless: logout/revoke token thế nào?

## Phần Security (làm ở D21)
11. 401 khác 403 thế nào? Cho ví dụ mỗi loại trong order-service.
12. Khách gọi `GET /api/v1/orders/123` và nhận được đơn của người khác. Lỗ hổng tên gì? Sửa ở tầng nào, test thế nào?
13. Vì sao tắt CSRF an toàn với API stateless dùng Bearer token, nhưng không an toàn nếu dùng cookie session?
14. Admin khoá một tài khoản. Access token JWT (TTL 15') của user đó còn dùng được không? Nêu 2 cách giảm thiểu.
15. Lưu mật khẩu bằng SHA-256 + salt có đủ không? Vì sao BCrypt/Argon2 tốt hơn?
