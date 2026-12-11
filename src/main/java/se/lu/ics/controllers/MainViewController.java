package se.lu.ics.controllers;

import javafx.scene.control.*;
import se.lu.ics.models.*;
import javafx.fxml.FXML;
import javafx.event.ActionEvent;
import java.time.LocalDate;
import javafx.scene.control.cell.PropertyValueFactory;

public class MainViewController {
    private AppModel appModel;
    private AppController appController;

    // ==================== VEHICLES ====================

    // Input fields

    @FXML
    private TextField txtVehicleRegNo;

    @FXML
    private TextField txtVehicleManufacturer;

    @FXML
    private TextField txtVehicleModel;

    @FXML
    private TextField txtVehicleMileage;

    @FXML
    private ComboBox<VehicleStatus> cmbVehicleStatus;

    @FXML
    private ComboBox<VehicleType> cmbVehicleType;

    // Vehicle table

    @FXML
    private TableView<Vehicle> tblVehicles;

    @FXML
    private TableColumn<Vehicle, String> colVehicleRegNo;

    @FXML
    private TableColumn<Vehicle, String> colVehicleManufacturer;

    @FXML
    private TableColumn<Vehicle, String> colVehicleModel;

    @FXML
    private TableColumn<Vehicle, Number> colVehicleMileage;

    @FXML
    private TableColumn<Vehicle, VehicleStatus> colVehicleStatus;

    @FXML
    private TableColumn<Vehicle, VehicleType> colVehicleType;

    // Service history input fields

    @FXML
    private DatePicker dpVehicleServiceDate;

    @FXML
    private ComboBox<Workshop> cmbVehicleServiceWorkshop;

    @FXML
    private TextField txtVehicleServiceWork;

    @FXML
    private TextField txtVehicleServiceCost;

    @FXML
    private TextField txtVehicleServiceMileage;

    // Service history table

    @FXML
    private TableView<ServiceRecord> tblVehicleServices;

    @FXML
    private TableColumn<ServiceRecord, LocalDate> colVehServDate;

    @FXML
    private TableColumn<ServiceRecord, Workshop> colVehServWorkshop;

    @FXML
    private TableColumn<ServiceRecord, String> colVehServWork;

    @FXML
    private TableColumn<ServiceRecord, Number> colVehServCost;

    @FXML
    private TableColumn<ServiceRecord, Number> colVehServMileage;

    // Labels

    @FXML
    private Label lblVehicleServiceHeading;

    @FXML
    private Label lblVehicleTotalCost;

    @FXML
    private Label lblVehicleLatestService;

    @FXML
    private Label lblVehicleStatusMsg;

    // ==================== VEHICLE TYPES ====================

    // Input fields

    @FXML
    private TextField txtTypeName;

    @FXML
    private TextField txtTypeDescription;

    @FXML
    private TextField txtTypeMaxLoad;

    // Vehicle type table

    @FXML
    private TableView<VehicleType> tblVehicleTypes;

    @FXML
    private TableColumn<VehicleType, String> colTypeName;

    @FXML
    private TableColumn<VehicleType, String> colTypeDescription;

    @FXML
    private TableColumn<VehicleType, Number> colTypeMaxLoad;

    @FXML
    private TableColumn<VehicleType, Number> colTypeTotalVehicles;

    @FXML
    private TableColumn<VehicleType, Number> colTypeAvailableVehicles;

    // Vehicles of selected type table

    @FXML
    private TableView<Vehicle> tblVehiclesOfType;

    @FXML
    private TableColumn<Vehicle, String> colTypeVehRegNo;

    @FXML
    private TableColumn<Vehicle, String> colTypeVehManufacturer;

    @FXML
    private TableColumn<Vehicle, String> colTypeVehModel;

    @FXML
    private TableColumn<Vehicle, Number> colTypeVehMileage;

    @FXML
    private TableColumn<Vehicle, VehicleStatus> colTypeVehStatus;

    // Labels

    @FXML
    private Label lblTypeVehiclesHeading;

