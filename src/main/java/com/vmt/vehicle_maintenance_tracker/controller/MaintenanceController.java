package com.vmt.vehicle_maintenance_tracker.controller;

import com.vmt.vehicle_maintenance_tracker.model.MaintenanceRecord;
import com.vmt.vehicle_maintenance_tracker.service.MaintenanceService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/maintenance")
@CrossOrigin(origins = "http://localhost:3000")
public class MaintenanceController {

    private final MaintenanceService maintenanceService;

    public MaintenanceController(MaintenanceService maintenanceService) {
        this.maintenanceService = maintenanceService;
    }

    @GetMapping("/{vehicleId}")
    public List<MaintenanceRecord> getMaintenanceByVehicle(@PathVariable Long vehicleId) {
        return maintenanceService.getMaintenanceByVehicle(vehicleId);
    }

    @PostMapping
    public MaintenanceRecord addMaintenance(@RequestBody MaintenanceRecord record) {
        return maintenanceService.addMaintenance(record);
    }
}
