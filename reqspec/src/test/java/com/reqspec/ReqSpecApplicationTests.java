package com.reqspec;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

/**
 * Aplo smoke test gia to Spring context.
 * An kati sto setup einai lathos, tha pesei edw.
 */
// Fortwnei olo to Spring context, oxi mono ena mikro slice.
@SpringBootTest
@ActiveProfiles("test")
class ReqSpecApplicationTests {

    @Test
    void contextLoads() {
        // Den xreiazetai assert, to load tou context einai to test.
    }
}
