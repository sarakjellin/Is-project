package se.lu.ics.models;

import java.time.LocalDate;

public class AppModel {
    private FleetManagement fleetManagement;

    public AppModel() {
        this.fleetManagement = new FleetManagement();
        createExampleData();
    }

    public FleetManagement getFleetManagement() {
        return this.fleetManagement;
    }

    private void createExampleData() {
        // Vehicle Types
        VehicleType van = new VehicleType("Van", "Small delivery vehicle", 1500);
        VehicleType truck = new VehicleType("Truck", "Heavy transport vehicle", 12000);
        VehicleType pickup = new VehicleType("Pickup", "Light transport vehicle", 1000);
        fleetManagement.addVehicleType(van);
        fleetManagement.addVehicleType(truck);
        fleetManagement.addVehicleType(pickup);

        // Vehicles
        Vehicle v1 = new Vehicle("ABC123", "Volkswagen", "Transporter", van);
        Vehicle v2 = new Vehicle("DEF456", "Scania", "R450", truck);
        Vehicle v3 = new Vehicle("GHI789", "Mercedes-Benz", "Sprinter", van);
        Vehicle v4 = new Vehicle("JKL012", "Volvo", "FH16", truck);
        v1.setCurrentMileage(25000);
        v2.setCurrentMileage(48000);
        v3.setCurrentMileage(15000);
        v4.setCurrentMileage(32000);
        v1.setStatus(VehicleStatus.AVAILABLE);
        v2.setStatus(VehicleStatus.IN_USE);
        v3.setStatus(VehicleStatus.UNDER_MAINTENANCE);
        v4.setStatus(VehicleStatus.AVAILABLE);
        fleetManagement.addVehicle(v1);
        fleetManagement.addVehicle(v2);
        fleetManagement.addVehicle(v3);
        fleetManagement.addVehicle(v4);

        // Workshops
        Workshop w1 = new Workshop("Lund Auto Service", "Example Street 10", "046-000001");
        Workshop w2 = new Workshop("Malmo Truck Service", "Example Street 20", "040-000002");
        Workshop w3 = new Workshop("VikingExpress Workshop", "Example Street 30", "046-000003");
        fleetManagement.addWorkshop(w1);
        fleetManagement.addWorkshop(w2);
        fleetManagement.addWorkshop(w3);

        // Service Records
        fleetManagement.registerServiceRecord(v1, w1, LocalDate.of(2026, 9, 10), "Oil change", 1500, 20000);
        fleetManagement.registerServiceRecord(v1, w1, LocalDate.of(2026, 11, 12), "Brake repair", 3500, 24000);
        fleetManagement.registerServiceRecord(v2, w2, LocalDate.of(2026, 10, 5), "Engine inspection", 4500, 45000);
        fleetManagement.registerServiceRecord(v3, w1, LocalDate.of(2026, 11, 20), "Tire replacement", 2500, 15000);
    }
}


