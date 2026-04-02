package org.ex.orderservice.functions;

import org.ex.orderservice.dto.OrderDto;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.function.Function;
import java.util.function.Supplier;

@Configuration
public class orderFunctions {

    @Bean
    public Supplier<String> test() {
        return () -> "this is tesing";
    }
//
//    function in Spring Cloud Stream works like this:INPUT topic → [Function processes] → OUTPUT topic
//
//    OrderDto comes in → your code runs → String goes out
    @Bean
    public Function<OrderDto, String> createOrder() {
        return orderDto -> {

            System.out.println("CREATING ORDER");
            System.out.println("orderId: " + orderDto.getOrderId());
            System.out.println("amount: " + orderDto.getAmount());
            System.out.println("status: " + orderDto.getStatus());

            return "Order Created with id: " + orderDto.getOrderId();
        };
    }
}