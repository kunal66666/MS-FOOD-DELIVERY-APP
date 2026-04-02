package org.example.com_sub_foodie_restaurent.repository;

import org.example.com_sub_foodie_restaurent.entitites.Restaurent;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RestaurentRepository extends JpaRepository<Restaurent, String> {

    List<Restaurent> findByName(String name);

    // Recommended:
    // List<Restaurent> findByNameContainingIgnoreCase(String name);
}
