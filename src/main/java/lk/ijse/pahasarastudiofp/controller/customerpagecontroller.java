package lk.ijse.pahasarastudiofp.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import lk.ijse.pahasarastudiofp.bo.custom.BOFactory;
import lk.ijse.pahasarastudiofp.bo.custom.BOFactory.BOTypes;
import lk.ijse.pahasarastudiofp.bo.custom.CustomerBO;
import lk.ijse.pahasarastudiofp.dto.CustomerDTO;
import lk.ijse.pahasarastudiofp.dto.tm.CustomerTM;

import java.net.URL;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.ResourceBundle;

public class customerpagecontroller implements Initializable {

    // Renamed the TableView to match the FXML
    @FXML private TableView<CustomerTM> tblCustomers;
    @FXML private TableColumn<CustomerTM, Integer> colId;
    @FXML private TableColumn<CustomerTM, String> colName;
    @FXML private TableColumn<CustomerTM, String> colEmail;
    @FXML private TableColumn<CustomerTM, String> colContact;
    @FXML private TableColumn<CustomerTM, String> colAddress;

    // Added the missing txtCustomerId TextField
    @FXML private TextField txtCustomerId;
    @FXML private TextField txtName;
    @FXML private TextField txtEmail;
    @FXML private TextField txtContact;
    @FXML private TextField txtAddress;

    private final CustomerBO customerBO = (CustomerBO) BOFactory.getInstance().getBO(BOTypes.CUSTOMER);

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        colId.setCellValueFactory(new PropertyValueFactory<>("customerId"));
        colName.setCellValueFactory(new PropertyValueFactory<>("name"));
        colEmail.setCellValueFactory(new PropertyValueFactory<>("email"));
        colContact.setCellValueFactory(new PropertyValueFactory<>("contact"));
        colAddress.setCellValueFactory(new PropertyValueFactory<>("address"));

        loadAllCustomers();

        // The TableView variable name must be corrected here as well
        tblCustomers.getSelectionModel().selectedItemProperty().addListener((obs, oldSel, newSel) -> {
            if (newSel != null) {
                txtCustomerId.setText(String.valueOf(newSel.getCustomerId()));
                txtName.setText(newSel.getName());
                txtEmail.setText(newSel.getEmail());
                txtContact.setText(newSel.getContact());
                txtAddress.setText(newSel.getAddress());
            }
        });
    }

    private void loadAllCustomers() {
        try {
            ArrayList<CustomerDTO> customers = customerBO.getAllCustomers();
            ObservableList<CustomerTM> list = FXCollections.observableArrayList();
            for (CustomerDTO c : customers) {
                list.add(new CustomerTM(c.getCustomerId(), c.getName(), c.getEmail(), c.getContact(), c.getAddress()));
            }
            // The TableView variable name must be corrected here as well
            tblCustomers.setItems(list);
        } catch (Exception e) {
            showError("Failed to load customers: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // Renamed methods to match FXML onAction names
    @FXML
    private void btnSaveOnAction(javafx.event.ActionEvent event) {
        try {
            String name = txtName.getText().trim();
            if (name.isEmpty()) { showWarning("Name required"); return; }
            CustomerDTO dto = new CustomerDTO(0, name, txtEmail.getText().trim(), txtContact.getText().trim(), txtAddress.getText().trim());
            boolean ok = customerBO.saveCustomer(dto);
            if (ok) {
                showInfo("Saved");
                loadAllCustomers();
                clearForm();
            } else {
                showWarning("Save failed");
            }
        } catch (Exception e) {
            showError("Save error: " + e.getMessage());
            e.printStackTrace();
        }
    }

    @FXML
    private void btnUpdateOnAction(javafx.event.ActionEvent event) {
        try {
            int id = Integer.parseInt(txtCustomerId.getText().trim());
            CustomerDTO dto = new CustomerDTO(id, txtName.getText().trim(), txtEmail.getText().trim(), txtContact.getText().trim(), txtAddress.getText().trim());
            boolean ok = customerBO.updateCustomer(dto);
            if (ok) {
                showInfo("Updated");
                loadAllCustomers();
                clearForm();
            } else {
                showWarning("Update failed");
            }
        } catch (NumberFormatException e) {
            showWarning("Select a record first");
        } catch (Exception e) {
            showError("Update error: " + e.getMessage());
            e.printStackTrace();
        }
    }

    @FXML
    private void btnDeleteOnAction(javafx.event.ActionEvent event) {
        try {
            int id = Integer.parseInt(txtCustomerId.getText().trim());
            boolean ok = customerBO.deleteCustomer(id);
            if (ok) {
                showInfo("Deleted");
                loadAllCustomers();
                clearForm();
            } else {
                showWarning("Delete failed");
            }
        } catch (NumberFormatException e) {
            showWarning("Select a record first");
        } catch (Exception e) {
            showError("Delete error: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // Added missing method for the reset button
    @FXML
    private void btnResetOnAction(javafx.event.ActionEvent event) {
        clearForm();
    }

    private void clearForm() {
        txtCustomerId.clear();
        txtName.clear();
        txtEmail.clear();
        txtContact.clear();
        txtAddress.clear();
    }

    private void showInfo(String msg) {
        new Alert(Alert.AlertType.INFORMATION, msg, ButtonType.OK).showAndWait();
    }
    private void showWarning(String msg) {
        new Alert(Alert.AlertType.WARNING, msg, ButtonType.OK).showAndWait();
    }
    private void showError(String msg) {
        new Alert(Alert.AlertType.ERROR, msg, ButtonType.OK).showAndWait();
    }
}