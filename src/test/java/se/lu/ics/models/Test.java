package se.lu.ics.models;
import java.time.LocalDate;


public class Test {

    public static void main(String[] args) {

        System.out.println("\n===== TEST R3 =====");

FleetManagement fleetR3 = new FleetManagement();

// Skapa objekt
VehicleType typeR3 = new VehicleType(
        "Van", "Delivery van", 1000
);

Vehicle vehicleR3 = new Vehicle(
        "XYZ789", "Volvo", "V60", typeR3
);

Workshop workshopR3 = new Workshop(
        "Test Workshop", "Test Address", "123456"
);

// Lägg till objekten i FleetManagement
fleetR3.addVehicleType(typeR3);
fleetR3.addVehicle(vehicleR3);
fleetR3.addWorkshop(workshopR3);

// Koppla fordonet till fordonstypen
typeR3.addVehicle(vehicleR3);

// Skapa ett serviceprotokoll
ServiceRecord recordR3 = new ServiceRecord(
        vehicleR3,
        workshopR3,
        LocalDate.now(),
        "Oil change",
        500,
        100
);

// Koppla serviceprotokollet till fordonet och verkstaden
vehicleR3.getServiceHistory().add(recordR3);
workshopR3.addServiceRecord(recordR3);


// TEST 1: Fordonstyp med kopplat fordon
fleetR3.removeVehicleType("Van");

if (fleetR3.findVehicleType("Van") != null) {
    System.out.println("R3 PASS: Vehicle type with assigned vehicle cannot be deleted");
} else {
    System.out.println("R3 FAIL");
}


// TEST 2: Fordon med servicehistorik
fleetR3.removeVehicle("XYZ789");

if (fleetR3.findVehicle("XYZ789") != null) {
    System.out.println("R3 PASS: Vehicle with service history cannot be deleted");
} else {
    System.out.println("R3 FAIL");
}


// TEST 3: Verkstad med serviceprotokoll
fleetR3.removeWorkshop("Test Workshop");

if (fleetR3.findWorkshop("Test Workshop") != null) {
    System.out.println("R3 PASS: Workshop with service records cannot be deleted");
} else {
    System.out.println("R3 FAIL");
}


    }}


