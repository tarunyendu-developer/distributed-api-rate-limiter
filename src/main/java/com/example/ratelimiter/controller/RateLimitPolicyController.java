package com.example.ratelimiter.controller;

import com.example.ratelimiter.model.RateLimitPolicy;
import com.example.ratelimiter.service.RateLimitPolicyService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/rate-limit/config")
@RequiredArgsConstructor
public class RateLimitPolicyController {

    private final RateLimitPolicyService policyService;

    @GetMapping
    public List<RateLimitPolicy>getPolicies() {
        return policyService.getAllPolicies();
    }

    @PostMapping
    public RateLimitPolicy createPolicy(@Valid @RequestBody RateLimitPolicy policy) {
        return policyService.createPolicy(policy);
    }

    @PutMapping("/{id}")
    public RateLimitPolicy updatePolicy(@PathVariable String id, @Valid @RequestBody RateLimitPolicy policy) {
        return policyService.updatePolicy(id, policy);
    }

    @DeleteMapping("/{id}")
    public void deletePolicy(@PathVariable String id) {
        policyService.deletePolicy(id);
    }
}