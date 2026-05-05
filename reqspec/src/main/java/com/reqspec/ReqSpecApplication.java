package com.reqspec;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * To main entry point tou ReqSpec.
 * Apo edw ksekinaei olo to Spring Boot app.
 */
@SpringBootApplication
public class ReqSpecApplication {

    public static void main(String[] args) {
        // Ftiaxnei to Spring context kai shkwnei ton embedded server.
        SpringApplication.run(ReqSpecApplication.class, args);
    }
}
