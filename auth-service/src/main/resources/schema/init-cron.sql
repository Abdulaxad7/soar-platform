CREATE EXTENSION IF NOT EXISTS pg_cron;

CREATE OR REPLACE PROCEDURE refresh_monthly_user_summary()
LANGUAGE sql
AS $$
    REFRESH MATERIALIZED VIEW CONCURRENTLY monthly_user_registration;
$$;

SELECT cron.schedule(
               'monthly_user_summary_refresh',
               '0 0 1 * *',
               $$CALL refresh_monthly_user_summary();$$
);
