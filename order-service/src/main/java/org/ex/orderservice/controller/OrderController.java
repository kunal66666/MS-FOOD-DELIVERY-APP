package org.ex.orderservice.controller;


import org.ex.orderservice.dto.OrderCreateRequestDto;
import org.ex.orderservice.entity.Order;
import org.ex.orderservice.service.OrderService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/v1/orders")
public class OrderController {



    private OrderService orderService;


    public  OrderController(OrderService orderService) {
        this.orderService = orderService;
    }
    @PostMapping
    public ResponseEntity<Order> createOrder(

            @RequestBody OrderCreateRequestDto orderCreateRequestDto

    ) {

      Order order=  orderService.createOrder(orderCreateRequestDto);

      return new  ResponseEntity<>(order, HttpStatus.CREATED);

    }

}




