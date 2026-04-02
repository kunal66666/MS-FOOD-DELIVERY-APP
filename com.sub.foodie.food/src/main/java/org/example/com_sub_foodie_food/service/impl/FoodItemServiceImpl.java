package org.example.com_sub_foodie_food.service.impl;

import lombok.RequiredArgsConstructor;
import org.example.com_sub_foodie_food.dto.FoodCategoryDto;
import org.example.com_sub_foodie_food.dto.FoodItemDto;
import org.example.com_sub_foodie_food.dto.RestaurentDto;
import org.example.com_sub_foodie_food.entitites.FoodCategory;
import org.example.com_sub_foodie_food.entitites.FoodItem;
import org.example.com_sub_foodie_food.repo.FoodCategoryRepo;
import org.example.com_sub_foodie_food.repo.FoodItemRepo;
import org.example.com_sub_foodie_food.service.FoodItemService;
import org.example.com_sub_foodie_food.service.external.RestaurentService;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class FoodItemServiceImpl implements FoodItemService {

    private final FoodItemRepo itemRepo;
    private final FoodCategoryRepo categoryRepo;
    private final RestTemplate restTemplate;
    private final RestaurentService restaurentService;

    private final WebClient.Builder webClientBuilder;
//    private final WebClient webClient;
    // Mapper: DTO -> Entity
    private FoodItem mapToEntity(FoodItemDto dto) {
        FoodItem item = new FoodItem();
        item.setId(UUID.randomUUID().toString()); // generate unique ID
        item.setTitle(dto.getTitle());
        item.setDescription(dto.getDescription());
        item.setQuantity(dto.getQuantity());
        item.setOutofStock(dto.isOutofStock());
        item.setFoodType(dto.getFoodType());
        item.setRestaurantId(dto.getRestaurantId());

        // Set category using only the ID provided
        FoodCategory category = categoryRepo.findById(dto.getFoodCategoryId())
                .orElseThrow(() -> new RuntimeException("Category not found"));
        item.setFoodCategory(category);

        return item;
    }

    // Mapper: Entity -> DTO
    private FoodItemDto mapToDto(FoodItem item) {
        FoodItemDto dto = new FoodItemDto();
        dto.setId(item.getId());
        dto.setTitle(item.getTitle());
        dto.setDescription(item.getDescription());
        dto.setQuantity(item.getQuantity());
        dto.setOutofStock(item.isOutofStock());
        dto.setFoodType(item.getFoodType());
        dto.setRestaurantId(item.getRestaurantId());
        dto.setFoodCategoryId(item.getFoodCategory().getId());

        // Include category info in DTO for response
        FoodCategoryDto categoryDto = new FoodCategoryDto();
        categoryDto.setId(item.getFoodCategory().getId());
        categoryDto.setName(item.getFoodCategory().getName());
        categoryDto.setDescription(item.getFoodCategory().getDescription());
        dto.setFoodcategory(categoryDto);

        return dto;
    }

    @Override
    public FoodItemDto createFoodItem(FoodItemDto dto) {
        FoodItem item = mapToEntity(dto);
        item = itemRepo.save(item);
        return mapToDto(item);
    }

    @Override
    public List<FoodItemDto> getAllFoodItems() {
        return itemRepo.findAll()
                .stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    @Override
    public FoodItemDto getFoodItemById(String id) {
        FoodItem item = itemRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Item not found"));

        //call krnge restyanrt service to get restaunrt data

        //rest serbice in url

//        String restServiceUrl = "http://localhost:9093/api/restaurants/" + item.getRestaurantId();
//
//        //calling another wsrtrvice using rest temple
//        RestaurentDto restaurentDto=restTemplate.getForObject(restServiceUrl,RestaurentDto.class);
//

        //CLALING REST SERVUCE TI GET RES BY ID using fiegn clint
        RestaurentDto restaurentDto= restaurentService.getById(item.getRestaurantId());




        //use web client to call

//        RestaurentDto restaurentDto= webClient.get()
//                .uri("/api/restaurants/{id}",item.getRestaurantId())
//                .retrieve()
//                .bodyToMono(RestaurentDto.class)
//                .block();

//        RestaurentDto restaurentDto =webClientBuilder.build()
//                .get()
//                .uri("http://restaurent-service/api/restaurants/{id}", item.getRestaurantId())
//                .retrieve()
//                .bodyToMono(RestaurentDto.class)
//                .block();


        FoodItemDto  foodItemDto=mapToDto(item);
        foodItemDto.setRestaurent(restaurentDto);
        return foodItemDto;


    }

    @Override
    public FoodItemDto updateFoodItem(String id, FoodItemDto dto) {
        FoodItem item = itemRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Item not found"));

        item.setTitle(dto.getTitle());
        item.setDescription(dto.getDescription());
        item.setQuantity(dto.getQuantity());
        item.setOutofStock(dto.isOutofStock());
        item.setFoodType(dto.getFoodType());
        item.setRestaurantId(dto.getRestaurantId());

        // Update category if changed
        FoodCategory category = categoryRepo.findById(dto.getFoodCategoryId())
                .orElseThrow(() -> new RuntimeException("Category not found"));
        item.setFoodCategory(category);

        item = itemRepo.save(item);
        return mapToDto(item);
    }

    @Override
    public void deleteFoodItem(String id) {
        itemRepo.deleteById(id);
    }
}
