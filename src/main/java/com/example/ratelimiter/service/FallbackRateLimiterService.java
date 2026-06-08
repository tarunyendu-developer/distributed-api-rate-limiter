package com.example.ratelimiter.service;

import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class FallbackRateLimiterService {

    private final Map<String, Integer> counter = new ConcurrentHashMap<>();

    public boolean allowRequest(String apiKey) {

        int count = counter.getOrDefault(apiKey, 0);

        if (count >= 100) {
            return false;
        }

        counter.put(apiKey, count + 1);
        return true;
    }
}