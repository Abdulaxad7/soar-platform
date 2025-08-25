package com.example.database_initilizer;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.util.FileCopyUtils;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Objects;


@Slf4j
@Configuration
@RequiredArgsConstructor
public class DatabaseInitializer {

    private final JdbcTemplate jdbcTemplate;

    @Value("${spring.jpa.init.path}")
    private String initSqlFile;

    @Value("${spring.jpa.process-update.path}")
    private String updateSqlFile;

    @Value("${spring.jpa.view.path}")
    private String viewFile;

    @PostConstruct
    public void init() {
        executeScript("/schema/users.sql");
    }


    private void executeScript(String scriptPath) {
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(
                Objects.requireNonNull(getClass().getResourceAsStream(scriptPath)), StandardCharsets.UTF_8))) {
            StringBuilder sql = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                sql.append(line).append("\n");
            }
            jdbcTemplate.execute(sql.toString());
        } catch (Exception e) {
            log.error("#Error executing script {}: {}", scriptPath, e.getMessage());
        }
    }

    @PostConstruct
    public void execute() {
        extracted(new ClassPathResource(initSqlFile));
        extracted(new ClassPathResource(updateSqlFile));
        extracted(new ClassPathResource(viewFile));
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
