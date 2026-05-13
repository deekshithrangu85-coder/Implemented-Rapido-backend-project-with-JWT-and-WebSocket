package com.rapido.service;

import com.rapido.dto.DriverLocationEvent;
import com.rapido.dto.RideStatusEvent;

public interface TrackingService {

    void processLocation(
            DriverLocationEvent event
    );

    void sendRideStatus(
            RideStatusEvent event
    );
}