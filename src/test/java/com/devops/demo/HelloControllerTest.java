package com.devops.demo;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class HelloControllerTest {

    @Test
    void testHome() {

        HelloController controller = new HelloController();

        String response = controller.home();

        assertEquals(
            "Welcome to DevOps CI/CD Project!",
            response
        );
    }

    @Test
    void testHealth() {

        HelloController controller = new HelloController();

        assertEquals(
            "Application is running successfully!",
            controller.health()
        );
    }
}
