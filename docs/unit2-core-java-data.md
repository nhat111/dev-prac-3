# Unit 2 — Core Java & Data (Day 5–8)

## Day 5 — Advanced Java & Concurrency
1. Java Memory Model: happens-before, `volatile`, `synchronized`. Vì sao `count++` không atomic?
2. `ThreadPoolExecutor`: core/max/queue/rejection policy. Vì sao `Executors.newFixedThreadPool` + `LinkedBlockingQueue` không giới hạn nguy hiểm ở production?
3. Pool size cho CPU-bound vs IO-bound (công thức Little's Law / Goetz).
4. Virtual Threads (Java 21): mount/unmount, **pinning** (`synchronized` + blocking IO, đã cải thiện ở JDK 24 — JEP 491), vì sao không pool virtual thread, `ThreadLocal` có vấn đề gì.
5. `CompletableFuture`: `thenApply` vs `thenCompose` vs `thenCombine`, `allOf`, `orTimeout`, `exceptionally` vs `handle`. Executor mặc định (`ForkJoinPool.commonPool`) — vì sao không dùng cho IO?
6. Race condition: check-then-act, read-modify-write. Giải pháp: lock, atomic, immutability, confinement.
7. Deadlock: 4 điều kiện Coffman. Phòng: lock ordering, `tryLock` với timeout. Phát hiện: `jstack`, `ThreadMXBean.findDeadlockedThreads()`.
8. `ConcurrentHashMap.computeIfAbsent` có thể gây vấn đề gì nếu function chậm/đệ quy?

**Tài liệu:** Java Concurrency in Practice ch.2,3,5,8,10; [JEP 444](https://openjdk.org/jeps/444); [JEP 491](https://openjdk.org/jeps/491).

## Day 6 — Lab: [`labs/lab03-concurrency`](../labs/lab03-concurrency/)

## Day 7 — Database Design & Optimization (MySQL InnoDB)
1. B+Tree, clustered index (PK) vs secondary index; vì sao secondary index lưu PK → chọn PK UUID ngẫu nhiên ảnh hưởng gì?
2. Composite index: leftmost prefix, thứ tự cột (equality trước, range sau), covering index, index condition pushdown.
3. Khi nào index **không** được dùng: function trên cột, implicit type conversion, `LIKE '%x'`, `OR`, low selectivity.
4. Đọc `EXPLAIN` / `EXPLAIN ANALYZE`: `type` (ALL/index/range/ref/eq_ref/const), `rows`, `Extra` (Using filesort, Using temporary, Using index).
5. Pagination: `OFFSET` lớn chậm vì sao → keyset (seek) pagination.
6. Isolation: READ UNCOMMITTED → SERIALIZABLE; anomalies (dirty read, non-repeatable, phantom, lost update, write skew). MySQL default là gì, MVCC hoạt động ra sao?
7. Locks: record, gap, next-key, insert intention. Vì sao `SELECT ... FOR UPDATE` trên range ở REPEATABLE READ dễ deadlock?
8. Root cause deadlock phổ biến: thứ tự update khác nhau, gap lock + insert, FK, index thiếu → lock nhiều row. Đọc `SHOW ENGINE INNODB STATUS`.
9. Optimistic (`@Version`) vs pessimistic lock — chọn khi nào?

**Tài liệu:** [*Use The Index, Luke!*](https://use-the-index-luke.com/); [MySQL Reference Manual — InnoDB Locking](https://dev.mysql.com/doc/refman/8.4/en/innodb-locking.html); High Performance MySQL 4th.

## Day 8 — Lab: [`labs/lab04-db`](../labs/lab04-db/) + Quiz [`quizzes/unit2.md`](../quizzes/unit2.md)
