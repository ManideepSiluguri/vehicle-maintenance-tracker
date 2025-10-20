package com.vmt.vehicle_maintenance_tracker.service;

import com.vmt.vehicle_maintenance_tracker.model.MaintenanceRecord;
import com.vmt.vehicle_maintenance_tracker.repository.MaintenanceRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class MaintenanceService {

    private final MaintenanceRepository maintenanceRepository;

    public MaintenanceService(MaintenanceRepository maintenanceRepository) {
        this.maintenanceRepository = maintenanceRepository;
    }

    public List<MaintenanceRecord> getMaintenanceByVehicle(Long vehicleId) {
        return maintenanceRepository.findByVehicleId(vehicleId);
    }

    public MaintenanceRecord addMaintenance(MaintenanceRecord record) {
        return maintenanceRepository.save(record);
    }
}
