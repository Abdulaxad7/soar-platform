package uz.example;

import io.github.cdimascio.dotenv.Dotenv;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;


@SpringBootApplication
public class ReportServiceApplication {

    public static void main(String[] args) {
        Dotenv dotenv = Dotenv.configure().filename(".env.dev").load();
        dotenv.entries().forEach(env->System.setProperty(env.getKey(), env.getValue()));
        SpringApplication.run(ReportServiceApplication.class, args);
    }

}
