package com.example.bookspace.entity;


import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "rooms")
@Getter //
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Room {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) //генерирует  база данных BIGSERIAL in pgadmin
    @EqualsAndHashCode.Include // Lombok защита от подгрузки
    private Long id;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Enumerated(EnumType.STRING) //сохраняет в колонку строку ("PS5")
    @Column(nullable = false)
    private EquipmentType equipment;

    @Column(nullable = false)
    private Integer capacity;

    @Column(name = "hourly_rate", nullable = false, precision = 10, scale = 2)
    // precision - for BigDecimal sets max quantity numbers
    // scale - the price limit is up to two cents
    private BigDecimal hourlyRate;

    @CreationTimestamp // auto sets the current time
    @Column(name = "created_at", nullable = false, updatable = false)
    //updatable - исключает колонку из любых SQL-запросов UPDATE\
    // nullable - NOT NULL in sql
    private LocalDateTime createdAt;
}
