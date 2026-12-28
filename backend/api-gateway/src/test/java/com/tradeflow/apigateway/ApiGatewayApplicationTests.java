
package com.tradeflow.apigateway;

import org.junit.jupiter.api.Test;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import static org.junit.jupiter.api.Assertions.assertTrue;

class ApiGatewayApplicationTests {

    @Test
    void applicationHasSpringBootConfiguration() {
        assertTrue(
                ApiGatewayApplication.class.isAnnotationPresent(
                        SpringBootApplication.class
                )
        );
    }

}
