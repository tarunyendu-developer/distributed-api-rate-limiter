package com.example.ratelimiter.service;

import org.springframework.stereotype.Service;

import java.util.Set;

@Service
public class WhitelistService {

    private final Set<String> whitelist =
            Set.of("internal-key", "monitoring-key");

    public boolean isWhitelisted(String apiKey) {
        return whitelist.contains(apiKey);
    }
}