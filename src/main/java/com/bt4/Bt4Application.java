package com.bt4;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Spring Boot Application với cấu hình Logging
 *
 * Chạy Dev: ./gradlew bootRun --args='--spring.profiles.active=dev'
 * Chạy Prod: ./gradlew bootRun --args='--spring.profiles.active=prod'
 */
@SpringBootApplication
public class Bt4Application {

    private static final Logger logger = LoggerFactory.getLogger(Bt4Application.class);

    public static void main(String[] args) {
        SpringApplication.run(Bt4Application.class, args);

        // Ví dụ logging ở các mức khác nhau
        logger.debug("DEBUG: Detailed information for developers only");
        logger.info("========================================");
        logger.info("Application started successfully!");
        logger.info("========================================");
        logger.warn("WARN: This is a warning message");
        logger.error("ERROR: This is an error message");
    }

}
