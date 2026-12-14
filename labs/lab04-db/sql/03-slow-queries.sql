-- For EACH query: 1) record time + EXPLAIN ANALYZE before  2) fix (index and/or rewrite)
-- 3) record after. Put everything in answers.md. Don't change the RESULT of a query.

-- Q1: "My orders" screen
SELECT * FROM orders WHERE customer_id = 4242 ORDER BY created_at DESC LIMIT 20;

-- Q2: admin dashboard — paid orders in a given day
SELECT id, total FROM orders WHERE status = 'PAID' AND DATE(created_at) = CURDATE() - INTERVAL 10 DAY;

-- Q3: login by phone (app sends a number!)
SELECT * FROM customers WHERE phone = 0900004242;

-- Q4: deep pagination on admin list
SELECT * FROM orders ORDER BY id DESC LIMIT 20 OFFSET 400000;

-- Q5: top products by revenue in last 30 days
SELECT p.id, p.name, SUM(oi.qty * oi.unit_price) revenue
FROM order_items oi
JOIN orders o   ON o.id = oi.order_id
JOIN products p ON p.id = oi.product_id
WHERE o.created_at >= NOW() - INTERVAL 30 DAY AND o.status <> 'CANCELLED'
GROUP BY p.id, p.name ORDER BY revenue DESC LIMIT 10;

-- Q6: customers who never ordered
SELECT * FROM customers WHERE id NOT IN (SELECT customer_id FROM orders WHERE status <> 'CANCELLED');

-- Q7: email search (case-insensitive prefix)
SELECT id, email FROM customers WHERE LOWER(email) LIKE 'user4242%';