    @FXML
    private Label lblTypeStatusMsg;

    // ==================== WORKSHOPS ====================

    // Input fields

    @FXML
    private TextField txtWorkshopName;

    @FXML
    private TextField txtWorkshopAddress;

    @FXML
    private TextField txtWorkshopPhone;

    // Workshop table

    @FXML
    private TableView<Workshop> tblWorkshops;

    @FXML
    private TableColumn<Workshop, String> colWorkshopName;

    @FXML
    private TableColumn<Workshop, String> colWorkshopAddress;

    @FXML
    private TableColumn<Workshop, String> colWorkshopPhone;

    @FXML
    private TableColumn<Workshop, Number> colWorkshopRecordsCount;

    @FXML
    private TableColumn<Workshop, Number> colWorkshopTotalExpenditure;

    // Service record input fields

    @FXML
    private DatePicker dpWorkshopServiceDate;

    @FXML
    private ComboBox<Vehicle> cmbWorkshopServiceVehicle;

    @FXML
    private TextField txtWorkshopServiceWork;

    @FXML
    private TextField txtWorkshopServiceCost;

    @FXML
    private TextField txtWorkshopServiceMileage;

    // Service records table

    @FXML
    private TableView<ServiceRecord> tblWorkshopServices;

    @FXML
    private TableColumn<ServiceRecord, LocalDate> colWorkServDate;

    @FXML
    private TableColumn<ServiceRecord, Vehicle> colWorkServVehicle;

    @FXML
    private TableColumn<ServiceRecord, String> colWorkServWork;

    @FXML
    private TableColumn<ServiceRecord, Number> colWorkServCost;

    @FXML
    private TableColumn<ServiceRecord, Number> colWorkServMileage;

    // Labels

    @FXML
    private Label lblWorkshopServiceHeading;

    @FXML
    private Label lblWorkshopStatusMsg;

        // ==================== METHODS ====================

    public void setAppModel(AppModel appModel) {
        this.appModel = appModel;
        refreshAllData();
    }

    public void setAppController(AppController appController) {
        this.appController = appController;
    }

    @FXML
    public void initialize() {

        setupTableColumns();

        cmbVehicleStatus.getItems().addAll(
            VehicleStatus.values()
        );
    }

    private void setupTableColumns() {
        // Vehicles
        colVehicleRegNo.setCellValueFactory(
            new PropertyValueFactory<>("registrationNumber"));
        colVehicleManufacturer.setCellValueFactory(
            new PropertyValueFactory<>("manufacturer"));
        colVehicleModel.setCellValueFactory(
            new PropertyValueFactory<>("model"));
        colVehicleMileage.setCellValueFactory(
            new PropertyValueFactory<>("currentMileage"));
        colVehicleStatus.setCellValueFactory(
            new PropertyValueFactory<>("status"));
        colVehicleType.setCellValueFactory(
            new PropertyValueFactory<>("vehicleType"));
        // Vehicle service history
        colVehServDate.setCellValueFactory(
            new PropertyValueFactory<>("serviceDate"));
        colVehServWorkshop.setCellValueFactory(
            new PropertyValueFactory<>("workshop"));
        colVehServWork.setCellValueFactory(
            new PropertyValueFactory<>("workPerformed"));
        colVehServCost.setCellValueFactory(
            new PropertyValueFactory<>("cost"));
        colVehServMileage.setCellValueFactory(
            new PropertyValueFactory<>("mileageAtService"));
        // Vehicle types
        colTypeName.setCellValueFactory(
            new PropertyValueFactory<>("name"));
        colTypeDescription.setCellValueFactory(
            new PropertyValueFactory<>("description"));
        colTypeMaxLoad.setCellValueFactory(
            new PropertyValueFactory<>("maxLoad"));
        colTypeTotalVehicles.setCellValueFactory(
            new PropertyValueFactory<>("totalVehicles"));
        colTypeAvailableVehicles.setCellValueFactory(
            new PropertyValueFactory<>("availableVehiclesCount"));
        // Vehicles of selected type
        colTypeVehRegNo.setCellValueFactory(
            new PropertyValueFactory<>("registrationNumber"));
        colTypeVehManufacturer.setCellValueFactory(
            new PropertyValueFactory<>("manufacturer"));
        colTypeVehModel.setCellValueFactory(
            new PropertyValueFactory<>("model"));
        colTypeVehMileage.setCellValueFactory(
            new PropertyValueFactory<>("currentMileage"));
        colTypeVehStatus.setCellValueFactory(
            new PropertyValueFactory<>("status"));
        // Workshops
        colWorkshopName.setCellValueFactory(
            new PropertyValueFactory<>("name"));
        colWorkshopAddress.setCellValueFactory(
            new PropertyValueFactory<>("address"));
        colWorkshopPhone.setCellValueFactory(
            new PropertyValueFactory<>("phoneNumber"));
        colWorkshopRecordsCount.setCellValueFactory(
            new PropertyValueFactory<>("serviceRecordsCount"));
        colWorkshopTotalExpenditure.setCellValueFactory(
            new PropertyValueFactory<>("totalExpenditure"));
        // Workshop service records
        colWorkServDate.setCellValueFactory(
            new PropertyValueFactory<>("serviceDate"));
        colWorkServVehicle.setCellValueFactory(
            new PropertyValueFactory<>("vehicle"));
        colWorkServWork.setCellValueFactory(
            new PropertyValueFactory<>("workPerformed"));
        colWorkServCost.setCellValueFactory(
            new PropertyValueFactory<>("cost"));
        colWorkServMileage.setCellValueFactory(
            new PropertyValueFactory<>("mileageAtService"));
    }

