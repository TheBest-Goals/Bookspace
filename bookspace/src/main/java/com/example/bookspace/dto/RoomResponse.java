package com.example.bookspace.dto;

import com.example.bookspace.entity.EquipmentType;
import com.example.bookspace.entity.Room;

import java.math.BigDecimal;

public record RoomResponse(
        Long id,
        String name,
        String description,
        Integer capacity,
        EquipmentType equipment,
        BigDecimal hourlyRate
) {
    public static RoomResponse from(Room room) {
        return new RoomResponse(
                room.getId(),
                room.getName(),
                room.getDescription(),
                room.getCapacity(),
                room.getEquipment(),
                room.getHourlyRate()
        );
    }
}