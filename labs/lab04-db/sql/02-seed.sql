-- ~50k customers, 2k products, 500k orders, ~1M order_items. Takes 1–3 minutes on first start.
USE shop;
SET SESSION cte_max_recursion_depth = 1000000;

INSERT INTO customers (email, phone, tier, country, created_at)
WITH RECURSIVE seq(n) AS (SELECT 1 UNION ALL SELECT n + 1 FROM seq WHERE n < 50000)
SELECT CONCAT('user', n, '@mail.com'), CONCAT('09', LPAD(n, 8, '0')),
       ELT(1 + (n % 10 = 0) + (n % 50 = 0), 'NORMAL', 'GOLD', 'VIP'),
       ELT(1 + n % 4, 'VN', 'US', 'JP', 'SG'),
       NOW() - INTERVAL (n % 1000) DAY
FROM seq;

INSERT INTO products (sku, name, category, price, stock)
WITH RECURSIVE seq(n) AS (SELECT 1 UNION ALL SELECT n + 1 FROM seq WHERE n < 2000)
SELECT CONCAT('SKU-', LPAD(n, 6, '0')), CONCAT('Product ', n),
       ELT(1 + n % 5, 'BOOK', 'PHONE', 'LAPTOP', 'FOOD', 'TOY'),
       ROUND(1 + RAND(n) * 2000, 2), 100 + n % 500
FROM seq;

INSERT INTO orders (customer_id, status, total, created_at)
WITH RECURSIVE seq(n) AS (SELECT 1 UNION ALL SELECT n + 1 FROM seq WHERE n < 500000)
SELECT 1 + (n * 7919) % 50000,
       ELT(1 + n % 10 DIV 3, 'NEW', 'PAID', 'SHIPPED', 'CANCELLED'),
       ROUND(10 + RAND(n) * 5000, 2),
       NOW() - INTERVAL (n % 730) DAY - INTERVAL (n % 86400) SECOND
FROM seq;

INSERT INTO order_items (order_id, product_id, qty, unit_price)
SELECT o.id, 1 + (o.id * 31 + k.k) % 2000, 1 + (o.id + k.k) % 3, 10.00
FROM orders o JOIN (SELECT 1 AS k UNION ALL SELECT 2) k;

INSERT INTO wallets (customer_id, balance) SELECT id, 1000000 FROM customers;
ANALYZE TABLE customers, products, orders, order_items, wallets;