    @FXML
    public void lookupVehicle() {
        String regNo = txtVehicleRegNo.getText().trim().toUpperCase();
        Vehicle vehicle = appModel.getFleetManagement().findVehicle(regNo);
        if (vehicle != null) {
            tblVehicles.getSelectionModel().select(vehicle);
            showVehicle(vehicle);
        } else {
            tblVehicles.getSelectionModel().clearSelection();
            clearVehicleDetails();
            updateVehicleView(null);
        }
    }

    @FXML
    public void lookupVehicleType() {
        String name = txtTypeName.getText().trim();
        VehicleType type = appModel.getFleetManagement().findVehicleType(name);
        if (type != null) {
            tblVehicleTypes.getSelectionModel().select(type);
            showVehicleType(type);
        } else {
            tblVehicleTypes.getSelectionModel().clearSelection();
            clearVehicleTypeDetails();
            updateVehicleTypeView(null);
        }

    }

    @FXML
    public void lookupWorkshop() {
        String name = txtWorkshopName.getText().trim();
        Workshop workshop = appModel.getFleetManagement().findWorkshop(name);
        if (workshop != null) {
            tblWorkshops.getSelectionModel().select(workshop);
            showWorkshop(workshop);
        } else {
            tblWorkshops.getSelectionModel().clearSelection();
            clearWorkshopDetails();
            updateWorkshopView(null);
        }
    }

    @FXML
    public void handleSelectVehicle() {
        Vehicle vehicle = tblVehicles.getSelectionModel().getSelectedItem();
        if (vehicle != null) {
            showVehicle(vehicle);
        }
    }

    @FXML
    public void handleSelectVehicleType() {
        VehicleType type = tblVehicleTypes.getSelectionModel().getSelectedItem();
        if (type != null) {
            showVehicleType(type);
        }
    }

    @FXML
    public void handleSelectWorkshop() {
        Workshop workshop = tblWorkshops.getSelectionModel().getSelectedItem();
        if (workshop != null) {
            showWorkshop(workshop);
        }
    }

    @FXML
    public void handleSelectVehicleService() {
        ServiceRecord record = tblVehicleServices.getSelectionModel().getSelectedItem();
        if (record != null) {
            showVehicleService(record);
        }
    }

