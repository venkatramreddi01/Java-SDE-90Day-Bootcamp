package com.venkat.linklens.controller;

import com.venkat.linklens.service.HealthService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * THE WAITER (@RestController):
 * Listens for HTTP requests from browsers/clients, delegates work to
 * the Service (Chef), and automatically converts Java objects into JSON.
 */
@RestController
@RequestMapping("/api")
public class HealthController {

    private final HealthService healthService;

    // Constructor Injection: Spring passes the HealthService bean automatically
    public HealthController(HealthService healthService) {
        this.healthService = healthService;
    }

    // Java 17 record: concise immutable data carrier -> auto-converted to JSON!
    public record HealthResponse(String status, String message) {}

    @GetMapping("/health")
    public HealthResponse checkHealth() {
        String msg = healthService.getStatusMessage();
        return new HealthResponse("UP", msg);
    }
}
