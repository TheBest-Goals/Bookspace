package com.example.bookspace.repository;

import com.example.bookspace.entity.EquipmentType;
import com.example.bookspace.entity.Room;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RoomRepository extends JpaRepository<Room, Long> {

    List<Room> findAllByOrderByIdAsc();

    List<Room> findAllByEquipmentOrderByIdAsc(EquipmentType equipment);

    List<Room> findAllByCapacityGreaterThanEqualOrderByIdAsc(Integer minCapacity);

    List<Room> findAllByEquipmentAndCapacityGreaterThanEqualOrderByIdAsc(
            EquipmentType equipment,
            Integer minCapacity
    );
}