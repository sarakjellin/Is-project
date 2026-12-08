package se.lu.ics.models;
import java.util.HashMap;

public class FleetManagement {
    private HashMap<String, Vehicle> vehicles;
    private HashMap<String, Workshop> workshops;
    private HashMap<String, VehicleType> vehicleTypes;

    public FleetManagement() {
        this.vehicles = new HashMap<String, Vehicle>();
        this.workshops = new HashMap<String, Workshop>();
        this.vehicleTypes = new HashMap<String, VehicleType>();
    }

    public HashMap<String, Vehicle> getVehicles() {
        return this.vehicles;
    }

    public void addVehicle(Vehicle vehicle) {
        if (vehicle != null && 
            vehicle.getRegistrationNumber() != null && 
            !this.vehicles.containsKey(vehicle.getRegistrationNumber()) &&
            this.vehicleTypes.containsKey(vehicle.getVehicleType().getName())){
                this.vehicles.put(vehicle.getRegistrationNumber(), vehicle);
                this.vehicleTypes.get(vehicle.getVehicleType().getName()).addVehicle(vehicle);
        }
    }

    public Vehicle findVehicle(String registrationNumber) {
        if (registrationNumber == null) {
            return null;
        }
        return this.vehicles.get(registrationNumber);
    }

    public void removeVehicle(String registrationNumber) {
        Vehicle vehicle = this.findVehicle(registrationNumber);
        if (vehicle != null && vehicle.getServiceHistory().isEmpty()) {
            this.vehicles.remove(registrationNumber);
        }
    }

    public void addWorkshop(Workshop workshop) {
        if (workshop != null && workshop.getName() != null) {
            this.workshops.put(workshop.getName(), workshop);
        }
    }

    public Workshop findWorkshop(String name) {
        if (name == null) {
            return null;
        }
        return this.workshops.get(name);
    }

    public void removeWorkshop(String name) {
        Workshop workshop = this.findWorkshop(name);
        if (workshop != null && workshop.getServiceRecords().isEmpty()) {
            this.workshops.remove(name);
        }
    }

    public HashMap<String, Workshop> getWorkshops() {
        return this.workshops;
    }

    public void addVehicleType(VehicleType vehicleType) {
        if (vehicleType != null && vehicleType.getName() != null) {
            this.vehicleTypes.put(vehicleType.getName(), vehicleType);
        }
    }

    public VehicleType findVehicleType(String name) {
        if (name == null) {
            return null;
        }

        return this.vehicleTypes.get(name);
    }

    public void removeVehicleType(String name) {
        VehicleType vehicleType = this.findVehicleType(name);
        if (vehicleType != null && vehicleType.getVehicles().isEmpty()) {
            this.vehicleTypes.remove(name);
        }
    }

    public HashMap<String, VehicleType> getVehicleTypes() {
        return this.vehicleTypes;
    }

}




