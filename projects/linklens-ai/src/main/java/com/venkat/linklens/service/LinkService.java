package com.venkat.linklens.service;

import org.springframework.stereotype.Service;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

/**
 * THE CHEF (@Service) for URL Shortening:
 * Day 55 uses an in-memory thread-safe ConcurrentHashMap so we can focus
 * cleanly on REST inputs & HTTP status codes before adding SQL on Day 56.
 */
@Service
public class LinkService {

    private static final String BASE62_CHARS =
            "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";

    // Thread-safe storage (like our Week 3 ConcurrentHashMap + AtomicLong!)
    private final ConcurrentHashMap<String, String> urlStore = new ConcurrentHashMap<>();
    private final AtomicLong idCounter = new AtomicLong(10000);

    /**
     * Generates a unique Base62 short code and saves the mapping.
     */
    public String shortenUrl(String originalUrl) {
        long uniqueId = idCounter.getAndIncrement();
        String shortCode = encodeBase62(uniqueId);
        urlStore.put(shortCode, originalUrl);
        return shortCode;
    }

    /**
     * Looks up the original URL for a given short code (or null if missing).
     */
    public String getOriginalUrl(String shortCode) {
        return urlStore.get(shortCode);
    }

    /**
     * Converts a base-10 ID (e.g., 10000) into a compact Base62 string (e.g., "2bI").
     */
    private String encodeBase62(long num) {
        if (num == 0) {
            return "0";
        }
        StringBuilder sb = new StringBuilder();
        while (num > 0) {
            int remainder = (int) (num % 62);
            sb.append(BASE62_CHARS.charAt(remainder));
            num /= 62;
        }
        return sb.reverse().toString();
    }
}
