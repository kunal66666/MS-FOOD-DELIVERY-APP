package org.ex.orderservice.ratelimiterinmemory;

import org.springframework.stereotype.Component;

@Component
public class OrderRateLimiter {

    private final InMemoryRateLimiter limiter =
            new InMemoryRateLimiter(20, 10); // burst=20, 10/sec

    public boolean allowRequest() {
        return limiter.tryAcquire();
    }
}


//You built a Token Bucket Rate Limiter.
//
//        Meaning:
//
//Bucket capacity = 20 tokens
//
//Every second → 10 tokens added
//
//Each request → consumes 1 token
//
//If no tokens → request rejected
//
//Now let’s break the code.