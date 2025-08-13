package lk.ijse.pahasarastudiofp.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.control.TableView;
import lk.ijse.pahasarastudiofp.bo.custom.BOFactory;
import lk.ijse.pahasarastudiofp.bo.custom.PackageBO;
import lk.ijse.pahasarastudiofp.bo.custom.ServiceBO;
import lk.ijse.pahasarastudiofp.dto.PackageDTO;
import lk.ijse.pahasarastudiofp.dto.ServiceDTO;
import lk.ijse.pahasarastudiofp.dto.tm.ServiceTM;

import java.net.URL;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;
import java.util.ResourceBundle;

public class ServicePageController implements Initializable {

    @FXML private ComboBox<Integer> cmbPackageId;
    @FXML private TextField txtServiceName;
    @FXML private TextField txtPrice;

    @FXML private Button btnSaveService;
    @FXML private Button btnUpdateService;
    @FXML private Button btnDeleteService;
    @FXML private Button btnResetService;

    @FXML private TableView<ServiceTM> tblServices;
    @FXML private TableColumn<ServiceTM, Integer> colServiceId;
    @FXML private TableColumn<ServiceTM, Integer> colPackageId;
    @FXML private TableColumn<ServiceTM, String> colServiceName;
    @FXML private TableColumn<ServiceTM, Double> colPrice;

    private final ServiceBO serviceBO = (ServiceBO) BOFactory.getInstance().getBO(BOFactory.BOTypes.SERVICE);
    private final PackageBO packageBO = (PackageBO) BOFactory.getInstance().getBO(BOFactory.BOTypes.PACKAGE);

    private final ObservableList<ServiceTM> obList = FXCollections.observableArrayList();

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        // Some loaders ignore the FXML constant; enforce in code too:
        tblServices.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        setCellValueFactory();
        wireSelectionListener();
        wireEnterKeyToSave();

        try {
            loadPackageIds();
            loadAllServices();
        } catch (SQLException | ClassNotFoundException e) {
            show(AlertType.ERROR, "Initialization Error: " + e.getMessage());
        }

