package uz.example.database_initilizer;


import lombok.extern.slf4j.Slf4j;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import uz.example.aop.Logging;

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
        log.info("Transaction-ID {} - Refreshing monthly_product_creation materialized view...", Logging.getTransactionId());
        try {
            jdbcTemplate.execute("REFRESH MATERIALIZED VIEW monthly_product_creation;");
            log.info("Transaction-ID {} - monthly_product_creation refreshed successfully.", Logging.getTransactionId());
        } catch (Exception e) {
            log.error("Transaction-ID {} - Error refreshing materialized view: " + e.getMessage(), Logging.getTransactionId());
        }
    }
}
