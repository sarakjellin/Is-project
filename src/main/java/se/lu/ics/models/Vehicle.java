package se.lu.ics.models;

import java.time.LocalDate;
import java.util.ArrayList;

public class Vehicle {
    private String registrationNumber;
    private String manufacturer;
    private String model;
    private double currentMileage;
    private VehicleStatus status;
    private VehicleType vehicleType;
    private ArrayList<ServiceRecord> serviceHistory;

    public Vehicle(String registrationNumber, String manufacturer, String model, VehicleType vehicleType){
        this.registrationNumber = registrationNumber;
        this.manufacturer = manufacturer;
        this.model = model;
        this.currentMileage = 0.0;
        this.status = VehicleStatus.AVAILABLE;
        this.vehicleType = vehicleType; 
        this.serviceHistory = new ArrayList<ServiceRecord>();
    }

    public String getRegistrationNumber() {
        return registrationNumber;
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public String getModel() {
        return model;
    }

    public double getCurrentMileage() {
        return currentMileage;
    }

    public VehicleStatus getStatus() {
        return status;
    }

    public VehicleType getVehicleType() {
        return vehicleType;
    }

    public ArrayList<ServiceRecord> getServiceHistory() {
        return serviceHistory;
    }
    

    public void setManufacturer(String manufacturer) {
        this.manufacturer = manufacturer;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public void setVehicleType(VehicleType vehicleType) {
        this.vehicleType = vehicleType;
    }

    public void setStatus(VehicleStatus status){
        this.status = status;
    }

    public void setCurrentMileage(double newCurrentMilage){
        if(newCurrentMilage >= 0 && newCurrentMilage >= currentMileage){
            currentMileage = newCurrentMilage;
        }
    }

    public void addServiceRecord(ServiceRecord newServiceRecord){
        serviceHistory.add(newServiceRecord);
    }

    public void removeServiceRecord(ServiceRecord record){
        serviceHistory.remove(record);
    }

    public double getTotalServiceCost() {
        double total = 0;
        for (ServiceRecord sr : serviceHistory) {
            total += sr.getCost();
        }
        return total;
    }

    public LocalDate getLatestServiceDate() {
        LocalDate latest = null;
        for (ServiceRecord sr : serviceHistory) {
            if (latest == null || sr.getServiceDate().isAfter(latest)) {
                latest = sr.getServiceDate();
            }
        }
        return latest;
    }

    @Override
    public String toString() {
        return registrationNumber;
    }

}

