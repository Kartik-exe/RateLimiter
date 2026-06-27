package com.kartik.ratelimiter.service;

import com.kartik.ratelimiter.model.Bucket;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TokenBucketService {

    @Value("${rate.limit.capacity}")
    private int capacity;

    @Value("${rate.limit.refill-rate}")
    private int refillRate;

    private final RedisTemplate<String, Object> redisTemplate;

    public boolean allowRequest(String clientId) {

        String redisKey = "bucket:" + clientId;
        Bucket bucket = (Bucket) redisTemplate.opsForValue().get(redisKey);
        long now = System.currentTimeMillis();

        if (bucket == null) {
            bucket = new Bucket(capacity, now);
        } else {
            refill(bucket, now);
        }

        if (bucket.getTokens() <= 0) {
            redisTemplate.opsForValue().set(redisKey, bucket);
            return false;
        }

        bucket.setTokens(bucket.getTokens() - 1);
        redisTemplate.opsForValue().set(redisKey, bucket);

        return true;
    }

    private void refill(Bucket bucket, long now) {

        long elapsedSeconds = (now - bucket.getLastRefillTokenTime()) / 1000;

        if (elapsedSeconds <= 0)
            return;

        int tokensToAdd = (int) (elapsedSeconds * refillRate);

        if (tokensToAdd > 0) {
            bucket.setTokens(Math.min(refillRate, bucket.getTokens() + tokensToAdd));
            bucket.setLastRefillTokenTime(now);
        }
    }

}
