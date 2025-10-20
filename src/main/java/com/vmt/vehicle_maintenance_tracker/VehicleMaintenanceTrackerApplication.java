package com.vmt.vehicle_maintenance_tracker;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration;

@SpringBootApplication(exclude = {SecurityAutoConfiguration.class})
public class VehicleMaintenanceTrackerApplication {
    public static void main(String[] args) {
        SpringApplication.run(VehicleMaintenanceTrackerApplication.class, args);
    }
}
