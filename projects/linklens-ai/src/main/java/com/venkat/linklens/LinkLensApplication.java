package com.venkat.linklens;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Entry point of our Spring Boot application.
 *
 * @SpringBootApplication turns on:
 *   1. Auto-configuration (starts embedded Tomcat web server on port 8080)
 *   2. Component Scan (finds all @RestController and @Service sticky notes)
 */
@SpringBootApplication
public class LinkLensApplication {

    public static void main(String[] args) {
        SpringApplication.run(LinkLensApplication.class, args);
    }
}
