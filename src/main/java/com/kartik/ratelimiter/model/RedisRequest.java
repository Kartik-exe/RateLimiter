package com.kartik.ratelimiter.model;

import lombok.Data;

@Data
public class RedisRequest {

    private String key;
    private String value;

}
