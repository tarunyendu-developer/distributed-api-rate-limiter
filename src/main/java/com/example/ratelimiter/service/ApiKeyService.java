package com.example.ratelimiter.service;

import org.springframework.stereotype.Service;

import java.util.Set;

@Service
public class ApiKeyService {

    private static final Set<String> VALID_API_KEYS = Set.of(
            "tarun-key",
            "premium-key",
            "internal-key"
    );

    public boolean isValid(String apiKey) {
        return VALID_API_KEYS.contains(apiKey);
    }
}