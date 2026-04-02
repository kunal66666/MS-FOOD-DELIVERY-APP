package org.example.com_sub_foodie_food.service;

import org.example.com_sub_foodie_food.dto.FoodCategoryDto;
import java.util.List;

public interface FoodCategoryService {
    FoodCategoryDto createCategory(FoodCategoryDto dto);
    List<FoodCategoryDto> getAllCategories();
    FoodCategoryDto getCategoryById(String id);
    FoodCategoryDto updateCategory(String id, FoodCategoryDto dto);
    void deleteCategory(String id);
}
