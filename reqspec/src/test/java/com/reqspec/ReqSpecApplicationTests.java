package com.reqspec;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

/**
 * Verifies that the Spring application context loads successfully,
 * including all JPA entity mappings and auto-configuration.
 */
@SpringBootTest
@ActiveProfiles("test")
class ReqSpecApplicationTests {

    @Test
    void contextLoads() {
        // If the context fails to load (e.g., bad JPA mappings),
        // this test will fail automatically.
    }
}
