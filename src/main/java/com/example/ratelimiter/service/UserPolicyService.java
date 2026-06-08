package com.example.ratelimiter.service;

import org.springframework.stereotype.Service;

@Service
public class UserPolicyService {

    public long getLimit(String apiKey) {

        if ("premium-key".equals(apiKey)) {
            return 1000;
        }

        return 100;
    }

    public long getWindow() {
        return 60;
    }
}