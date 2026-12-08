package se.lu.ics.models;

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

    public void addServiceRecord(ServiceRecord newServiceRecord){
        serviceHistory.add(newServiceRecord);
    }

    public void setStatus(VehicleStatus status){
        this.status = status;
    }

    public void addMileage(double addMilage){
        if(addMilage >= 0){
            currentMileage += addMilage;
        }
    }
}

