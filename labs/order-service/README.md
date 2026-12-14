# order-service — app xuyên suốt (Day 10 → 27)

```bash
mvn -pl labs/order-service spring-boot:run                 # H2 in-memory
mvn -pl labs/order-service spring-boot:run -Dspring-boot.run.profiles=mysql   # MySQL của lab04 (port 3307)
```

Mỗi giai đoạn làm trên **branch riêng** và merge vào `main` sau review — code giai đoạn sau xây trên giai đoạn trước.

## Day 10 — Spring Boot API (~180')
Trước khi code: viết trong SUBMISSION ≥8 vấn đề của `ProductController` & entity hiện tại.
1. Layering: Controller → Service → Repository; constructor injection.
2. DTO (record) cho request/response; **`costPrice` không bao giờ lộ ra**.
3. Validation (`spring-boot-starter-validation`): name not blank, price > 0, stock ≥ 0, sku unique (xử lý thế nào khi 2 request trùng sku cùng lúc?).
4. `@RestControllerAdvice` + `ProblemDetail`: 400 validation (liệt kê field lỗi), 404 not found, 409 conflict, 500 không lộ stacktrace.
5. Pagination + sorting: `GET /api/v1/products?category=&page=&size=&sort=`; giới hạn `size ≤ 100`; whitelist field sort.
6. Order API: `POST /api/v1/orders` (customerId, items[productId, qty]) → kiểm tồn kho, trừ kho, tính total **trong 1 transaction**. Concurrency: 2 người mua món cuối cùng cùng lúc thì sao? (optimistic `@Version` hoặc `UPDATE ... WHERE stock >= ?`).
7. `GET /api/v1/orders/{id}` trả order + items **không bị N+1** (bật `show-sql` để chứng minh).
8. `spring.jpa.open-in-view=false`.
9. Bonus: 1 aspect AOP log thời gian thực thi method service (`@Around`) + giải thích vì sao nó không chạy khi self-invocation.

## Day 12 — Testing (~150')
- Unit test `OrderService` với Mockito (happy path, hết hàng, product không tồn tại).
- `@WebMvcTest` cho controller: validation 400, format ProblemDetail.
- `@DataJpaTest` + Testcontainers MySQL cho repository (query custom, `@Version`).
- 1 `@SpringBootTest` + Testcontainers end-to-end: đặt hàng → kho giảm.
- Test concurrency: 10 thread mua món còn 1 → đúng 1 order thành công.
- JaCoCo report; coverage service ≥80%.

## Day 18/20 — AWS & Resilience → xem [`lab09-aws`](../lab09-aws/), [`lab10-resilience`](../lab10-resilience/)
## Day 22 — DevOps → xem [`lab11-devops`](../lab11-devops/)
## Day 26–27 — AI → xem [`lab13-ai-integration`](../lab13-ai-integration/)