        setModeCreate();
    }

    /* ------- UI wiring ------- */

    private void setCellValueFactory() {
        colServiceId.setCellValueFactory(new PropertyValueFactory<>("serviceId"));
        colPackageId.setCellValueFactory(new PropertyValueFactory<>("packageId"));
        colServiceName.setCellValueFactory(new PropertyValueFactory<>("name"));
        colPrice.setCellValueFactory(new PropertyValueFactory<>("price"));
    }

    private void wireSelectionListener() {
        tblServices.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal != null) {
                fillFields(newVal);
                setModeEdit();
            } else {
                clearFields();
                setModeCreate();
            }
        });
    }

    private void wireEnterKeyToSave() {
        txtPrice.addEventFilter(KeyEvent.KEY_PRESSED, e -> {
            if (e.getCode() == KeyCode.ENTER) {
                btnSaveOnAction(new ActionEvent());
                e.consume();
            }
        });
    }

    /* ------- Data loading ------- */

    private void loadPackageIds() throws SQLException, ClassNotFoundException {
        List<PackageDTO> allPackages = packageBO.getAllPackages();
        cmbPackageId.getItems().setAll(
                allPackages.stream().map(PackageDTO::getPackageId).toList()
        );
    }

    private void loadAllServices() throws SQLException, ClassNotFoundException {
        obList.clear();
        List<ServiceDTO> allServices = serviceBO.getAllServices();
        for (ServiceDTO s : allServices) {
            obList.add(new ServiceTM(s.getServiceId(), s.getPackageId(), s.getName(), s.getPrice()));
        }
        tblServices.setItems(obList);
        tblServices.getSelectionModel().clearSelection();
    }

    /* ------- Helpers ------- */

    private void fillFields(ServiceTM tm) {
        cmbPackageId.setValue(tm.getPackageId());
        txtServiceName.setText(tm.getName());
        txtPrice.setText(String.valueOf(tm.getPrice()));
    }

    private void clearFields() {
        cmbPackageId.getSelectionModel().clearSelection();
        txtServiceName.clear();
        txtPrice.clear();
    }

    private void setModeCreate() {
        btnSaveService.setDisable(false);
        btnUpdateService.setDisable(true);
        btnDeleteService.setDisable(true);
    }

    private void setModeEdit() {
        btnSaveService.setDisable(true);
        btnUpdateService.setDisable(false);
        btnDeleteService.setDisable(false);
    }

    private void show(AlertType type, String msg) {
        new Alert(type, msg).show();
    }

    private Double parsePrice(String text) {
        try {
            if (text == null || text.isBlank()) return null;
            return Double.parseDouble(text.trim());
        } catch (NumberFormatException e) {
            return null;
        }
    }

    /* ------- Actions ------- */

    @FXML
    void btnSaveOnAction(ActionEvent event) {
        Integer packageId = cmbPackageId.getValue();
        String name = txtServiceName.getText();
        Double price = parsePrice(txtPrice.getText());

        if (packageId == null || name == null || name.isBlank() || price == null) {
            show(AlertType.WARNING, "Package ID, Name, and a valid Price are required.");
            return;
        }

        try {
            boolean ok = serviceBO.saveService(new ServiceDTO(0, packageId, name.trim(), price));
            if (ok) {
                show(AlertType.INFORMATION, "Service saved successfully.");
                loadAllServices();
                clearFields();
                setModeCreate();
            } else {
                show(AlertType.ERROR, "Failed to save service.");
            }
        } catch (SQLException | ClassNotFoundException e) {
            show(AlertType.ERROR, "Database error: " + e.getMessage());
        }
    }

    @FXML
    void btnUpdateOnAction(ActionEvent event) {
        ServiceTM selected = tblServices.getSelectionModel().getSelectedItem();
        if (selected == null) {
            show(AlertType.WARNING, "Please select a service to update.");
            return;
        }

        Integer packageId = cmbPackageId.getValue();
        String name = txtServiceName.getText();
        Double price = parsePrice(txtPrice.getText());

        if (packageId == null || name == null || name.isBlank() || price == null) {
            show(AlertType.WARNING, "Package ID, Name, and a valid Price are required.");
            return;
        }

        try {
            boolean ok = serviceBO.updateService(new ServiceDTO(
                    selected.getServiceId(), packageId, name.trim(), price
            ));
            if (ok) {
                show(AlertType.INFORMATION, "Service updated successfully.");
                loadAllServices();
                clearFields();
                setModeCreate();
            } else {
                show(AlertType.ERROR, "Failed to update service.");
            }
        } catch (SQLException | ClassNotFoundException e) {
            show(AlertType.ERROR, "Database error: " + e.getMessage());
        }
    }

    @FXML
    void btnDeleteOnAction(ActionEvent event) {
        ServiceTM selected = tblServices.getSelectionModel().getSelectedItem();
        if (selected == null) {
            show(AlertType.WARNING, "Please select a service to delete.");
            return;
        }

        Alert confirm = new Alert(AlertType.CONFIRMATION,
                "Are you sure you want to delete this service?",
                ButtonType.YES, ButtonType.NO);
        Optional<ButtonType> res = confirm.showAndWait();
        if (res.isPresent() && res.get() == ButtonType.YES) {
            try {
                boolean ok = serviceBO.deleteService(selected.getServiceId());
                if (ok) {
                    show(AlertType.INFORMATION, "Service deleted successfully.");
                    loadAllServices();
                    clearFields();
                    setModeCreate();
                } else {
                    show(AlertType.ERROR, "Failed to delete service.");
                }
            } catch (SQLException | ClassNotFoundException e) {
                show(AlertType.ERROR, "Database error: " + e.getMessage());
            }
        }
    }

    @FXML
    void btnResetOnAction(ActionEvent event) {
        clearFields();
        tblServices.getSelectionModel().clearSelection();
        setModeCreate();
    }
}
