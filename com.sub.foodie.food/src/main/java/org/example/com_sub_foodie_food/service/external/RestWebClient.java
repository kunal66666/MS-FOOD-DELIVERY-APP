package org.example.com_sub_foodie_food.service.external;

import org.example.com_sub_foodie_food.dto.RestaurentDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

//@Service
public class RestWebClient {


//    @Autowired
//    private  WebClient webClient;
//    public Mono<RestaurentDto> getResById(String id) {
//
//        //THIS IS NON BLOCKING
//        return webClient.get()
//                .uri("/api/v1/restaurents/{id}",id)
//                .retrieve()
//                .bodyToMono(RestaurentDto.class);
//
//    }
}
