package com.rapido.controller;

import com.rapido.dto.DriverLocationEvent;
import com.rapido.dto.RideStatusEvent;
import com.rapido.service.TrackingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/driver")
public class TrackingController {

    @Autowired
    private TrackingService trackingService;

    // Live Driver Location API
    @PostMapping("/location/live")
    public ResponseEntity<?> updateLiveLocation(
            @RequestBody DriverLocationEvent event) {

        trackingService.processLocation(event);

        return ResponseEntity.ok(
                "Location Updated Successfully"
        );
    }

    // Ride Status Update API
    @PostMapping("/ride/status")
    public ResponseEntity<?> updateRideStatus(
            @RequestBody RideStatusEvent event) {

        trackingService.sendRideStatus(event);

        return ResponseEntity.ok(
                "Ride Status Updated Successfully"
        );
    }
}