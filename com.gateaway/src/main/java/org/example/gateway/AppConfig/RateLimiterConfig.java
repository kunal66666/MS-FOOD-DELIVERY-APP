package org.example.gateway.AppConfig;

import org.springframework.cloud.gateway.filter.ratelimit.KeyResolver;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Bean;
import org.springframework.cloud.gateway.filter.ratelimit.RedisRateLimiter;
import reactor.core.publisher.Mono;

import java.util.Objects;

@Configuration
public class RateLimiterConfig {

    @Bean
    public RedisRateLimiter redisRateLimiter() {
        return new RedisRateLimiter(
                5,  // replenishRate (requests per second)
                10  // burstCapacity
        );
    }

//    Does Spring Cloud Gateway support sliding window?
//
//    No, it uses Redis-backed token bucket algorithm. For sliding window,
//    we need custom Redis implementation or external API gateway like Kong or Envoy.

//    For 95% production systems:
//
//            👉 Token Bucket (RedisRateLimiter) is enough
//👉 It handles burst + distributed scaling
//👉 More efficient
//    It is Spring Cloud Gateway’s distributed rate
//    limiter that uses Redis to control request flow.
//            It implements the Token Bucket Algorithm.
    //replenishRate = 5
    //👉 5 tokens added every second
    //👉 Means 5 requests per second allowed

//    burstCapacity = 10
//👉 Maximum bucket size = 10
//👉 Allows short burst of 10 requests instantly
//Bucket size = 10
//    Every second → 5 new tokens added
//    Each request → consumes 1 token


    //KeyResolver in Spring Cloud Gateway Rate Limiter determines who to rate limit — it extracts a key from the request to identify the caller.

    @Bean(name = "keyResolver")
    public KeyResolver userKeyResolver() {
        return exchange -> {
            String ip = exchange.getRequest()
                    .getHeaders()
                    .getFirst("X-Forwarded-For");

            if (ip == null || ip.isEmpty()) {
                var remoteAddress = exchange.getRequest().getRemoteAddress();
                if (remoteAddress != null) {
                    ip = remoteAddress.getAddress().getHostAddress();
                } else {
                    ip = "unknown";
                }
            }

            return Mono.just(ip);
        };
    }


//    @Bean(name="keyResolver")
//    public KeyResolver userKeyResolver() {
//        return exchange ->
//                Mono.just(Objects.requireNonNull(exchange.getRequest()
//                                .getRemoteAddress())
//                        .getAddress()
//                        .getHostAddress());
//    }

//    /exchange.getRequest().getRemoteAddress()
//    Gets client IP address
//    .getAddress().getHostAddress()
//    Extracts actual IP string.

//    In production, getRemoteAddress() often returns:
    //Load balancer IP

    //Use X-Forwarded-For header first.


}
