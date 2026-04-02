package org.example.com_sub_foodie_food.service;

import org.example.com_sub_foodie_food.dto.FoodItemDto;

import java.util.List;

public interface FoodItemService {
    FoodItemDto createFoodItem(FoodItemDto dto);
    List<FoodItemDto> getAllFoodItems();
    FoodItemDto getFoodItemById(String id);
    FoodItemDto updateFoodItem(String id, FoodItemDto dto);
    void deleteFoodItem(String id);
}
