module assignment.fleetmanagement {
    exports se.lu.ics;
    opens se.lu.ics.controllers to javafx.fxml;
    opens se.lu.ics.models to javafx.base;

    requires javafx.fxml;
    requires javafx.controls;
    requires transitive javafx.graphics;
}