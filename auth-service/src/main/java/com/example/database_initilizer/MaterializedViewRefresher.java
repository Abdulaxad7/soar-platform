package com.example.database_initilizer;


import com.example.aop.Logging;
import lombok.extern.slf4j.Slf4j;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@EnableScheduling
public class MaterializedViewRefresher {

    private final JdbcTemplate jdbcTemplate;

    public MaterializedViewRefresher(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Scheduled(cron = "0 0 0 1 * ?")
    public void refreshMonthlyOrderSummary() {
        log.info("Transaction-ID {} - Refreshing monthly_user_registration materialized view...", Logging.getTransactionId());
        try {
            jdbcTemplate.execute("REFRESH MATERIALIZED VIEW monthly_user_registration;");
            log.info("Transaction-ID {} - monthly_user_registration refreshed successfully.", Logging.getTransactionId());
        } catch (Exception e) {
            log.error("Transaction-ID {} - Error refreshing materialized view: " + e.getMessage(), Logging.getTransactionId());
        }
    }
}
