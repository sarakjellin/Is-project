package se.lu.ics.models;

public class AppModel {

    private FleetManagement fleetManagement;

    public AppModel() {
        this.fleetManagement = new FleetManagement();
    }

    public FleetManagement getFleetManagement() {
        return this.fleetManagement;
    }
}


