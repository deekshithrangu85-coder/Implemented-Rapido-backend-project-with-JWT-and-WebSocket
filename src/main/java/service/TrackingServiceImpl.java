package com.rapido.service;

import com.rapido.dto.DriverLocationEvent;
import com.rapido.dto.RideStatusEvent;
import com.rapido.entity.DriverLocation;
import com.rapido.repository.DriverLocationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

@Service
public class TrackingServiceImpl
        implements TrackingService {

    @Autowired
    private SimpMessagingTemplate messagingTemplate;

    @Autowired
    private DriverLocationRepository
            driverLocationRepository;

    @Override
    public void processLocation(
            DriverLocationEvent event) {

        // Save Driver Location to Database
        DriverLocation location =
                new DriverLocation();

        location.setRideId(
                event.getRideId()
        );

        location.setDriverId(
                event.getDriverId()
        );

        location.setLatitude(
                event.getLatitude()
        );

        location.setLongitude(
                event.getLongitude()
        );

        location.setTimestamp(
                event.getTimestamp()
        );

        driverLocationRepository.save(
                location
        );

        // Broadcast Live Location
        messagingTemplate.convertAndSend(
                "/topic/ride/" +
                        event.getRideId(),
                event
        );

        System.out.println(
                "Location Broadcasted : "
                        + event
        );
    }

    @Override
    public void sendRideStatus(
            RideStatusEvent event) {

        messagingTemplate.convertAndSend(
                "/topic/ride-status/" +
                        event.getRideId(),
                event
        );

        System.out.println(
                "Ride Status Broadcasted : "
                        + event
        );
    }
}