    @FXML
    public void handleSelectWorkshopService() {
        ServiceRecord record = tblWorkshopServices.getSelectionModel().getSelectedItem();
        if (record != null) {
            showWorkshopService(record);
        }
    }
            
    private void refreshAllData() {
        FleetManagement fleet = appModel.getFleetManagement();
        Vehicle vehicle = tblVehicles.getSelectionModel().getSelectedItem();
        VehicleType type = tblVehicleTypes.getSelectionModel().getSelectedItem();
        Workshop workshop = tblWorkshops.getSelectionModel().getSelectedItem();
        tblVehicles.getItems().setAll(fleet.getVehicles().values());
        tblVehicleTypes.getItems().setAll(fleet.getVehicleTypes().values());
        tblWorkshops.getItems().setAll(fleet.getWorkshops().values());
        cmbVehicleType.getItems().setAll(fleet.getVehicleTypes().values());
        cmbVehicleServiceWorkshop.getItems().setAll(fleet.getWorkshops().values());
        cmbWorkshopServiceVehicle.getItems().setAll(fleet.getVehicles().values());
        if (vehicle != null && tblVehicles.getItems().contains(vehicle)) {
            tblVehicles.getSelectionModel().select(vehicle);
            showVehicle(vehicle);
        } else {
            tblVehicles.getSelectionModel().clearSelection();
            updateVehicleView(null);
        }
        if (type != null && tblVehicleTypes.getItems().contains(type)) {
            tblVehicleTypes.getSelectionModel().select(type);
            showVehicleType(type);
        } else {
            tblVehicleTypes.getSelectionModel().clearSelection();
            updateVehicleTypeView(null);
        }
        if (workshop != null && tblWorkshops.getItems().contains(workshop)) {
            tblWorkshops.getSelectionModel().select(workshop);
            showWorkshop(workshop);
        } else {
            tblWorkshops.getSelectionModel().clearSelection();
            updateWorkshopView(null);
        }
        tblVehicles.refresh();
        tblVehicleTypes.refresh();
        tblWorkshops.refresh();
    }

    private void showVehicle(Vehicle vehicle) {
        txtVehicleRegNo.setText(vehicle.getRegistrationNumber());
        txtVehicleManufacturer.setText(vehicle.getManufacturer());
        txtVehicleModel.setText(vehicle.getModel());
        txtVehicleMileage.setText(
        String.valueOf(vehicle.getCurrentMileage()));
        cmbVehicleStatus.setValue(vehicle.getStatus());
        cmbVehicleType.setValue(vehicle.getVehicleType());
        updateVehicleView(vehicle);
    }

    private void clearVehicleDetails() {
        txtVehicleManufacturer.clear();
        txtVehicleModel.clear();
        txtVehicleMileage.clear();
        cmbVehicleStatus.setValue(null);
        cmbVehicleType.setValue(null);
    }

    private void updateVehicleView(Vehicle vehicle) {
        clearVehicleServiceFields();
        if (vehicle != null) {
            tblVehicleServices.getItems().setAll(
                vehicle.getServiceHistory());
            lblVehicleServiceHeading.setText(
                "Service History - " + vehicle.getRegistrationNumber());
            lblVehicleTotalCost.setText(
                String.valueOf(vehicle.getTotalServiceCost()) + " SEK");
            if (vehicle.getLatestServiceDate() != null) {
                lblVehicleLatestService.setText(
                    vehicle.getLatestServiceDate().toString());
            } else {
                lblVehicleLatestService.setText("-");
            }
        } else {
            tblVehicleServices.getItems().clear();
            lblVehicleServiceHeading.setText("Service History");
            lblVehicleTotalCost.setText("-");
            lblVehicleLatestService.setText("-");
        }
        tblVehicleServices.refresh();
    }

    private void clearVehicleServiceFields() {
        tblVehicleServices.getSelectionModel().clearSelection();
        dpVehicleServiceDate.setValue(null);
        cmbVehicleServiceWorkshop.setValue(null);
        txtVehicleServiceWork.clear();
        txtVehicleServiceCost.clear();
        txtVehicleServiceMileage.clear();
    }

