package com.example.bookspace.service;

import com.example.bookspace.dto.CreateRoomRequest;
import com.example.bookspace.dto.CreateTimeSlotRequest;
import com.example.bookspace.dto.RoomResponse;
import com.example.bookspace.dto.TimeSlotResponse;
import com.example.bookspace.entity.EquipmentType;
import com.example.bookspace.entity.Room;
import com.example.bookspace.entity.TimeSlot;
import com.example.bookspace.exception.BadRequestException;
import com.example.bookspace.exception.ResourceNotFoundException;
import com.example.bookspace.repository.RoomRepository;
import com.example.bookspace.repository.TimeSlotRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class RoomService {

    private final RoomRepository roomRepository;
    private final TimeSlotRepository timeSlotRepository;

    @Transactional
    public RoomResponse createRoom(CreateRoomRequest request) {
        Room room = Room.builder()
                .name(request.name())
                .description(request.description())
                .capacity(request.capacity())
                .equipment(request.equipment())
                .hourlyRate(request.hourlyRate())
                .build();

        Room savedRoom = roomRepository.save(room);
        return RoomResponse.from(savedRoom);
    }

    public List<RoomResponse> getRooms(EquipmentType equipment, Integer minCapacity) {
        List<Room> rooms;
        if (equipment != null && minCapacity != null) {
            rooms = roomRepository.findAllByEquipmentAndCapacityGreaterThanEqualOrderByIdAsc(equipment, minCapacity);
        } else if (equipment != null) {
            rooms = roomRepository.findAllByEquipmentOrderByIdAsc(equipment);
        } else if (minCapacity != null) {
            rooms = roomRepository.findAllByCapacityGreaterThanEqualOrderByIdAsc(minCapacity);
        } else {
            rooms = roomRepository.findAllByOrderByIdAsc();
        }

        return rooms.stream()
                .map(RoomResponse::from)
                .toList();
    }

    @Transactional
    public TimeSlotResponse createSlot(Long roomId, CreateTimeSlotRequest request) {
        if (!request.endTime().isAfter(request.startTime())) {
            throw new BadRequestException("Время окончания слота должно быть позже времени начала");
        }

        Room room = roomRepository.findById(roomId)
                .orElseThrow(() -> new ResourceNotFoundException("Комната с id=" + roomId + " не найдена"));

        TimeSlot slot = TimeSlot.builder()
                .room(room)
                .startTime(request.startTime())
                .endTime(request.endTime())
                .build();

        TimeSlot savedSlot = timeSlotRepository.save(slot);
        return TimeSlotResponse.from(savedSlot);
    }

    public List<TimeSlotResponse> getRoomSlotsByDate(Long roomId, LocalDate date) {
        if (!roomRepository.existsById(roomId)) {
            throw new ResourceNotFoundException("Комната с id=" + roomId + " не найдена");
        }

        Instant startOfDay = date.atStartOfDay(ZoneOffset.UTC).toInstant();
        Instant endOfDay = date.plusDays(1).atStartOfDay(ZoneOffset.UTC).toInstant();

        return timeSlotRepository
                .findAllByRoomIdAndStartTimeBetweenOrderByStartTimeAsc(roomId, startOfDay, endOfDay)
                .stream()
                .map(TimeSlotResponse::from)
                .toList();
    }
}