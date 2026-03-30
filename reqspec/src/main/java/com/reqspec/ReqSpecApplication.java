package com.reqspec;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main entry point for the ReqSpec application.
 * Bootstraps the Spring Boot context with auto-configuration.
 */
@SpringBootApplication
public class ReqSpecApplication {

    public static void main(String[] args) {
        SpringApplication.run(ReqSpecApplication.class, args);
    }
}
