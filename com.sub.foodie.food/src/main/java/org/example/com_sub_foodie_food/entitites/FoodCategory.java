package org.example.com_sub_foodie_food.entitites;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name="food_service_category")
@Getter
@Setter
public class FoodCategory {

    @Id
    private String id;
    private String name;
    private String description;
//
//    n JPA/Hibernate, relationships can be bidirectional or unidirectional. Here
//    , FoodCategory → FoodItem is bidirectional, because each category
//    knows its items, and each item knows its category.
//
//            mappedBy = "foodCategory" in FoodCategory’s @OneToMany tells Hibernate:
//
//            "Hey, I don’t own this relationship in the database." +
//            " The FoodItem entity owns it, specifically the field" +
//            " foodCategory in FoodItem."
//

    @OneToMany(mappedBy = "foodCategory",cascade = CascadeType.ALL,orphanRemoval = true)
    private List<FoodItem> foodItems=new ArrayList<>();
}
