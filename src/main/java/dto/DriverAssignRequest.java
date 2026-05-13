package com.rapido.dto;

public class DriverAssignRequest {

    private Long rideId;

    private String driverName;

    public DriverAssignRequest() {
    }

    public Long getRideId() {
        return rideId;
    }

    public void setRideId(Long rideId) {
        this.rideId = rideId;
    }

    public String getDriverName() {
        return driverName;
    }

    public void setDriverName(
            String driverName) {
        this.driverName = driverName;
    }
}