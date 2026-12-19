package com.setu.backend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

/**
 * SETU — Unified Factory Management System
 * Entry point for the Spring Boot backend.
 *
 * @EnableScheduling turns on support for @Scheduled jobs
 * (used later for attendance flagging, stock forecasting alerts,
 * and insurance/compliance expiry checks — see docs/Build-Guide.md Step 13 & 16).
 */
@SpringBootApplication
@EnableScheduling
public class SetuBackendApplication {
    public static void main(String[] args) {
        SpringApplication.run(SetuBackendApplication.class, args);
    }
}
