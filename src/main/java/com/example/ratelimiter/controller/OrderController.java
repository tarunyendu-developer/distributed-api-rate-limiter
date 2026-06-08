package com.example.ratelimiter.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class OrderController {

    @PostMapping("/api/orders")
    public String createOrder() {
        return "Order Created Successfully";
    }
}