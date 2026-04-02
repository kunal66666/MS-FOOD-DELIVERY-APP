package org.example.com_sub_foodie_restaurent.service.impl;

import lombok.RequiredArgsConstructor;
import org.example.com_sub_foodie_restaurent.dto.RestaurentDto;
import org.example.com_sub_foodie_restaurent.entitites.Restaurent;
import org.example.com_sub_foodie_restaurent.repository.RestaurentRepository;
import org.example.com_sub_foodie_restaurent.service.RestaurentService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class RestaurentServiceImpl implements RestaurentService {

    private final RestaurentRepository repository;

    @Override
    public RestaurentDto save(RestaurentDto dto) {
        Restaurent entity = toEntity(dto);
        entity.setId(UUID.randomUUID().toString());
        return toDto(repository.save(entity));
    }

    @Override
    public RestaurentDto update(String id, RestaurentDto dto) {
        Restaurent entity = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Restaurant not found"));

        entity.setName(dto.getName());
        entity.setAddress(dto.getAddress());
        entity.setPhone(dto.getPhone());
        entity.setPictures(dto.getPictures());
        entity.setOpen(dto.isOpen());
        entity.setOpenTime(dto.getOpenTime());
        entity.setCloseTime(dto.getCloseTime());
        entity.setAboutRestaurent(dto.getAboutRestaurent());

        return toDto(repository.save(entity));
    }

    @Override
    public RestaurentDto getById(String id) {
        return repository.findById(id)
                .map(this::toDto)
                .orElseThrow(() -> new RuntimeException("Restaurant not found"));
    }

    @Override
    public List<RestaurentDto> findByName(String name) {
        return repository.findByName(name)
                .stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<RestaurentDto> getAll() {
        return repository.findAll()
                .stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public void deleteById(String id) {
        repository.deleteById(id);
    }

    /* ===== MAPPERS ===== */

    private Restaurent toEntity(RestaurentDto dto) {
        Restaurent r = new Restaurent();
        r.setId(dto.getId());
        r.setName(dto.getName());
        r.setAddress(dto.getAddress());
        r.setPhone(dto.getPhone());
        r.setPictures(dto.getPictures());
        r.setOpen(dto.isOpen());
        r.setOpenTime(dto.getOpenTime());
        r.setCloseTime(dto.getCloseTime());
        r.setAboutRestaurent(dto.getAboutRestaurent());
        return r;
    }

    private RestaurentDto toDto(Restaurent r) {
        RestaurentDto dto = new RestaurentDto();
        dto.setId(r.getId());
        dto.setName(r.getName());
        dto.setAddress(r.getAddress());
        dto.setPhone(r.getPhone());
        dto.setPictures(r.getPictures());
        dto.setOpen(r.isOpen());
        dto.setOpenTime(r.getOpenTime());
        dto.setCloseTime(r.getCloseTime());
        dto.setAboutRestaurent(r.getAboutRestaurent());
        return dto;
    }
}
