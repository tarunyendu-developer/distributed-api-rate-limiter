package com.example.ratelimiter.service;

import com.example.ratelimiter.model.RateLimitPolicy;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.HashOperations;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
@RequiredArgsConstructor
public class RateLimitPolicyService {

    private static final String KEY = "rate_limit:config";

    private final StringRedisTemplate redisTemplate;

    public List<RateLimitPolicy> getAllPolicies() {

        HashOperations<String, String, String> hash = redisTemplate.opsForHash();
        List<RateLimitPolicy> policies = new ArrayList<>();
        Map<String, String> entries = hash.entries(KEY);

        for (Map.Entry<String, String> entry : entries.entrySet()) {

            String[] data = entry.getValue().split(",");

            policies.add(
                    RateLimitPolicy.builder()
                            .id(entry.getKey())
                            .policyName(data[0])
                            .apiPattern(data[1])
                            .limit(Long.parseLong(data[2]))
                            .windowSeconds(Long.parseLong(data[3]))
                            .active(Boolean.parseBoolean(data[4]))
                            .build()
            );
        }

        return policies;
    }

    public RateLimitPolicy createPolicy(RateLimitPolicy policy) {

        redisTemplate.opsForHash().put(KEY,
                policy.getId(),
                policy.getPolicyName()
                        + "," +
                        policy.getApiPattern()
                        + "," +
                        policy.getLimit()
                        + "," +
                        policy.getWindowSeconds()
                        + "," +
                        policy.isActive()
        );

        return policy;
    }

    public RateLimitPolicy updatePolicy(String id, RateLimitPolicy policy) {
        policy.setId(id);
        return createPolicy(policy);
    }

    public void deletePolicy(String id) {
        redisTemplate.opsForHash().delete(KEY, id);
    }
}