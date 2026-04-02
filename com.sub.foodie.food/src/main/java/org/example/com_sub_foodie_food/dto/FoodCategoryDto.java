package org.example.com_sub_foodie_food.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class FoodCategoryDto {
    private String id;
    private String name;
    private String description;
    private List<FoodItemDto> foodItems; // optional: include items if needed
}
