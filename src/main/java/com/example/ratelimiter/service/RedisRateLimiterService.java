package com.example.ratelimiter.service;

import com.example.ratelimiter.dto.RateLimitResponse;
import com.example.ratelimiter.repository.RedisRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class RedisRateLimiterService {

    private final RedisRepository redisRepository;
    private final FallbackRateLimiterService fallbackRateLimiterService;
    private final UserPolicyService userPolicyService;

    public RateLimitResponse allowRequest(String apiKey) {

        try {

            long limit = userPolicyService.getLimit(apiKey);
            long window = userPolicyService.getWindow();
            String redisKey = "rate_limit:apikey:" + apiKey;
            Long count = redisRepository.increment(redisKey);

            if (count == 1) {
                redisRepository.expire(redisKey, window);
            }

            Long ttl = redisRepository.ttl(redisKey);
            boolean allowed = count <= limit;
            long remaining = Math.max(0, limit - count);

            return new RateLimitResponse(allowed, limit, remaining, ttl);

        } catch (Exception ex) {

            log.error("Redis unavailable. Using fallback.", ex);
            boolean allowed = fallbackRateLimiterService.allowRequest(apiKey);
            return new RateLimitResponse(allowed, 100, 0, 60);
        }
    }
}