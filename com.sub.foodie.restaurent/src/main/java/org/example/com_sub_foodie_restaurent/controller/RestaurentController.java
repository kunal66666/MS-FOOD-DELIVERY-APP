package org.example.com_sub_foodie_restaurent.controller;

import lombok.RequiredArgsConstructor;
import org.example.com_sub_foodie_restaurent.dto.RestaurentDto;
import org.example.com_sub_foodie_restaurent.service.RestaurentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/restaurants/")
@RequiredArgsConstructor
public class RestaurentController {

    private final RestaurentService service;

    @PostMapping
    public ResponseEntity<RestaurentDto> create(@RequestBody RestaurentDto dto) {
        return new ResponseEntity<>(service.save(dto), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<RestaurentDto> update(
            @PathVariable String id,
            @RequestBody RestaurentDto dto) {
        return ResponseEntity.ok(service.update(id, dto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<RestaurentDto> getById(@PathVariable String id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @GetMapping("/search")
    public ResponseEntity<List<RestaurentDto>> findByName(@RequestParam String name) {
        return ResponseEntity.ok(service.findByName(name));
    }

    @GetMapping
    public ResponseEntity<List<RestaurentDto>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        service.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
