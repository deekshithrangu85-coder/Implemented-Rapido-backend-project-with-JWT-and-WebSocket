package com.rapido.repository;

import com.rapido.entity.Ride;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RideRepository
        extends JpaRepository<Ride, Long> {
}