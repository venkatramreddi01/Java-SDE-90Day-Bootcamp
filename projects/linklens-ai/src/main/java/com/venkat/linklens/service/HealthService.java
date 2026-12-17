package com.venkat.linklens.service;

import org.springframework.stereotype.Service;

/**
 * THE CHEF (@Service):
 * Holds our business logic. Spring automatically creates ONE instance
 * of this class at startup and injects it wherever needed.
 */
@Service
public class HealthService {

    public String getStatusMessage() {
        return "LinkLens AI backend is alive and serving requests!";
    }
}
