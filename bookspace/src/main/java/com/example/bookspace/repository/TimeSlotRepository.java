package com.example.bookspace.repository;

import com.example.bookspace.entity.TimeSlot;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.Instant;
import java.util.List;

public interface TimeSlotRepository extends JpaRepository<TimeSlot, Long> {

    List<TimeSlot> findAllByRoomIdAndStartTimeBetweenOrderByStartTimeAsc(
            Long roomId,
            Instant startOfDay,
            Instant endOfDay
    );
}