package com.rapido.tracker;

import com.rapido.dto.DriverLocationEvent;
import com.rapido.service.TrackingService;
import com.rapido.util.EtaCalculator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class DriverSimulationTracker {

    @Autowired
    private TrackingService trackingService;

    private double latitude = 17.3850;

    private double longitude = 78.4867;

    @Scheduled(fixedRate = 5000)
    public void simulateDriverMovement() {

        // Simulate driver movement
        latitude += 0.001;

        longitude += 0.001;

        DriverLocationEvent event =
                new DriverLocationEvent();

        event.setRideId(101L);

        event.setDriverId(5L);

        event.setLatitude(latitude);

        event.setLongitude(longitude);

        event.setTimestamp(
                LocalDateTime.now()
        );

        // Broadcast live location
        trackingService.processLocation(
                event
        );

        // Distance in KM
        double distance = 10.0;

        // Calculate ETA
        double eta =
                EtaCalculator.calculateETA(
                        distance
                );

        System.out.println(
                "ETA : " + eta + " hours"
        );

        System.out.println(
                "Simulated Driver Location : "
                        + event
        );
    }
}