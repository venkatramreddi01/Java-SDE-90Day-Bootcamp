package com.venkat.linklens.service;

import com.venkat.linklens.model.Link;
import com.venkat.linklens.repository.LinkRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

/**
 * THE CHEF (@Service) — Day 56 Upgrade:
 * Now delegates permanent storage to LinkRepository (the Storekeeper / SQL DB)
 * instead of temporary RAM (ConcurrentHashMap)!
 */
@Service
public class LinkService {

    private static final String BASE62_CHARS =
            "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";

    private final LinkRepository linkRepository;

    // Constructor Injection: Spring passes the Storekeeper automatically!
    public LinkService(LinkRepository linkRepository) {
        this.linkRepository = linkRepository;
    }

    /**
     * Saves the URL to SQL, uses the DB's auto-generated ID (+10000)
     * to compute a unique Base62 short code, and updates the row atomically.
     */
    @Transactional
    public String shortenUrl(String originalUrl) {
        String tempCode = "tmp_" + UUID.randomUUID().toString().substring(0, 8);
        Link saved = linkRepository.save(new Link(tempCode, originalUrl));

        String shortCode = encodeBase62(10000L + saved.getId());
        saved.setShortCode(shortCode);
        linkRepository.save(saved);

        return shortCode;
    }

    /**
     * Looks up the link in SQL, increments analytics clickCount, and returns originalUrl.
     */
    @Transactional
    public String getOriginalUrl(String shortCode) {
        return linkRepository.findByShortCode(shortCode)
                .map(link -> {
                    link.incrementClickCount();
                    linkRepository.save(link);
                    return link.getOriginalUrl();
                })
                .orElse(null);
    }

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
