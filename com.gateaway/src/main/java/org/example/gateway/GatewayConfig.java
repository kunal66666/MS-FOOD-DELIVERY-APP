package org.example.gateway;

import org.springframework.cloud.gateway.filter.ratelimit.KeyResolver;
import org.springframework.cloud.gateway.filter.ratelimit.RedisRateLimiter;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GatewayConfig {

    @Bean
    public RouteLocator routeLocator(
            RouteLocatorBuilder builder,
            RedisRateLimiter redisRateLimiter,
            KeyResolver keyResolver) {

        return builder.routes()

                // =====================================================
                // FOOD SERVICE ROUTE
                // =====================================================
                .route("food-service", r -> r
                        .path("/foods/**")
                        .filters(f -> f
                                .stripPrefix(1)
                                .circuitBreaker(c -> c
                                        .setName("foodCircuitBreaker")
                                        .setFallbackUri("forward:/fallback/food")
                                )
                        )
                        .uri("lb://FOOD-SERVICE")
                )

                // =====================================================
                // RESTAURANT SERVICE ROUTE
                // =====================================================
                .route("restaurant-service", r -> r
                        .path("/restaurants/**")
                        .filters(f -> f
                                .stripPrefix(1)

                                // Circuit Breaker
                                .circuitBreaker(c -> c
                                        .setName("restaurantCircuitBreaker")
                                        .setFallbackUri("forward:/fallback/restaurant")
                                )

                                // Rate Limiter
                                .requestRateLimiter(config -> config
                                        .setRateLimiter(redisRateLimiter)
                                        .setKeyResolver(keyResolver)
                                )
                        )
                        .uri("lb://RESTAURENT-SERVICE")


                )

                .build();
    }
}
