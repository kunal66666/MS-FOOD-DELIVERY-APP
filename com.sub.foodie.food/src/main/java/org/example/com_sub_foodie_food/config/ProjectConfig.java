package org.example.com_sub_foodie_food.config;

import org.example.com_sub_foodie_food.TestConfig;
import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class ProjectConfig {


//    Q: What is @Profile?
//
//    It allows conditional bean creation based on environment.

    //condtional beans based intevrie question can be ask
    //depend on env we can configurw which component we want to enable or disbale

    @Bean
    @Profile("dev")
    public TestConfig testConfig(){
        return new TestConfig();
    }

    @Bean
    @LoadBalanced
    public RestTemplate getRestTemplate() {
        return new RestTemplate();

    }

//    @Bean
//    public WebClient getWebClient() {
//
//        return WebClient.builder()
//                .baseUrl("http://localhost:9093")
//                .build();
//    }


    @Bean
    @LoadBalanced
    public WebClient.Builder webClientBuilder() {
        return WebClient.builder();
    }

}
