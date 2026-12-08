package se.lu.ics.models;
import java.time.LocalDate;

public class ServiceRecord {
    private Vehicle vehicle;
    private Workshop workshop;
    private LocalDate serviceDate;
    private String workPerformed;
    private double cost;
    private double mileageAtService;
    
    public ServiceRecord(Vehicle vehicle, Workshop workshop, LocalDate serviceDate, String workPerformed, double cost, double mileageAtService) {
        this.vehicle = vehicle;
        this.workshop = workshop;
        this.serviceDate = serviceDate;
        this.workPerformed = workPerformed;
        if (cost >= 0){
            this.cost = cost;
        }
        if (mileageAtService >= 0){
            this.mileageAtService = mileageAtService;
        }
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public Workshop getWorkshop() {
        return workshop;
    }

    public LocalDate getServiceDate() {
        return serviceDate;
    }

    public String getWorkPerformed() {
        return workPerformed;
    }

    public double getCost() {
        return cost;
    }

    public double getMileageAtService() {
        return mileageAtService;
    }

    public void setVehicle(Vehicle vehicle) {
        this.vehicle = vehicle;
    }

    public void setWorkshop(Workshop workshop) {
        this.workshop = workshop;
    }

    public void setServiceDate(LocalDate serviceDate) {
        this.serviceDate = serviceDate;
    }

    public void setWorkPerformed(String workPerformed) {
        this.workPerformed = workPerformed;
    }

    public void setCost(double cost) {
        if (cost >= 0){
            this.cost = cost;
        }
    }

    public void setMileageAtService(double mileageAtService) {
        if (mileageAtService >= 0){
            this.mileageAtService = mileageAtService;
        }
    }

    public void addWorkPerformed(String work) {
        this.workPerformed += "\n" + work;
    }
    
    
}

