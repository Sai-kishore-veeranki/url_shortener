package com.vsk.urlshortener.service;


import com.vsk.urlshortener.model.UrlMapping;
import com.vsk.urlshortener.repository.UrlMappingRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.Random;

@Service
@RequiredArgsConstructor
public class UrlShortenerService {

    private final UrlMappingRepository repository;

    public String shortenUrl(String originalUrl, LocalDateTime expiryDate) {
        String shortCode = generateShortCode();
        UrlMapping mapping = UrlMapping.builder()
                .shortCode(shortCode)
                .originalUrl(originalUrl)
                .createdAt(LocalDateTime.now())
                .expiresAt(expiryDate)
                .build();
        repository.save(mapping);
        return shortCode;
    }

    public String getOriginalUrl(String shortCode) {
        Optional<UrlMapping> mapping = repository.findByShortCode(shortCode);
        if (mapping.isEmpty() || (mapping.get().getExpiresAt() != null &&
                mapping.get().getExpiresAt().isBefore(LocalDateTime.now()))) {
            throw new RuntimeException("URL expired or not found");
        }
        return mapping.get().getOriginalUrl();
    }

    private String generateShortCode() {
        String chars = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
        StringBuilder code = new StringBuilder();
        Random random = new Random();
        for (int i = 0; i < 8; i++) {
            code.append(chars.charAt(random.nextInt(chars.length())));
        }
        return code.toString();
    }
}
