-- Open TWO mysql sessions (S1, S2):  docker exec -it ftjava-mysql-lab04 mysql -uroot -proot shop
-- Run the steps in the given order. After each scenario: SHOW ENGINE INNODB STATUS\G  → copy LATEST DETECTED DEADLOCK.

-- ===== Scenario A: opposite update order (wallet transfer) =====
-- S1: START TRANSACTION; UPDATE wallets SET balance = balance - 100 WHERE customer_id = 1;
-- S2: START TRANSACTION; UPDATE wallets SET balance = balance - 100 WHERE customer_id = 2;
-- S1: UPDATE wallets SET balance = balance + 100 WHERE customer_id = 2;   -- waits
-- S2: UPDATE wallets SET balance = balance + 100 WHERE customer_id = 1;   -- deadlock!

-- ===== Scenario B: gap lock + insert ("check then insert" pattern under REPEATABLE READ) =====
-- (first create the index: CREATE INDEX idx_orders_customer ON orders(customer_id); customer 999999 does not exist)
-- S1: START TRANSACTION; SELECT * FROM orders WHERE customer_id = 999999 FOR UPDATE;
-- S2: START TRANSACTION; SELECT * FROM orders WHERE customer_id = 999999 FOR UPDATE;   -- does NOT block! why?
-- S1: INSERT INTO orders(customer_id,status,total,created_at) VALUES (999999,'NEW',1,NOW());   -- waits
-- S2: INSERT INTO orders(customer_id,status,total,created_at) VALUES (999999,'NEW',1,NOW());   -- deadlock!

-- ===== Scenario C: missing index → UPDATE locks far more rows than expected =====
-- (drop any index on orders.status first)
-- S1: START TRANSACTION; UPDATE orders SET status='CANCELLED' WHERE status='NEW' AND customer_id = 10;
-- S2: START TRANSACTION; UPDATE orders SET total = total WHERE id = 3;   -- blocks?? why, it's a different row
-- Explain with: SELECT * FROM performance_schema.data_locks;
