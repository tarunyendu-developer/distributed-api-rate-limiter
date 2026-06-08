package com.example.ratelimiter.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI rateLimiterApi() {

        return new OpenAPI()
                .info(new Info()
                                .title("Distributed API Rate Limiter")
                                .version("1.0")
                                .description("Spring Boot Redis Based Distributed Rate Limiter")
                );
    }
}