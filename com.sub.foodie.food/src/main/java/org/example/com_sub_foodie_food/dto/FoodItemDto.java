package org.example.com_sub_foodie_food.dto;

import lombok.Getter;
import lombok.Setter;
import org.example.com_sub_foodie_food.entitites.FoodType;

@Getter
@Setter
public class FoodItemDto {
    private String id;
    private String title;
    private String description;
    private int quantity;
    private boolean outofStock;
    private FoodType foodType;

    // For request: client only needs to provide this
    private String foodCategoryId;

    // For response: populated when returning data
    private FoodCategoryDto foodcategory;

    private String restaurantId;


    private RestaurentDto restaurent;
}
