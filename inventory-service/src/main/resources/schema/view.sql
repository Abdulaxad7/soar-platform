DROP MATERIALIZED VIEW IF EXISTS monthly_product_creation;

CREATE MATERIALIZED VIEW monthly_product_creation AS
SELECT DATE_TRUNC('month', p.created_at) AS created,
       c.category_name                   AS category,
       p.product_name                    AS product,
       AVG(p.product_price)              AS avarage_price,
       AVG(p.product_quantity)           AS avarage_quantity
FROM products p
         JOIN categories c
              ON p.category_id = c.id
WHERE created_at >= DATE_TRUNC('month', NOW())
GROUP BY category,
         created,
         product_name;

REFRESH MATERIALIZED VIEW monthly_product_creation;
