package org.example.com_sub_foodie_restaurent.service;

import org.example.com_sub_foodie_restaurent.dto.RestaurentDto;

import java.util.List;

public interface RestaurentService {

    RestaurentDto save(RestaurentDto dto);

    RestaurentDto update(String id, RestaurentDto dto);

    RestaurentDto getById(String id);

    List<RestaurentDto> findByName(String name);

    List<RestaurentDto> getAll();

    void deleteById(String id);
}
