package com.rapido.controller;

import com.rapido.dto.DriverAssignRequest;
import com.rapido.dto.FareRequest;
import com.rapido.dto.RideRequest;
import com.rapido.dto.RideStatusRequest;
import com.rapido.entity.Ride;
import com.rapido.repository.RideRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/ride")
public class RideController {

    @Autowired
    private RideRepository rideRepository;

    // BOOK RIDE API
    @PostMapping("/book")
    public ResponseEntity<?> bookRide(
            @RequestBody RideRequest request) {

        Ride ride = new Ride();

        ride.setPickupLocation(
                request.getPickupLocation()
        );

        ride.setDropLocation(
                request.getDropLocation()
        );

        ride.setRiderName(
                request.getRiderName()
        );

        ride.setStatus("BOOKED");

        rideRepository.save(
                ride
        );

        return ResponseEntity.ok(
                "Ride Booked Successfully"
        );
    }

    // UPDATE RIDE STATUS API
    @PostMapping("/update-status")
    public ResponseEntity<?> updateRideStatus(
            @RequestBody RideStatusRequest request) {

        Ride ride =
                rideRepository.findById(
                        request.getRideId()
                ).orElse(null);

        if (ride == null) {

            return ResponseEntity
                    .badRequest()
                    .body("Ride Not Found");
        }

        ride.setStatus(
                request.getStatus()
        );

        rideRepository.save(
                ride
        );

        return ResponseEntity.ok(
                "Ride Status Updated"
        );
    }

    // RIDE HISTORY API
    @GetMapping("/history")
    public ResponseEntity<?> getRideHistory() {

        List<Ride> rides =
                rideRepository.findAll();

        return ResponseEntity.ok(
                rides
        );
    }

    // CANCEL RIDE API
    @PostMapping("/cancel/{rideId}")
    public ResponseEntity<?> cancelRide(
            @PathVariable Long rideId) {

        Ride ride =
                rideRepository.findById(
                        rideId
                ).orElse(null);

        if (ride == null) {

            return ResponseEntity
                    .badRequest()
                    .body("Ride Not Found");
        }

        ride.setStatus("CANCELLED");

        rideRepository.save(
                ride
        );

        return ResponseEntity.ok(
                "Ride Cancelled Successfully"
        );
    }

    // FARE CALCULATION API
    @PostMapping("/calculate-fare")
    public ResponseEntity<?> calculateFare(
            @RequestBody FareRequest request) {

        double baseFare = 50;

        double pricePerKm = 12;

        double totalFare =
                baseFare +
                        (request.getDistance()
                                * pricePerKm);

        return ResponseEntity.ok(
                "Estimated Fare : ₹"
                        + totalFare
        );
    }

    // DRIVER ASSIGNMENT API
    @PostMapping("/assign-driver")
    public ResponseEntity<?> assignDriver(
            @RequestBody DriverAssignRequest request) {

        Ride ride =
                rideRepository.findById(
                        request.getRideId()
                ).orElse(null);

        // Ride Not Found
        if (ride == null) {

            return ResponseEntity
                    .badRequest()
                    .body("Ride Not Found");
        }

        // Assign Driver
        ride.setDriverName(
                request.getDriverName()
        );

        // Update Status
        ride.setStatus("DRIVER_ASSIGNED");

        // Save Ride
        rideRepository.save(
                ride
        );

        return ResponseEntity.ok(
                "Driver Assigned Successfully"
        );
    }
}