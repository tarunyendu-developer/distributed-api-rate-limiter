package com.example.ratelimiter.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RateLimitResponse {

    private boolean allowed;
    private long limit;
    private long remaining;
    private long resetSeconds;
}