package ru.volkus.loyalty;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration;
import ru.volkus.loyalty.userController.User;

@SpringBootApplication(exclude = SecurityAutoConfiguration.class)
public class LoyaltyApplication {

    public static void main(String[] args) {

        SpringApplication.run(LoyaltyApplication.class, args);

    }

}
