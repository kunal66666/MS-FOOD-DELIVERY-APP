package org.ex.orderservice.service;

import org.ex.orderservice.dto.OrderCreateRequestDto;
import org.ex.orderservice.dto.OrderDto;
import org.ex.orderservice.entity.Order;
import org.ex.orderservice.ratelimiterinmemory.OrderRateLimiter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.stream.function.StreamBridge;
import org.springframework.integration.support.MessageBuilder;
import org.springframework.messaging.Message;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class OrderService {

    //order repo


    //Use in-memory limiter in OrderService if:
//
//        ✅ createOrder is expensive
//
//Calls Payment service
//
//Calls Inventory service
//
//Writes to DB
//
//Publishes event to RabbitMQ
//
//✅ You want to protect downstream dependencies
//
//✅ You want to limit third-party API calls

    @Autowired
    private StreamBridge  streamBridge;

    private final OrderRateLimiter rateLimiter;


    public OrderService(OrderRateLimiter rateLimiter) {
        this.rateLimiter = rateLimiter;
    }



    public Order createOrder(OrderCreateRequestDto dto){


        if (!rateLimiter.allowRequest()) {
            throw new RuntimeException("Too many requests");
        }

        Order order = new Order();

        order.setOrderId(UUID.randomUUID().toString());
        order.setAmount(dto.getAmount());
        order.setStatus("created");
        order.setUserId(dto.getUserId());
        order.setProductId(dto.getProductId());
        order.setCreateTime(LocalDateTime.now());


        System.out.println("order created"+order.getOrderId());

        //save in ordet to dav

        //or notiificaion service event also
        //publish then event: to payment get intiated

//        order-service  →  orderCreated-out-0  →  order.event (exchange)
//        payment-delivery-service  →  orderEvents-in-0  →  order.event (exchange) ✅

        //orderCreated-out-0  //Direction — out = producer/sender, in = consumer/listener
//       0-  Index — allows multiple inputs/outputs, starts at 0
        //It's a Spring Cloud Stream binding naming convention:
        OrderDto orderDto = new OrderDto(order.getOrderId(),Integer.parseInt(order.getAmount()),order.getStatus());
        Message<OrderDto>  message= MessageBuilder.withPayload(orderDto)
                .setHeader("contentType", "application/json")
                .build();
        streamBridge.send("orderCreated-out-0",message);
        System.out.println("order event published");

        //delivery notificoan

//        streamBridge.send("notify", order);


        return order;

    }

}






//
// rbit mq interanly
//order-service sends message
//        ↓
//RabbitMQ receives it in EXCHANGE (order.event)
//        ↓
//Exchange ROUTES message to QUEUE
//        ↓
//Queue holds message
//        ↓
//payment-delivery-service reads from QUEUE
//        ↓
//Message DELETED from queue ✅
//


//# order-service
//rabbitmq:
//  host: localhost
//  port: 5672        # RabbitMQ port
//
//stream:
//  bindings:
//    orderCreated-out-0:
//      destination: order.event  # → creates EXCHANGE
//

//
//# payment-delivery-service
//stream:
//bindings:
//orderEvents-in-0:
//destination: order.event  # → reads from QUEUE
//group: payment-delivery-service  # → queue name
//```


//Exchange: order.event
//      ↓ routes to
//Queue: order.event.payment-delivery-service
//      ↓ consumed by
//payment-delivery-service
//      ↓
//Message GONE after reading ❌







//
//
//
//## Internal Working
//```
//order-service sends message
//        ↓
//Kafka receives in TOPIC (order.event)
//        ↓
//Topic split into PARTITIONS
//        ↓
//Message STORED in partition
//        ↓
//payment-delivery-service reads from partition
//        ↓
//Message STAYS in topic ✅ (not deleted)
//
//# order-service
//kafka:
//  bootstrap-servers: localhost:9092
//
//stream:
//  bindings:
//    orderCreated-out-0:
//      destination: order.event  # → creates TOPIC
//
//# payment-delivery-service
//stream:
//  bindings:
//    orderEvents-in-0:
//      destination: order.event  # → reads from TOPIC
//      group: payment-delivery-service  # → consumer group



//### Kafka Internal
//```
//Topic: order.event
//Partition 0: [msg1, msg2, msg3, msg4]
//        ↑
//OFFSET (tracks position)
//payment-delivery-service
//currently at offset 4
//        ```

//
//
//RabbitMQ:
//message → queue → consumed → DELETED
//like WhatsApp message (gone after read)
//
//Kafka:
//message → topic → consumed → STAYS
//like Email (stays in inbox after read)












