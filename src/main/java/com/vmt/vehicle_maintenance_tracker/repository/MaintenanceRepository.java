package com.vmt.vehicle_maintenance_tracker.repository;



import com.vmt.vehicle_maintenance_tracker.model.MaintenanceRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface MaintenanceRepository extends JpaRepository<MaintenanceRecord, Long> {
    List<MaintenanceRecord> findByVehicleId(Long vehicleId);
}
