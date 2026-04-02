package org.example.com_sub_foodie_restaurent.dto;

import lombok.Data;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

@Data
public class RestaurentDto {

    private String id;

    private String name;

    private String address;

    private String phone;

    private List<String> pictures = new ArrayList<>();

    private boolean open = false;

    private LocalTime openTime;

    private LocalTime closeTime;

    private String aboutRestaurent;
}
