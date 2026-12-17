package com.devops.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/")
    public String home() {

        return "Welcome to DevOps CI/CD Project!";

    }

    @GetMapping("/hello")
    public String hello() {

        return "Hello from Java Spring Boot Application!";

    }

    @GetMapping("/health")
    public String health() {

        return "Application is running successfully!";

    }

    @GetMapping("/version")
    public String version() {

        return "Application Version: 1.0.0";

    }
}
