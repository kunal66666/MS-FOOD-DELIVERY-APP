package org.example.com_sub_foodie_restaurent.entitites;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "restaurent")
@Data
public class Restaurent {

    @Id
    private String id;

    private String name;

    private String address;

    private String phone;

    @ElementCollection
    private List<String> pictures = new ArrayList<>();

    private boolean open = false;

    private LocalTime openTime;

    private LocalTime closeTime;

    @Lob
    private String aboutRestaurent;
}
