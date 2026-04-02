package org.example.com_sub_foodie_food.service.impl;

import lombok.RequiredArgsConstructor;
import org.example.com_sub_foodie_food.dto.FoodCategoryDto;
import org.example.com_sub_foodie_food.entitites.FoodCategory;
import org.example.com_sub_foodie_food.repo.FoodCategoryRepo;
import org.example.com_sub_foodie_food.service.FoodCategoryService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class FoodCategoryServiceImpl implements FoodCategoryService {

    private final FoodCategoryRepo categoryRepo;

    // Mapper: DTO -> Entity
    private FoodCategory mapToEntity(FoodCategoryDto dto) {
        FoodCategory category = new FoodCategory();
        category.setId(UUID.randomUUID().toString()); // generate unique ID
        category.setName(dto.getName());
        category.setDescription(dto.getDescription());
        return category;
    }

    // Mapper: Entity -> DTO
    private FoodCategoryDto mapToDto(FoodCategory category) {
        FoodCategoryDto dto = new FoodCategoryDto();
        dto.setId(category.getId());
        dto.setName(category.getName());
        dto.setDescription(category.getDescription());
        return dto;
    }

    @Override
    public FoodCategoryDto createCategory(FoodCategoryDto dto) {
        FoodCategory category = mapToEntity(dto);
        category = categoryRepo.save(category);
        return mapToDto(category);
    }

    @Override
    public List<FoodCategoryDto> getAllCategories() {
        return categoryRepo.findAll()
                .stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    @Override
    public FoodCategoryDto getCategoryById(String id) {
        FoodCategory category = categoryRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Category not found"));
        return mapToDto(category);
    }

    @Override
    public FoodCategoryDto updateCategory(String id, FoodCategoryDto dto) {
        FoodCategory category = categoryRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Category not found"));
        category.setName(dto.getName());
        category.setDescription(dto.getDescription());
        category = categoryRepo.save(category);
        return mapToDto(category);
    }

    @Override
    public void deleteCategory(String id) {
        categoryRepo.deleteById(id);
    }
}
