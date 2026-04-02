package org.example.com_sub_foodie_payment.functions;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.function.Consumer;

@Configuration
public class OrderNotification {

//    yAML definition: orderEvents
//        ↓
//    Spring looks for bean named "orderEvents"
//            ↓
//    Found! Consumer<OrderDto> orderEvents()
//        ↓
//    Spring auto-creates binding name: orderEvents-in-0
//            ↓
//    orderEvents-in-0 listens to: order.event (RabbitMQ)
//            ↓
//    Message arrives → JSON deserialized → OrderDto
//        ↓
//    Your consumer logic runs
    //this orderEvents binding is mapped with orderEvents will be fired
    @Bean
    public Consumer<OrderDto> orderEvents(){
        return orderDto -> {

            System.out.println("order event recived");
            System.out.println("delivery process started");
            System.out.println("order id" + orderDto.getOrderId());
            System.out.println("order status" + orderDto.getStatus());
            System.out.println("order amount " + orderDto.getAmount());
        };
    }
}