    @FXML
    public void handleDeleteVehicle(ActionEvent event) {
        Vehicle vehicle = tblVehicles.getSelectionModel().getSelectedItem();
        if (vehicle == null) {
            lblVehicleStatusMsg.setText("Select a vehicle.");
            return;
        }
        if (!vehicle.getServiceHistory().isEmpty()) {
            lblVehicleStatusMsg.setText(
                "Cannot delete vehicle with service records.");
            return;
        }
        appModel.getFleetManagement().removeVehicle(
        vehicle.getRegistrationNumber());
        handleNewVehicle(event);
        refreshAllData();
        lblVehicleStatusMsg.setText("Vehicle deleted.");
    }

    @FXML
    public void handleNewVehicle(ActionEvent event) {
        txtVehicleRegNo.clear();
        clearVehicleDetails();
        tblVehicles.getSelectionModel().clearSelection();
        updateVehicleView(null);
        lblVehicleStatusMsg.setText("Enter new vehicle details.");
        txtVehicleRegNo.requestFocus();
    }

        @FXML
        public void handleSaveVehicle(ActionEvent event) {
        try {
            String regNo = txtVehicleRegNo.getText().trim().toUpperCase();
            String manufacturer = txtVehicleManufacturer.getText().trim();
            String model = txtVehicleModel.getText().trim();
            VehicleType type = cmbVehicleType.getValue();
            VehicleStatus status = cmbVehicleStatus.getValue();
            if (regNo.isEmpty() || manufacturer.isEmpty() || model.isEmpty() || type == null || status == null) {
                lblVehicleStatusMsg.setText("Fill in all required fields.");
                return;
            }
            double mileage = Double.parseDouble(txtVehicleMileage.getText());
            if (!Double.isFinite(mileage) || mileage < 0) {
                lblVehicleStatusMsg.setText("Invalid mileage.");
                return;
            }
            FleetManagement fleet = appModel.getFleetManagement();
            Vehicle vehicle = fleet.findVehicle(regNo);
            if (vehicle == null) {
                vehicle = new Vehicle(regNo, manufacturer, model, type);
                vehicle.setCurrentMileage(mileage);
                vehicle.setStatus(status);
                fleet.addVehicle(vehicle);
                lblVehicleStatusMsg.setText("Vehicle added: " + regNo);
            } else {
                if (mileage < vehicle.getCurrentMileage()) {
                    lblVehicleStatusMsg.setText("Mileage cannot decrease.");
                    return;
                }
                vehicle.setManufacturer(manufacturer);
                vehicle.setModel(model);
                vehicle.setCurrentMileage(mileage);
                vehicle.setStatus(status);
                fleet.changeVehicleType(vehicle, type);
                lblVehicleStatusMsg.setText("Vehicle updated: " + regNo);
            }
            refreshAllData();
            tblVehicles.getSelectionModel().select(vehicle);
            showVehicle(vehicle);
        } catch (NumberFormatException e) {
            lblVehicleStatusMsg.setText("Enter a valid mileage.");
        }
    }

    private void showVehicleService(ServiceRecord record) {
        dpVehicleServiceDate.setValue(record.getServiceDate());
        cmbVehicleServiceWorkshop.setValue(record.getWorkshop());
        txtVehicleServiceWork.setText(record.getWorkPerformed());
        txtVehicleServiceCost.setText(String.valueOf(record.getCost()));
        txtVehicleServiceMileage.setText(String.valueOf(record.getMileageAtService()));
    }

    @FXML
    public void handleNewVehicleService(ActionEvent event) {
        clearVehicleServiceFields();
        lblVehicleStatusMsg.setText("Enter new service details.");
    }

