package com.kartik.ratelimiter.controller;

import com.kartik.ratelimiter.model.RedisRequest;
import com.kartik.ratelimiter.service.RedisService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/redis")
@RequiredArgsConstructor
public class RedisController {

    private final RedisService redisService;

    @PostMapping("/set")
    public String set(@RequestBody RedisRequest request) {

        redisService.save(request.getKey(), request.getValue());

        return "Saved successfully!";
    }

    @GetMapping("/get-key")
    public ResponseEntity<?> get(@RequestParam String key) {

        Object value = redisService.get(key);

        if (value == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(value);
    }

    @DeleteMapping("/delete-key")
    public String delete(@RequestParam String key) {

        boolean deleted = redisService.delete(key);

        return deleted ? "Deleted" : "Key not found";
    }
}