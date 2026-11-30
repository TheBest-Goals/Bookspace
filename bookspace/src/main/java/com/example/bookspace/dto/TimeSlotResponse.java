package com.example.bookspace.dto;

import com.example.bookspace.entity.SlotStatus;
import com.example.bookspace.entity.TimeSlot;

import java.time.Instant;

public record TimeSlotResponse(
        Long id,
        Long roomId,
        Instant startTime,
        Instant endTime,
        SlotStatus status
) {
    public static TimeSlotResponse from(TimeSlot slot) {
        return new TimeSlotResponse(
                slot.getId(),
                slot.getRoom().getId(),
                slot.getStartTime(),
                slot.getEndTime(),
                slot.getStatus()
        );
    }
}