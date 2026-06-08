# Distributed API Rate Limiter

## Overview

Distributed API Rate Limiter is a Spring Boot application that controls API traffic using Redis as a centralized storage mechanism. The application prevents API abuse by limiting the number of requests a client can make within a configurable time window.

The system supports distributed deployment across multiple application instances while maintaining consistent rate limits through Redis.

---

## Features

### Core Features

* Distributed Rate Limiting using Redis
* Fixed Window Counter Algorithm
* API Key Authentication
* Product API
* Order API
* Dynamic Rate Limit Configuration
* Rate Limit Policy Management
* HTTP 429 Response Handling
* Rate Limit Response Headers

### Advanced Features

* Atomic Redis Increment Operations
* Redis Fallback Mechanism
* Monitoring Metrics
* Request Logging
* Whitelist Support
* Premium User Limits
* Validation
* Global Exception Handling
* Swagger/OpenAPI Documentation

---

## Technology Stack

### Backend

* Java 17
* Spring Boot 3
* Spring Security
* Spring Validation

### Database / Cache

* Redis

### Documentation

* Swagger / OpenAPI

### Monitoring

* Spring Boot Actuator
* Micrometer Metrics

### Build Tool

* Maven

---

## Project Structure

src/main/java/com/example/ratelimiter

* config
* controller
* dto
* exception
* filter
* model
* repository
* service

src/main/resources

* application.properties

---

## Rate Limiting Algorithm

### Fixed Window Counter

The application uses the Fixed Window Counter algorithm.

Flow:

1. Client sends request.
2. API key is validated.
3. Redis counter is incremented.
4. Counter is compared against configured limit.
5. Request is allowed or rejected.
6. Counter resets after configured time window.

---

## API Authentication

Every request must include:

X-API-Key: tarun-key

Example:

GET /api/products

Headers:

X-API-Key: tarun-key

---

## Rate Limit Headers

Every successful request contains:

* X-RateLimit-Limit
* X-RateLimit-Remaining
* X-RateLimit-Reset

Example:

X-RateLimit-Limit: 100

X-RateLimit-Remaining: 99

X-RateLimit-Reset: 60

---

## Premium User Support

Normal Users:

* 100 Requests / Minute

Premium Users:

* 1000 Requests / Minute

Example:

X-API-Key: premium-key

---

## Whitelist Support

Internal services bypass rate limiting.

Examples:

* internal-key
* monitoring-key

---

## API Endpoints

### Product API

GET /api/products

Returns available products.

---

### Order API

POST /api/orders

Creates a new order.

---

### Policy Management APIs

#### Get Policies

GET /rate-limit/config

#### Create Policy

POST /rate-limit/config

#### Update Policy

PUT /rate-limit/config/{id}

#### Delete Policy

DELETE /rate-limit/config/{id}

---

## Monitoring Endpoints

### Health Check

GET /actuator/health

### Metrics

GET /actuator/metrics

Custom Metrics:

* rate_limit.allowed
* rate_limit.blocked

---

## Error Responses

### Missing API Key

Status: 401 Unauthorized

{
"status": 401,
"message": "API Key is missing"
}

### Invalid API Key

Status: 401 Unauthorized

{
"status": 401,
"message": "Invalid API Key"
}

### Rate Limit Exceeded

Status: 429 Too Many Requests

Rate Limit Exceeded

---

## Redis Fallback

If Redis becomes unavailable:

* Application automatically switches to in-memory fallback rate limiting.
* Service remains available.
* Requests continue to be controlled using fallback counters.

---

## Running the Application

### Clone Repository

git clone <repository-url>

### Build

mvn clean package

### Run

mvn spring-boot:run

---

## Swagger Documentation

Swagger UI:

http://localhost:8080/swagger-ui/index.html

---

## Actuator Metrics

http://localhost:8080/actuator/metrics

---

## Future Enhancements

* JWT Authentication
* Sliding Window Algorithm
* Token Bucket Algorithm
* Database-backed API Key Management
* Admin Dashboard
* Docker Deployment

---

## Author

Tarun Yendu

Full Stack Developer

Java | Spring Boot | Redis 
