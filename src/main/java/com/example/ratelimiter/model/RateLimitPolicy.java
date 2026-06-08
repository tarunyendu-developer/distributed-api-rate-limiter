package com.example.ratelimiter.model;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RateLimitPolicy {

    private String id;

    @NotBlank(message = "Policy name is required")
    private String policyName;

    @NotBlank(message = "API pattern is required")
    private String apiPattern;

    @Min(value = 1, message = "Limit must be greater than 0")
    private long limit;

    @Min(value = 1, message = "Window seconds must be greater than 0")
    private long windowSeconds;

    private boolean active;
}