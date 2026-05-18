package com.example.demo.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.Data;
import java.math.BigDecimal;

@Data
public class EquipmentCreateRequestDto {

    @NotBlank(message = "Название не может быть пустым")
    private String name;

    @NotBlank(message = "Категория обязательна")
    private String category;

    @Positive(message = "Цена должна быть положительной")
    private BigDecimal pricePerDay;

    private String description;
}