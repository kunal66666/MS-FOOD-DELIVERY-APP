package org.example.com_sub_foodie_food.repo;

import org.example.com_sub_foodie_food.entitites.FoodItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FoodItemRepo extends JpaRepository<FoodItem,String> {
}
