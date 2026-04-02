package org.example.gateway.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController
public class FallController {

    @RequestMapping("/fallback/food")
    public Mono<String> foodFallback() {
        return Mono.just("Food service is down. Contact service provider.");
    }

    @RequestMapping("/fallback/restaurant")
    public Mono<String> restaurantFallback() {
        return Mono.just("Restaurant service is down. Contact service provider.");
    }
}
