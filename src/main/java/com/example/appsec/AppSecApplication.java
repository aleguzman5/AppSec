package com.example.appsec;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Application entry point that boots the Spring context.
 */
@SpringBootApplication
public class AppSecApplication {
    /**
     * Starts the Spring Boot application.
     *
     * @param args runtime arguments
     */
    public static void main(String[] args) {
        SpringApplication.run(AppSecApplication.class, args);
    }
}
