package Bajaj_test.bajajfinserv;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import Bajaj_test.bajajfinserv.service.WebhookService;
@SpringBootApplication
public class BajajfinservApplication {

    public static void main(String[] args) {
        SpringApplication.run(BajajfinservApplication.class, args);
    }

    @Bean
    public CommandLineRunner run(WebhookService service) {
        return args -> {
            service.executeFlow();
        };
    }
}