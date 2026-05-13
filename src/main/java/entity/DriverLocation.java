package com.rapido.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Data
@Table(name = "driver_location")
public class DriverLocation {

    @Id
    @GeneratedValue(strategy =
            GenerationType.IDENTITY)
    private Long id;

    private Long rideId;

    private Long driverId;

    private Double latitude;

    private Double longitude;

    private LocalDateTime timestamp;
}