package se.lu.ics.models;
import java.time.LocalDate;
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
        if (vehicle != null && vehicle.getRegistrationNumber() != null
                && vehicle.getVehicleType() != null
                && !vehicles.containsKey(vehicle.getRegistrationNumber())
                && vehicleTypes.get(vehicle.getVehicleType().getName()) == vehicle.getVehicleType()) {
            vehicles.put(vehicle.getRegistrationNumber(), vehicle);
            vehicle.getVehicleType().addVehicle(vehicle);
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
            vehicle.getVehicleType().removeVehicle(vehicle);
            vehicles.remove(registrationNumber);
        }
    }

    public void changeVehicleType(Vehicle vehicle, VehicleType newType) {
        if (vehicle != null && newType != null && vehicle.getVehicleType() != newType
                && vehicleTypes.get(newType.getName()) == newType) {
            vehicle.getVehicleType().removeVehicle(vehicle);
            vehicle.setVehicleType(newType);
            newType.addVehicle(vehicle);
        }
    }

    public void addWorkshop(Workshop workshop) {
        if (workshop != null && workshop.getName() != null && !workshops.containsKey(workshop.getName())) {
            workshops.put(workshop.getName(), workshop);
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
        if (vehicleType != null && vehicleType.getName() != null && !vehicleTypes.containsKey(vehicleType.getName())) {
            vehicleTypes.put(vehicleType.getName(), vehicleType);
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

        public ServiceRecord registerServiceRecord(Vehicle vehicle, Workshop workshop, LocalDate date, String workPerformed, double cost, double mileageAtService) {
        if (vehicle == null || workshop == null || date == null || workPerformed == null
                || !Double.isFinite(cost) || !Double.isFinite(mileageAtService)
                || cost < 0 || mileageAtService < 0) {
            return null;
        }
        if (vehicles.get(vehicle.getRegistrationNumber()) != vehicle || workshops.get(workshop.getName()) != workshop) {
            return null;
        }
        ServiceRecord record = new ServiceRecord(vehicle, workshop, date, workPerformed, cost, mileageAtService);
        vehicle.addServiceRecord(record);
        workshop.addServiceRecord(record);
        if (mileageAtService > vehicle.getCurrentMileage()) {
            vehicle.setCurrentMileage(mileageAtService);
        }
        return record;
    }

    public void removeServiceRecord(ServiceRecord record) {
        if (record == null) return;
        if (record.getVehicle() != null) {
            record.getVehicle().removeServiceRecord(record);
        }
        if (record.getWorkshop() != null) {
            record.getWorkshop().removeServiceRecord(record);
        }
    }

    public void changeServiceWorkshop(ServiceRecord record, Workshop newWorkshop) {
        if (record != null && newWorkshop != null
                && record.getWorkshop() != newWorkshop) {

            record.getWorkshop().removeServiceRecord(record);
            record.setWorkshop(newWorkshop);
            newWorkshop.addServiceRecord(record);
        }
    }

    public void changeServiceVehicle(ServiceRecord record, Vehicle newVehicle) {
        if (record != null && newVehicle != null
                && record.getVehicle() != newVehicle) {

            record.getVehicle().removeServiceRecord(record);
            record.setVehicle(newVehicle);
            newVehicle.addServiceRecord(record);
        }
    }

}




