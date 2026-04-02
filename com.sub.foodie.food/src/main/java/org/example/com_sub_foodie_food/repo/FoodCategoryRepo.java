package org.example.com_sub_foodie_food.repo;

import org.example.com_sub_foodie_food.entitites.FoodCategory;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FoodCategoryRepo extends JpaRepository<FoodCategory,String> {
}
