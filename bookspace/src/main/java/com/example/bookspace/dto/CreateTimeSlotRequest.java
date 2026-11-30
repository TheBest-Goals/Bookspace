package com.example.bookspace.dto;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;

import java.time.Instant;

public record CreateTimeSlotRequest (
        @NotNull(message = "set the time slot")
        @Future(message = "slot must start in the future")
        Instant startTime,

        @NotNull(message = "set the time for the end")
        @Future(message = "Slot should end in the future")
        Instant endTime
){
}
