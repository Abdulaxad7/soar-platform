package uz.example.database_initilizer;

import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ClassPathResource;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;
import org.springframework.util.FileCopyUtils;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

@Slf4j
@Component
public class DatabaseInitializer {

    private final JdbcTemplate jdbcTemplate;

    @Value("${spring.jpa.init.path}")
    private String initSqlFile;

    @Value("${spring.jpa.view.path}")
    private String viewSqlFile;


    public DatabaseInitializer(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }


    @PostConstruct
    public void createView() {
        extracted(new ClassPathResource(initSqlFile));
        extracted(new ClassPathResource(viewSqlFile));
    }

    private void extracted(ClassPathResource resource) {
        String sqlScript;
        try {
            sqlScript = new String(
                    FileCopyUtils.copyToByteArray(resource.getInputStream()),
                    StandardCharsets.UTF_8
            );
        } catch (IOException e) {
            log.error("Exception on executing view: ", e);
            return;
        }

        jdbcTemplate.execute(sqlScript);
    }

}
