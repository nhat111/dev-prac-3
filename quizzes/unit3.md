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
