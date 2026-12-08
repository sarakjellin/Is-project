package se.lu.ics.models;

import java.util.ArrayList;

public class Workshop {
    private String name;
    private String address;
    private String phoneNumber;
    private ArrayList<ServiceRecord> serviceRecords;

    public Workshop(String name, String address, String phoneNumber){
        this.name = name;
        this.address = address;
        this.phoneNumber = phoneNumber;
        this.serviceRecords = new ArrayList<ServiceRecord>();
    }

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public ArrayList<ServiceRecord> getServiceRecords() {
        return serviceRecords;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public void addServiceRecord(ServiceRecord newServiceRecord){
        serviceRecords.add(newServiceRecord);
    }
    
}
