DROP MATERIALIZED VIEW IF EXISTS monthly_user_registration;

CREATE MATERIALIZED VIEW monthly_user_registration AS
SELECT DATE_TRUNC('month', u.created_at)                                  AS user_created,
       c.address                                                          AS user_locations,
       COUNT(u.id)                                                        AS total_users,
       AVG(EXTRACT(YEAR FROM NOW()) - EXTRACT(YEAR FROM c.date_of_birth)) AS average_age
FROM users u
         JOIN customers c
              ON u.id = c.user_id
WHERE created_at >= DATE_TRUNC('month', NOW())
GROUP BY user_created,
         user_locations;

REFRESH MATERIALIZED VIEW monthly_user_registration;



