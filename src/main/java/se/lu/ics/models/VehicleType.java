package se.lu.ics.models;

import java.util.HashMap;

public class VehicleType {
    private String name;
    private String description;
    private double maxLoad;
    private HashMap<String, Vehicle> vehicles;

    public VehicleType(String name, String description, double maxLoad){
        this.name = name;
        this.description = description;
        if(maxLoad > 0){
            this.maxLoad = maxLoad;
        }
        this.vehicles = new HashMap<String, Vehicle>();
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public double getMaxLoad() {
        return maxLoad;
    }

    public HashMap<String, Vehicle> getVehicles() {
        return vehicles;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setMaxLoad(double maxLoad) {
        if(maxLoad > 0){
            this.maxLoad = maxLoad;
        }
    }

    public void addVehicle(Vehicle newVehicle){
        vehicles.put(newVehicle.getRegistrationNumber(), newVehicle);
    }

    public void removeVehicle(Vehicle vehicle) {
        vehicles.remove(vehicle.getRegistrationNumber());
    }

    public int getTotalVehicles() {
        return vehicles.size();
    }

    public int getAvailableVehiclesCount() {
        int count = 0;
        for (Vehicle v : vehicles.values()) {
            if (v.getStatus() == VehicleStatus.AVAILABLE) {
                count++;
            }
        }
        return count;
    }

    @Override
    public String toString() {
        return name;
    }

    
}