    @FXML
    public void handleSaveVehicleService(ActionEvent event) {
        try {
            Vehicle vehicle = tblVehicles.getSelectionModel().getSelectedItem();
            Workshop workshop = cmbVehicleServiceWorkshop.getValue();
            LocalDate date = dpVehicleServiceDate.getValue();
            String work = txtVehicleServiceWork.getText().trim();
            // Check required fields
            if (vehicle == null || workshop == null || date == null || work.isEmpty()) {
                lblVehicleStatusMsg.setText("Fill in all required fields.");
                return;
            }
            double cost = Double.parseDouble(txtVehicleServiceCost.getText());
            double mileage = Double.parseDouble(txtVehicleServiceMileage.getText());
            // Validate numbers
            if (!Double.isFinite(cost) || !Double.isFinite(mileage) || cost < 0 || mileage < 0) {
                lblVehicleStatusMsg.setText("Invalid cost or mileage.");
                return;
            }
            FleetManagement fleet = appModel.getFleetManagement();
            ServiceRecord record = tblVehicleServices.getSelectionModel().getSelectedItem();
            if (record == null) {
                // Add new service record
                fleet.registerServiceRecord(vehicle, workshop, date, work, cost, mileage);
                lblVehicleStatusMsg.setText("Service record added.");
            } else {
                // Update existing service record
                record.setServiceDate(date);
                record.setWorkPerformed(work);
                record.setCost(cost);
                record.setMileageAtService(mileage);
                fleet.changeServiceWorkshop(record, workshop);
                if (mileage > vehicle.getCurrentMileage()) {
                    vehicle.setCurrentMileage(mileage);
                }
                lblVehicleStatusMsg.setText("Service record updated.");
            }
            refreshAllData();
            tblVehicles.getSelectionModel().select(vehicle);
            showVehicle(vehicle);
        } catch (NumberFormatException e) {
            lblVehicleStatusMsg.setText("Enter a valid cost and mileage.");
        }
    }

    @FXML
    public void handleDeleteVehicleService(ActionEvent event) {
        Vehicle vehicle = tblVehicles.getSelectionModel().getSelectedItem();
        ServiceRecord record = tblVehicleServices.getSelectionModel().getSelectedItem();
        if (vehicle == null || record == null) {
            lblVehicleStatusMsg.setText("Select a service record.");
            return;
        }
        appModel.getFleetManagement().removeServiceRecord(record);
        refreshAllData();
        tblVehicles.getSelectionModel().select(vehicle);
        showVehicle(vehicle);
        lblVehicleStatusMsg.setText("Service record deleted.");
    }

    private void showVehicleType(VehicleType type) {
        txtTypeName.setText(type.getName());
        txtTypeDescription.setText(type.getDescription());
        txtTypeMaxLoad.setText(String.valueOf(type.getMaxLoad()));
        updateVehicleTypeView(type);
    }

    private void clearVehicleTypeDetails() {
        txtTypeDescription.clear();
        txtTypeMaxLoad.clear();
    }

    private void updateVehicleTypeView(VehicleType type) {
        if (type != null) {
            tblVehiclesOfType.getItems().setAll(type.getVehicles().values());
            lblTypeVehiclesHeading.setText("Vehicles - " + type.getName());
        } else {
            tblVehiclesOfType.getItems().clear();
            lblTypeVehiclesHeading.setText("Vehicles");
        }
        tblVehiclesOfType.refresh();
    }

    @FXML
    public void handleNewVehicleType(ActionEvent event) {
        txtTypeName.clear();
        clearVehicleTypeDetails();
        tblVehicleTypes.getSelectionModel().clearSelection();
        updateVehicleTypeView(null);
        lblTypeStatusMsg.setText("Enter new vehicle type details.");
        txtTypeName.requestFocus();
    }

