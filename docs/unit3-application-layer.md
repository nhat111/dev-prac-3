# Unit 3 — Application Layer (Day 9–12)

## Day 9 — Spring Boot Advanced
1. Bean lifecycle, `@Configuration` proxyBeanMethods, auto-configuration & `@Conditional*`.
2. AOP: JDK dynamic proxy vs CGLIB; vì sao self-invocation bỏ qua `@Transactional`/`@Async`/`@Cacheable`? `private` method thì sao?
3. `@Transactional`: propagation (REQUIRED, REQUIRES_NEW, NESTED), rollback rule (checked exception!), `readOnly`, transaction boundary nên đặt ở đâu.
4. JPA: N+1, `fetch join`/`@EntityGraph`, `open-in-view` (vì sao nên tắt), dirty checking.
5. DTO vs Entity: vì sao không trả Entity ra API (lazy loading, lộ field, coupling, vòng lặp JSON). Mapping: tay / MapStruct / record.
6. Global exception handling: `@RestControllerAdvice`, `ProblemDetail` (RFC 7807/9457), error code nghiệp vụ.
7. Validation: Bean Validation, group, custom constraint; validate ở controller vs domain.
8. Spring Batch: Job/Step, chunk-oriented, reader/processor/writer, restartability, skip/retry.
9. Security basics: filter chain, authentication vs authorization, JWT stateless, CORS/CSRF, method security, OWASP top 10 liên quan API.

## Day 10 — Lab: `labs/order-service` (xem `labs/order-service/README.md` mục Day 10)

## Day 11 — Testing Strategy
1. Test pyramid vs testing trophy. Unit test "unit" là gì — class hay behavior?
2. Mock vs stub vs spy vs fake. "Don't mock what you don't own" nghĩa là gì?
3. Mockito: `when/thenReturn`, `verify`, `ArgumentCaptor`, strict stubs. Khi nào verify là test tồi (test implementation)?
4. Slice test: `@WebMvcTest`, `@DataJpaTest`; full: `@SpringBootTest`. Context caching & vì sao `@MockBean`/`@MockitoBean` làm test chậm.
5. Testcontainers: vì sao H2 không thay được MySQL thật; `@ServiceConnection`; reuse container.
6. Test data: builder/object mother; test độc lập thứ tự; flaky test nguyên nhân thường gặp.
7. Coverage có ý nghĩa gì / không có ý nghĩa gì. Mutation testing (PIT) là gì?

## Day 12 — Lab: test cho `order-service` + Quiz `quizzes/unit3.md`
