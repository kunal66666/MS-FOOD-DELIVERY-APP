package org.example.com_sub_foodie_food.service.external;

import org.example.com_sub_foodie_food.dto.RestaurentDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

//@FeignClient(name="restaurent-service",url="http://localhost:9093")
@FeignClient(name="restaurent-service")
public interface RestaurentService {

    //get restaurent witrh given id:


    @GetMapping("/api/restaurants/{id}")
    RestaurentDto  getById(@PathVariable("id") String restaurentId);


    //fiegn cloient is declerate but blocking like  rest template

}
