package org.example.com_sub_foodie_food.controller;

import lombok.RequiredArgsConstructor;
import org.example.com_sub_foodie_food.dto.FoodItemDto;
import org.example.com_sub_foodie_food.service.FoodItemService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/items")
@RequiredArgsConstructor
public class FoodItemController {

    private final FoodItemService itemService;

    @PostMapping
    public ResponseEntity<FoodItemDto> create(@RequestBody FoodItemDto dto) {
        return ResponseEntity.ok(itemService.createFoodItem(dto));
    }

    @GetMapping
    public ResponseEntity<List<FoodItemDto>> getAll() {
        return ResponseEntity.ok(itemService.getAllFoodItems());
    }

    @GetMapping("/{id}")
    public ResponseEntity<FoodItemDto> getById(@PathVariable String id) {
        return ResponseEntity.ok(itemService.getFoodItemById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<FoodItemDto> update(@PathVariable String id, @RequestBody FoodItemDto dto) {
        return ResponseEntity.ok(itemService.updateFoodItem(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        itemService.deleteFoodItem(id);
        return ResponseEntity.noContent().build();
    }
}
