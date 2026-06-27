# 🚀 Redis Token Bucket Rate Limiter

A distributed **Rate Limiter** built using **Spring Boot**, **Redis**, and the **Token Bucket Algorithm**. This project demonstrates how APIs can be protected from excessive traffic while allowing controlled bursts of requests.

## 📖 Overview

Rate limiting is an essential mechanism used by modern APIs to:

* Prevent abuse and DDoS attacks
* Protect backend services from overload
* Ensure fair resource usage
* Improve application stability

This project implements the **Token Bucket Algorithm**, where each client is assigned a bucket with a fixed number of tokens. Every incoming request consumes one token. Once the bucket becomes empty, further requests are rejected until new tokens are refilled.

---

## 🏗️ Architecture

```
                    Client
                       │
                       ▼
              RateLimitFilter
                       │
                       ▼
            TokenBucketService
                       │
             Read / Update Bucket
                       │
                       ▼
                    Redis
```

---

## ⚙️ Tech Stack

* Java 21
* Spring Boot 3
* Spring Data Redis
* Redis
* Docker
* Maven
* Lombok

---

## 🧠 Token Bucket Algorithm

Each client owns an independent bucket.

```
Capacity = 5 Tokens

Initial State

🪣
█████  (5 Tokens)
```

Every request consumes one token.

```
Request 1 → 5 → 4 ✅
Request 2 → 4 → 3 ✅
Request 3 → 3 → 2 ✅
Request 4 → 2 → 1 ✅
Request 5 → 1 → 0 ✅
Request 6 → ❌ 429 Too Many Requests
```

Tokens are automatically refilled over time according to the configured refill rate.

---

## 📂 Project Structure

```
src
└── main
    ├── config
    │   └── RedisConfig.java
    │
    ├── controller
    │   ├── HelloController.java
    │   └── RedisController.java
    │
    ├── filter
    │   └── RateLimitFilter.java
    │
    ├── model
    │   ├── Bucket.java
    │   └── RedisRequest.java
    │
    ├── service
    │   ├── RedisService.java
    │   └── TokenBucketService.java
    │
    └── RedisRateLimiterApplication.java
```

---

## ⚡ Features

* Redis-backed distributed rate limiting
* Token Bucket implementation
* Configurable bucket capacity
* Configurable refill rate
* Dockerized Redis
* API-Key based client identification
* Spring Boot Filter implementation
* Simple REST API for testing

---

## 🔧 Configuration

Configure Redis inside `application.properties`

```properties
spring.application.name=redis-rate-limiter

spring.data.redis.host=localhost
spring.data.redis.port=6379

rate.limit.capacity=5
rate.limit.refill-rate=1
```

---

## 🐳 Running Redis

Start Redis using Docker:

```bash
docker run -d \
--name redis-rate-limiter \
-p 6379:6379 \
redis:7-alpine
```

Verify:

```bash
docker ps
```

---

## ▶️ Running the Application

Clone the repository:

```bash
git clone https://github.com/<your-username>/redis-rate-limiter.git
```

Move into the project:

```bash
cd redis-rate-limiter
```

Run the application:

```bash
./mvnw spring-boot:run
```

or

```bash
mvn spring-boot:run
```

---

## 🧪 Testing the Rate Limiter

Endpoint:

```
GET /hello
```

Headers:

```
X-API-KEY: user1
```

Example:

```
GET http://localhost:8080/hello
```

| Request | Response              |
| ------- | --------------------- |
| 1       | 200 OK                |
| 2       | 200 OK                |
| 3       | 200 OK                |
| 4       | 200 OK                |
| 5       | 200 OK                |
| 6       | 429 Too Many Requests |

Wait a few seconds for tokens to refill and the endpoint becomes available again.

---

## 🔍 Redis Storage

Each client receives an independent bucket.

Example keys:

```
bucket:user1
bucket:user2
bucket:user3
```

Each bucket stores:

```json
{
  "tokens": 4,
  "lastRefillTimestamp": 1719498213
}
```

---

## 📌 Current Limitations

This project is intentionally kept simple for learning purposes.

Current implementation:

* Uses RedisTemplate
* Stores bucket state as Redis values
* Refills tokens lazily on incoming requests
* Applies one global rate limit

---

## 🚀 Future Improvements

* Atomic updates using Redis Lua Scripts
* Custom `@RateLimit` annotation
* Per-endpoint rate limiting
* Per-user configuration
* JWT/API Key authentication
* Redis Cluster support
* Sliding Window implementation
* Bucket4j integration
* Micrometer + Prometheus metrics
* Grafana dashboards
* Kubernetes deployment
* CI/CD using GitHub Actions

---

## 📚 What I Learned

This project helped me understand:

* Redis as a distributed cache
* Spring Data Redis
* Servlet Filters
* Token Bucket Algorithm
* Dockerized infrastructure
* API protection techniques
* Designing scalable backend systems

---

## 👨‍💻 Author

**Kartik Nigam**

Backend Developer | Java | Spring Boot | Redis | Distributed Systems