    @FXML
    public void handleSaveVehicleType(ActionEvent event) {
        try {
            String name = txtTypeName.getText().trim();
            String description = txtTypeDescription.getText().trim();
            if (name.isEmpty() || description.isEmpty()) {
                lblTypeStatusMsg.setText("Fill in all required fields.");
                return;
            }
            double maxLoad = Double.parseDouble(txtTypeMaxLoad.getText());
            if (!Double.isFinite(maxLoad) || maxLoad <= 0) {
                lblTypeStatusMsg.setText("Maximum load must be greater than zero.");
                return;
            }
            FleetManagement fleet = appModel.getFleetManagement();
            VehicleType type = fleet.findVehicleType(name);
            if (type == null) {
                type = new VehicleType(name, description, maxLoad);
                fleet.addVehicleType(type);
                lblTypeStatusMsg.setText("Vehicle type added: " + name);
            } else {
                type.setDescription(description);
                type.setMaxLoad(maxLoad);
                lblTypeStatusMsg.setText("Vehicle type updated: " + name);
            }
            refreshAllData();
            tblVehicleTypes.getSelectionModel().select(type);
            showVehicleType(type);
        } catch (NumberFormatException e) {
            lblTypeStatusMsg.setText("Enter a valid maximum load.");
        }
    }

    @FXML
    public void handleDeleteVehicleType(ActionEvent event) {
        VehicleType type = tblVehicleTypes.getSelectionModel().getSelectedItem();
        if (type == null) {
            lblTypeStatusMsg.setText("Select a vehicle type.");
            return;
        }
        if (!type.getVehicles().isEmpty()) {
            lblTypeStatusMsg.setText("Cannot delete a vehicle type with assigned vehicles.");
            return;
        }
        appModel.getFleetManagement().removeVehicleType(type.getName());
        handleNewVehicleType(event);
        refreshAllData();
        lblTypeStatusMsg.setText("Vehicle type deleted.");
    }

    private void showWorkshop(Workshop workshop) {
        txtWorkshopName.setText(workshop.getName());
        txtWorkshopAddress.setText(workshop.getAddress());
        txtWorkshopPhone.setText(workshop.getPhoneNumber());
        updateWorkshopView(workshop);
    }

    private void clearWorkshopDetails() {
        txtWorkshopAddress.clear();
        txtWorkshopPhone.clear();
    }

    private void updateWorkshopView(Workshop workshop) {
        clearWorkshopServiceFields();
        if (workshop != null) {
            tblWorkshopServices.getItems().setAll(workshop.getServiceRecords());
            lblWorkshopServiceHeading.setText("Service Records - " + workshop.getName());
        } else {
            tblWorkshopServices.getItems().clear();
            lblWorkshopServiceHeading.setText("Service Records");
        }
        tblWorkshopServices.refresh();
    }

    private void clearWorkshopServiceFields() {
        tblWorkshopServices.getSelectionModel().clearSelection();
        dpWorkshopServiceDate.setValue(null);
        cmbWorkshopServiceVehicle.setValue(null);
        txtWorkshopServiceWork.clear();
        txtWorkshopServiceCost.clear();
        txtWorkshopServiceMileage.clear();
    }

    @FXML
    public void handleNewWorkshop(ActionEvent event) {
        txtWorkshopName.clear();
        clearWorkshopDetails();
        tblWorkshops.getSelectionModel().clearSelection();
        updateWorkshopView(null);
        lblWorkshopStatusMsg.setText("Enter new workshop details.");
        txtWorkshopName.requestFocus();
    }

    @FXML
    public void handleSaveWorkshop(ActionEvent event) {
        String name = txtWorkshopName.getText().trim();
        String address = txtWorkshopAddress.getText().trim();
        String phone = txtWorkshopPhone.getText().trim();
        if (name.isEmpty() || address.isEmpty() || phone.isEmpty()) {
            lblWorkshopStatusMsg.setText("Fill in all required fields.");
            return;
        }
        FleetManagement fleet = appModel.getFleetManagement();
        Workshop workshop = fleet.findWorkshop(name);
        if (workshop == null) {
            workshop = new Workshop(name, address, phone);
            fleet.addWorkshop(workshop);
            lblWorkshopStatusMsg.setText("Workshop added: " + name);
        } else {
            workshop.setAddress(address);
            workshop.setPhoneNumber(phone);
            lblWorkshopStatusMsg.setText("Workshop updated: " + name);
        }
        refreshAllData();
        tblWorkshops.getSelectionModel().select(workshop);
        showWorkshop(workshop);
    }

