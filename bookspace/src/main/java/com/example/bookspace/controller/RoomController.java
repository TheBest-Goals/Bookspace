package com.example.bookspace.controller;

import com.example.bookspace.dto.CreateRoomRequest;
import com.example.bookspace.dto.CreateTimeSlotRequest;
import com.example.bookspace.dto.RoomResponse;
import com.example.bookspace.dto.TimeSlotResponse;
import com.example.bookspace.entity.EquipmentType;
import com.example.bookspace.service.RoomService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/rooms")
@RequiredArgsConstructor
public class RoomController {

    private final RoomService roomService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public RoomResponse createRoom(@Valid @RequestBody CreateRoomRequest request) {
        return roomService.createRoom(request);
    }

    @GetMapping
    public List<RoomResponse> getRooms(
            @RequestParam(required = false) EquipmentType equipment,
            @RequestParam(required = false) Integer minCapacity
    ) {
        return roomService.getRooms(equipment, minCapacity);
    }

    @PostMapping("/{roomId}/slots")
    @ResponseStatus(HttpStatus.CREATED)
    public TimeSlotResponse createSlot(
            @PathVariable Long roomId,
            @Valid @RequestBody CreateTimeSlotRequest request
    ) {
        return roomService.createSlot(roomId, request);
    }

    @GetMapping("/{roomId}/slots")
    public List<TimeSlotResponse> getRoomSlots(
            @PathVariable Long roomId,
            @RequestParam LocalDate date
    ) {
        return roomService.getRoomSlotsByDate(roomId, date);
    }
}