package com.example.ratelimiter.service;

import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.MeterRegistry;
import org.springframework.stereotype.Service;

@Service
public class MetricsService {

    private final Counter allowedRequests;
    private final Counter blockedRequests;

    public MetricsService(MeterRegistry meterRegistry) {

        this.allowedRequests =
                Counter.builder("rate_limit.allowed")
                        .description("Allowed Requests")
                        .register(meterRegistry);

        this.blockedRequests =
                Counter.builder("rate_limit.blocked")
                        .description("Blocked Requests")
                        .register(meterRegistry);
    }

    public void incrementAllowed() {
        allowedRequests.increment();
    }

    public void incrementBlocked() {
        blockedRequests.increment();
    }
}