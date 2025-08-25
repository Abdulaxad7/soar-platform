package org.springframework.boot;

import io.github.cdimascio.dotenv.Dotenv;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringBootSecurityStarterApplication {

    public static void main(String[] args) {
        Dotenv dotenv = Dotenv.configure().filename(".env.dev").load();
        dotenv.entries().forEach((entry) -> System.setProperty(entry.getKey(), entry.getValue()));
        SpringApplication.run(SpringBootSecurityStarterApplication.class, args);
    }

}
