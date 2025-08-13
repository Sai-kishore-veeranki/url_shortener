package com.vsk.urlshortener.controller;


import com.vsk.urlshortener.service.UrlShortenerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.time.LocalDateTime;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api")
public class UrlShortenerController {

    private final UrlShortenerService service;

    @PostMapping("/shorten")
    public ResponseEntity<String> shortenUrl(
            @RequestParam String originalUrl,
            @RequestParam(required = false) String expiryDate // yyyy-MM-ddTHH:mm:ss
    ) {
        LocalDateTime expiresAt = expiryDate != null ? LocalDateTime.parse(expiryDate) : null;
        String shortCode = service.shortenUrl(originalUrl, expiresAt);
        return ResponseEntity.ok("Shortened URL: http://localhost:8080/api/" + shortCode);
    }

    @GetMapping("/{shortCode}")
    public ResponseEntity<Void> redirectToOriginal(@PathVariable String shortCode) {
        String originalUrl = service.getOriginalUrl(shortCode);
        return ResponseEntity.status(302).location(URI.create(originalUrl)).build();
    }
    @GetMapping("/original/{shortCode}")
    public String original(@PathVariable String shortCode) {
        return service.getOriginalUrl(shortCode);
    }


}

