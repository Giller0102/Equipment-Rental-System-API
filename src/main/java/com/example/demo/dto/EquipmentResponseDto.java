package com.example.demo.dto;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class EquipmentResponseDto {
    private Long id;
    private String name;
    private String category;
    private BigDecimal pricePerDay;
    private boolean isAvailable;
    private String description;

    public EquipmentResponseDto(Long id, String name, String category,
                                BigDecimal pricePerDay, boolean isAvailable, String description) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.pricePerDay = pricePerDay;
        this.isAvailable = isAvailable;
        this.description = description;
    }
}