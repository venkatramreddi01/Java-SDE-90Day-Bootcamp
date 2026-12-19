package com.venkat.linklens.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

/**
 * THE SQL TABLE MODEL (@Entity):
 * Each Link object represents ONE row in the "links" SQL table.
 */
@Entity
@Table(name = "links")
public class Link {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Auto-increment Primary Key (1, 2, 3...)
    private Long id;

    @Column(nullable = false, unique = true, length = 32)
    private String shortCode;

    @Column(nullable = false, length = 2048)
    private String originalUrl;

    @Column(nullable = false)
    private long clickCount = 0L;

    @Column(nullable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    // JPA requires a public/protected no-arg constructor
    protected Link() {}

    public Link(String shortCode, String originalUrl) {
        this.shortCode = shortCode;
        this.originalUrl = originalUrl;
        this.clickCount = 0L;
        this.createdAt = LocalDateTime.now();
    }

    public Long getId() { return id; }
    public String getShortCode() { return shortCode; }
    public void setShortCode(String shortCode) { this.shortCode = shortCode; }
    public String getOriginalUrl() { return originalUrl; }
    public long getClickCount() { return clickCount; }
    public void incrementClickCount() { this.clickCount++; }
    public LocalDateTime getCreatedAt() { return createdAt; }
}