    @FXML
    public void handleDeleteWorkshop(ActionEvent event) {
        Workshop workshop = tblWorkshops.getSelectionModel().getSelectedItem();
        if (workshop == null) {
            lblWorkshopStatusMsg.setText("Select a workshop.");
            return;
        }
        if (!workshop.getServiceRecords().isEmpty()) {
            lblWorkshopStatusMsg.setText("Cannot delete workshop with service records.");
            return;
        }
        appModel.getFleetManagement().removeWorkshop(workshop.getName());
        handleNewWorkshop(event);
        refreshAllData();
        lblWorkshopStatusMsg.setText("Workshop deleted.");
    }

    private void showWorkshopService(ServiceRecord record) {
        dpWorkshopServiceDate.setValue(record.getServiceDate());
        cmbWorkshopServiceVehicle.setValue(record.getVehicle());
        txtWorkshopServiceWork.setText(record.getWorkPerformed());
        txtWorkshopServiceCost.setText(String.valueOf(record.getCost()));
        txtWorkshopServiceMileage.setText(String.valueOf(record.getMileageAtService()));
    }

    @FXML
    public void handleNewWorkshopService(ActionEvent event) {
        clearWorkshopServiceFields();
        lblWorkshopStatusMsg.setText("Enter new service details.");
    }

    @FXML
    public void handleSaveWorkshopService(ActionEvent event) {
        try {
            Workshop workshop = tblWorkshops.getSelectionModel().getSelectedItem();
            Vehicle vehicle = cmbWorkshopServiceVehicle.getValue();
            LocalDate date = dpWorkshopServiceDate.getValue();
            String work = txtWorkshopServiceWork.getText().trim();
            if (workshop == null || vehicle == null || date == null || work.isEmpty()) {
                lblWorkshopStatusMsg.setText("Fill in all required fields.");
                return;
            }
            double cost = Double.parseDouble(txtWorkshopServiceCost.getText());
            double mileage = Double.parseDouble(txtWorkshopServiceMileage.getText());
            if (!Double.isFinite(cost) || !Double.isFinite(mileage) || cost < 0 || mileage < 0) {
                lblWorkshopStatusMsg.setText("Invalid cost or mileage.");
                return;
            }
            FleetManagement fleet = appModel.getFleetManagement();
            ServiceRecord record = tblWorkshopServices.getSelectionModel().getSelectedItem();
            if (record == null) {
                fleet.registerServiceRecord(vehicle, workshop, date, work, cost, mileage);
                lblWorkshopStatusMsg.setText("Service record added.");
            } else {
                record.setServiceDate(date);
                record.setWorkPerformed(work);
                record.setCost(cost);
                record.setMileageAtService(mileage);
                fleet.changeServiceVehicle(record, vehicle);
                if (mileage > vehicle.getCurrentMileage()) {
                    vehicle.setCurrentMileage(mileage);
                }
                lblWorkshopStatusMsg.setText("Service record updated.");
            }
            refreshAllData();
            tblWorkshops.getSelectionModel().select(workshop);
            showWorkshop(workshop);
        } catch (NumberFormatException e) {
            lblWorkshopStatusMsg.setText("Enter a valid cost and mileage.");
        }
    }

    @FXML
    public void handleDeleteWorkshopService(ActionEvent event) {
        Workshop workshop = tblWorkshops.getSelectionModel().getSelectedItem();
        ServiceRecord record = tblWorkshopServices.getSelectionModel().getSelectedItem();
        if (workshop == null || record == null) {
            lblWorkshopStatusMsg.setText("Select a service record.");
            return;
        }
        appModel.getFleetManagement().removeServiceRecord(record);
        refreshAllData();
        tblWorkshops.getSelectionModel().select(workshop);
        showWorkshop(workshop);
        lblWorkshopStatusMsg.setText("Service record deleted.");
    }
}
