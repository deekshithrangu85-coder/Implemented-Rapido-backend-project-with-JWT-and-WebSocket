package com.rapido.repository;

import com.rapido.entity.DriverLocation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DriverLocationRepository
        extends JpaRepository<
        DriverLocation,
        Long> {
}