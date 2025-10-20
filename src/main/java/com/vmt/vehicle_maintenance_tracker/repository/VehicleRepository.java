package com.vmt.vehicle_maintenance_tracker.repository;


import com.vmt.vehicle_maintenance_tracker.model.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VehicleRepository extends JpaRepository<Vehicle, Long> { }
