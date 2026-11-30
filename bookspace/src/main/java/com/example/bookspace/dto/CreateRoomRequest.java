package com.example.bookspace.dto;

import com.example.bookspace.entity.EquipmentType;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record CreateRoomRequest(
        @NotBlank(message = "Name rooms cannot be null")
        @Size (max = 100, message = "Name should be to 100 symbol")
        String name,

        String description,

        @NotNull(message ="укажите вместимость")
        @Min(value = 1, message = "вместимость должна быть не мееньше чем 1 человек")
        Integer capacity,

        @NotNull(message = "ype оборудования")
        EquipmentType equipment,

        @NotNull(message = "stavka")
        @DecimalMin(value = "0.01", message = "stavka should be higher than 0")
        BigDecimal hourlyRate
){

}
