package com.venkat.linklens.controller;

import com.venkat.linklens.service.LinkService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * THE WAITER (@RestController) for Link endpoints:
 * Handles POST /api/links (create short URL) and GET /api/links/{code} (lookup).
 */
@RestController
@RequestMapping("/api/links")
public class LinkController {

    private final LinkService linkService;

    public LinkController(LinkService linkService) {
        this.linkService = linkService;
    }

    // Request & Response DTO records -> automatically converted from/to JSON!
    public record ShortenRequest(String originalUrl) {}
    public record ShortenResponse(String shortCode, String shortUrl, String originalUrl) {}
    public record LinkLookupResponse(String shortCode, String originalUrl) {}
    public record ErrorResponse(String error) {}

    /**
     * POST /api/links
     * Reads JSON body via @RequestBody, validates input, returns 201 Created or 400 Bad Request.
     */
    @PostMapping
    public ResponseEntity<?> createShortLink(@RequestBody(required = false) ShortenRequest request) {
        if (request == null || request.originalUrl() == null || request.originalUrl().isBlank()) {
            return ResponseEntity.badRequest()
                    .body(new ErrorResponse("originalUrl must not be empty"));
        }

        String url = request.originalUrl().trim();
        if (!url.startsWith("http://") && !url.startsWith("https://")) {
            return ResponseEntity.badRequest()
                    .body(new ErrorResponse("originalUrl must start with http:// or https://"));
        }

        String code = linkService.shortenUrl(url);
        ShortenResponse response = new ShortenResponse(
                code,
                "http://localhost:8080/api/links/" + code,
                url
        );

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    /**
     * GET /api/links/{code}
     * Reads {code} from the URL via @PathVariable, returns 200 OK or 404 Not Found.
     */
    @GetMapping("/{code}")
    public ResponseEntity<?> getOriginalLink(@PathVariable String code) {
        String originalUrl = linkService.getOriginalUrl(code);
        if (originalUrl == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ErrorResponse("Short code '" + code + "' not found"));
        }
        return ResponseEntity.ok(new LinkLookupResponse(code, originalUrl));
    }
}
