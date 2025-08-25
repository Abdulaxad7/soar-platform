CREATE EXTENSION IF NOT EXISTS pg_cron;

CREATE OR REPLACE PROCEDURE refresh_monthly_inventory_summary()
LANGUAGE sql
AS $$
    REFRESH MATERIALIZED VIEW CONCURRENTLY monthly_product_creation;
$$;

SELECT cron.schedule(
               'monthly_inventory_summary_refresh',
               '0 0 1 * *',
               $$CALL refresh_monthly_inventory_summary();$$
);
