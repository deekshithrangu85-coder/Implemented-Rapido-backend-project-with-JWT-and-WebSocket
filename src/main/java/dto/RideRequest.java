package com.rapido.dto;

public class RideRequest {

    private String pickupLocation;

    private String dropLocation;

    private String riderName;

    public RideRequest() {
    }

    public String getPickupLocation() {
        return pickupLocation;
    }

    public void setPickupLocation(
            String pickupLocation) {
        this.pickupLocation = pickupLocation;
    }

    public String getDropLocation() {
        return dropLocation;
    }

    public void setDropLocation(
            String dropLocation) {
        this.dropLocation = dropLocation;
    }

    public String getRiderName() {
        return riderName;
    }

    public void setRiderName(
            String riderName) {
        this.riderName = riderName;
    }
}