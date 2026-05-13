package com.rapido.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "rides")
public class Ride {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String pickupLocation;

    private String dropLocation;

    private String riderName;

    private String driverName;

    private String status;

    public Ride() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public String getDriverName() {
        return driverName;
    }

    public void setDriverName(
            String driverName) {
        this.driverName = driverName;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(
            String status) {
        this.status = status;
    }
}