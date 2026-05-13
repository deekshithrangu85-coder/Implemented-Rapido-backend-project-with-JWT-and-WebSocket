package com.rapido.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DriverLocationEvent {

    private Long rideId;

    private Long driverId;

    private Double latitude;

    private Double longitude;

    private LocalDateTime timestamp;
}