package com.example.ratelimiter.filter;

import com.example.ratelimiter.service.ApiKeyService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Slf4j
@Component
@RequiredArgsConstructor
public class ApiKeyAuthenticationFilter extends OncePerRequestFilter {

    private final ApiKeyService apiKeyService;

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {

        String apiKey = request.getHeader("X-API-Key");

        // Missing API Key
        if (apiKey == null || apiKey.isBlank()) {

            log.warn("API Key is missing");

            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.setContentType("application/json");

            response.getWriter().write("""
                    {
                      "status": 401,
                      "message": "API Key is missing"
                    }
                    """);

            return;
        }

        // Invalid API Key
        if (!apiKeyService.isValid(apiKey)) {

            log.warn("Invalid API Key: {}", apiKey);

            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.setContentType("application/json");
            response.getWriter().write("""
                    {
                      "status": 401,
                      "message": "Invalid API Key"
                    }
                    """);

            return;
        }

        log.info("Authenticated API Key : {}", apiKey);

        filterChain.doFilter(request, response);
    }
}