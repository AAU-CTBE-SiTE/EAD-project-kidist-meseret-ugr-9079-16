package com.tradeflow.authuserservice;

import org.junit.jupiter.api.Test;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import static org.junit.jupiter.api.Assertions.assertTrue;

class AuthUserServiceApplicationTests {

    @Test
    void applicationHasSpringBootConfiguration() {
        assertTrue(
                AuthUserServiceApplication.class.isAnnotationPresent(
                        SpringBootApplication.class
                )
        );
    }
}
