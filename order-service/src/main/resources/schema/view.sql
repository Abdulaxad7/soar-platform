DROP MATERIALIZED VIEW IF EXISTS monthly_order_summary;

CREATE MATERIALIZED VIEW monthly_order_summary AS
SELECT DATE_TRUNC('month', o.order_date) AS order_month,
       o.status,
       o.payment_method,
       o.location,
       COUNT(o.id)                       AS total_orders,
       SUM(oi.quantity)                  AS total_items_ordered,
       COUNT(DISTINCT oi.product_id)     AS total_distinct_products,
       ROUND(AVG(oi.quantity), 2)        AS avg_quantity_per_item
FROM orders o
         JOIN order_items oi
              ON o.id = oi.order_item_id
WHERE o.status IN ('CONFIRMED', 'CANCELED', 'DELIVERED')
  AND o.order_date >= DATE_TRUNC('month', NOW())
GROUP BY order_month,
         o.status,
         o.payment_method,
         o.location;

REFRESH MATERIALIZED VIEW monthly_order_summary;