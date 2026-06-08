package com.example.ratelimiter.filter;

import com.example.ratelimiter.dto.RateLimitResponse;
import com.example.ratelimiter.service.MetricsService;
import com.example.ratelimiter.service.RedisRateLimiterService;
import com.example.ratelimiter.service.WhitelistService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Slf4j
@Component
@RequiredArgsConstructor
public class RateLimitFilter extends OncePerRequestFilter {

    private final RedisRateLimiterService rateLimiterService;
    private final WhitelistService whitelistService;
    private final MetricsService metricsService;

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {

        String apiKey = request.getHeader("X-API-Key");

        // API Key validation
        if (apiKey == null || apiKey.isBlank()) {
            log.warn("Request received without API Key");
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.getWriter().write("API Key Required");
            return;
        }

        // Whitelisted APIs bypass rate limiting
        if (whitelistService.isWhitelisted(apiKey)) {
            log.info("Whitelisted API Key detected: {}", apiKey);
            filterChain.doFilter(request, response);
            return;
        }

        // Rate limit check
        RateLimitResponse result = rateLimiterService.allowRequest(apiKey);
        response.setHeader("X-RateLimit-Limit", String.valueOf(result.getLimit()));
        response.setHeader("X-RateLimit-Remaining", String.valueOf(result.getRemaining()));
        response.setHeader("X-RateLimit-Reset", String.valueOf(result.getResetSeconds()));

        // Block request
        if (!result.isAllowed()) {
            metricsService.incrementBlocked();
            log.warn("Rate limit exceeded for API Key: {}", apiKey);
            response.setStatus(HttpStatus.TOO_MANY_REQUESTS.value());
            response.getWriter().write("Rate Limit Exceeded");
            return;
        }

        // Allowed request
        metricsService.incrementAllowed();
        filterChain.doFilter(request, response);
    }
}