# Lab 04 — DB Optimization (Day 8, ~90–150')

```bash
cd labs/lab04-db && docker compose up -d          # chờ seed xong: docker logs -f ftjava-mysql-lab04
docker exec -it ftjava-mysql-lab04 mysql -uroot -proot shop
```

## Phần 1 — Query optimization ([`sql/03-slow-queries.sql`](sql/03-slow-queries.sql))
- Index/rewrite của bạn để trong `sql/10-my-indexes.sql`.
- `answers.md`: mỗi query ghi **EXPLAIN ANALYZE trước/sau, thời gian, lý do chọn index (thứ tự cột!)**.
- Ràng buộc: tổng số index thêm vào bảng `orders` ≤ 3 → buộc bạn thiết kế index phục vụ nhiều query (trade-off write cost).

## Phần 2 — Deadlock ([`sql/04-deadlock-scenarios.sql`](sql/04-deadlock-scenarios.sql))
- Tái hiện A, B, C. Với mỗi cái: dán đoạn `LATEST DETECTED DEADLOCK`, giải thích lock nào giữ/lock nào chờ, và **fix ở tầng ứng dụng** (thứ tự lock theo id, `INSERT ... ON DUPLICATE KEY`, unique constraint, đổi isolation, retry khi deadlock...).
- Scenario B: vì sao 2 `FOR UPDATE` không chặn nhau?

## Phần 3 — Schema review
Liệt kê ≥5 vấn đề thiết kế trong `01-schema.sql` (thiếu FK? unique email? kiểu dữ liệu? `status` VARCHAR vs ENUM vs bảng lookup?) và đề xuất.
