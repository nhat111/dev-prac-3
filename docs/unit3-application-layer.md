# Unit 3 — Application Layer (Day 9–12)

## Day 9 — Spring Boot Advanced
1. Bean lifecycle, `@Configuration` proxyBeanMethods, auto-configuration & `@Conditional*`.
2. AOP: JDK dynamic proxy vs CGLIB; vì sao self-invocation bỏ qua `@Transactional`/`@Async`/`@Cacheable`? `private` method thì sao?
3. `@Transactional`: propagation (REQUIRED, REQUIRES_NEW, NESTED), rollback rule (checked exception!), `readOnly`, transaction boundary nên đặt ở đâu.
4. JPA: N+1, `fetch join[`/`](./)@EntityGraph`, `open-in-view` (vì sao nên tắt), dirty checking.
5. DTO vs Entity: vì sao không trả Entity ra API (lazy loading, lộ field, coupling, vòng lặp JSON). Mapping: tay / MapStruct / record.
6. Global exception handling: `@RestControllerAdvice`, `ProblemDetail` (RFC 7807/9457), error code nghiệp vụ.
7. Validation: Bean Validation, group, custom constraint; validate ở controller vs domain.
8. Spring Batch: Job/Step, chunk-oriented, reader/processor/writer, restartability, skip/retry.
9. Security basics: filter chain, authentication vs authorization, JWT stateless, CORS/CSRF, method security, OWASP top 10 liên quan API.

## Day 10 — Lab: [`labs/order-service`](../labs/order-service/) (xem [`labs/order-service/README.md`](../labs/order-service/README.md) mục Day 10)

## Day 11 — Testing Strategy
1. Test pyramid vs testing trophy. Unit test "unit" là gì — class hay behavior?
2. Mock vs stub vs spy vs fake. "Don't mock what you don't own" nghĩa là gì?
3. Mockito: `when/thenReturn`, `verify`, `ArgumentCaptor`, strict stubs. Khi nào verify là test tồi (test implementation)?
4. Slice test: `@WebMvcTest`, `@DataJpaTest`; full: `@SpringBootTest`. Context caching & vì sao `@MockBean`/`@MockitoBean` làm test chậm.
5. Testcontainers: vì sao H2 không thay được MySQL thật; `@ServiceConnection`; reuse container.
6. Test data: builder/object mother; test độc lập thứ tự; flaky test nguyên nhân thường gặp.
7. Coverage có ý nghĩa gì / không có ý nghĩa gì. Mutation testing (PIT) là gì?

## Day 12 — Lab: test cho `order-service` + Quiz [`quizzes/unit3.md`](../quizzes/unit3.md)

## Security deep-dive (plan D20–D21, bổ sung ngoài syllabus — đọc trước khi làm [`labs/lab05-security`](../labs/lab05-security/))
1. Authentication vs Authorization; 401 vs 403.
2. Spring Security filter chain: request đi qua những filter nào; `SecurityContextHolder` & `ThreadLocal` (chuyện gì xảy ra với `@Async`/virtual thread?).
3. Session + cookie vs JWT Bearer: trade-off (revoke, kích thước, CSRF, scale ngang).
4. JWT: header/payload/signature; HS256 vs RS256; claims chuẩn (`sub`, `exp`, `iat`, `jti`, `aud`, `iss`); vì sao **không** để dữ liệu nhạy cảm trong payload.
5. OAuth2 / OIDC ở mức khái niệm: authorization server vs resource server, các grant (authorization code + PKCE, client credentials), access vs refresh token.
6. Password storage: hash vs encrypt; BCrypt/Argon2, salt, work factor.
7. Authorization: role-based vs attribute/ownership-based; **IDOR/BOLA**; `@PreAuthorize` và method security.
8. CORS vs CSRF — chống cái gì, khi nào cần.
9. OWASP API Security Top 10 (2023): đọc lướt cả 10, nắm kỹ API1 (BOLA), API2 (Broken Authentication), API3 (Broken Object Property Level Authorization — liên quan DTO!), API4 (Unrestricted Resource Consumption — liên quan rate limit/page size).

**Tài liệu:** [Spring Security reference](https://docs.spring.io/spring-security/reference/) (Architecture, Resource Server JWT); [OWASP API Security Top 10 2023](https://owasp.org/API-Security/editions/2023/en/0x11-t10/); [OWASP Password Storage Cheat Sheet](https://cheatsheetseries.owasp.org/cheatsheets/Password_Storage_Cheat_Sheet.html).
