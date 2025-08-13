package lk.ijse.pahasarastudiofp.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import lk.ijse.pahasarastudiofp.bo.custom.BOFactory;
import lk.ijse.pahasarastudiofp.bo.custom.DiscountBO;
import lk.ijse.pahasarastudiofp.dto.DiscountDTO;
import lk.ijse.pahasarastudiofp.dto.tm.DiscountTM;

import java.net.URL;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;
import java.util.ResourceBundle;

public class DiscountPageController implements Initializable {

    @FXML private TextField txtName;
    @FXML private TextField txtPercentage;
    @FXML private TextField txtAmount;
    @FXML private Button btnSaveDiscount;
    @FXML private Button btnUpdateDiscount;
    @FXML private Button btnDeleteDiscount;
    @FXML private Button btnResetDiscount;
    @FXML private TableView<DiscountTM> tblDiscounts;
    @FXML private TableColumn<DiscountTM, Integer> colDiscountId;
    @FXML private TableColumn<DiscountTM, String> colName;
    @FXML private TableColumn<DiscountTM, Double> colPercentage;
    @FXML private TableColumn<DiscountTM, Double> colAmount;

    DiscountBO discountBO = (DiscountBO) BOFactory.getInstance().getBO(BOFactory.BOTypes.DISCOUNT);
    private final ObservableList<DiscountTM> obList = FXCollections.observableArrayList();
    private int selectedDiscountId = -1;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        colDiscountId.setCellValueFactory(new PropertyValueFactory<>("discountId"));
        colName.setCellValueFactory(new PropertyValueFactory<>("name"));
        colPercentage.setCellValueFactory(new PropertyValueFactory<>("percentage"));
        colAmount.setCellValueFactory(new PropertyValueFactory<>("amount"));

        loadAllDiscounts();

        tblDiscounts.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal != null) fillFields(newVal);
        });

        btnUpdateDiscount.setDisable(true);
        btnDeleteDiscount.setDisable(true);
    }

    private void loadAllDiscounts() {
        try {
            List<DiscountDTO> allDiscounts = discountBO.getAllDiscounts();
            obList.clear();
            for (DiscountDTO d : allDiscounts) {
                obList.add(new DiscountTM(
                        d.getDiscountId(),
                        d.getName(),
                        d.getPercentage(),
                        d.getAmount()
                ));
            }
            tblDiscounts.setItems(obList);
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Failed to load discounts.").show();
        }
    }

    private void fillFields(DiscountTM tm) {
        selectedDiscountId = tm.getDiscountId();
        txtName.setText(tm.getName());
        txtPercentage.setText(tm.getPercentage() != null ? tm.getPercentage().toString() : "");
        txtAmount.setText(tm.getAmount() != null ? tm.getAmount().toString() : "");
        btnSaveDiscount.setDisable(true);
        btnUpdateDiscount.setDisable(false);
        btnDeleteDiscount.setDisable(false);
    }

    private void clearFields() {
        txtName.clear();
        txtPercentage.clear();
        txtAmount.clear();
        selectedDiscountId = -1;
        tblDiscounts.getSelectionModel().clearSelection();
        btnSaveDiscount.setDisable(false);
        btnUpdateDiscount.setDisable(true);
        btnDeleteDiscount.setDisable(true);
    }

    @FXML
    void btnSaveOnAction(ActionEvent event) {
        String name = txtName.getText().trim();
        if (name.isEmpty()) { new Alert(Alert.AlertType.WARNING, "Discount Name is required.").show(); return; }
        Double percentage = parseDouble(txtPercentage.getText());
        Double amount = parseDouble(txtAmount.getText());

        DiscountDTO dto = new DiscountDTO(0, name, percentage, amount);
        try {
            if (discountBO.saveDiscount(dto)) {
                new Alert(Alert.AlertType.INFORMATION, "Discount saved successfully.").show();
                loadAllDiscounts();
                clearFields();
            } else new Alert(Alert.AlertType.ERROR, "Failed to save discount.").show();
        } catch (SQLException | ClassNotFoundException e) { new Alert(Alert.AlertType.ERROR, e.getMessage()).show(); }
    }

    @FXML
    void btnUpdateOnAction(ActionEvent event) {
        if (selectedDiscountId == -1) { new Alert(Alert.AlertType.WARNING, "Select a discount to update.").show(); return; }
        String name = txtName.getText().trim();
        if (name.isEmpty()) { new Alert(Alert.AlertType.WARNING, "Discount Name is required.").show(); return; }
        Double percentage = parseDouble(txtPercentage.getText());
        Double amount = parseDouble(txtAmount.getText());

        DiscountDTO dto = new DiscountDTO(selectedDiscountId, name, percentage, amount);
        try {
            if (discountBO.updateDiscount(dto)) {
                new Alert(Alert.AlertType.INFORMATION, "Discount updated successfully.").show();
                loadAllDiscounts();
                clearFields();
            } else new Alert(Alert.AlertType.ERROR, "Failed to update discount.").show();
        } catch (SQLException | ClassNotFoundException e) { new Alert(Alert.AlertType.ERROR, e.getMessage()).show(); }
    }

    @FXML
    void btnDeleteOnAction(ActionEvent event) {
        if (selectedDiscountId == -1) { new Alert(Alert.AlertType.WARNING, "Select a discount to delete.").show(); return; }
        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION, "Delete this discount?", ButtonType.YES, ButtonType.NO);
        Optional<ButtonType> result = confirm.showAndWait();
        if (result.isPresent() && result.get() == ButtonType.YES) {
            try {
                if (discountBO.deleteDiscount(selectedDiscountId)) {
                    new Alert(Alert.AlertType.INFORMATION, "Deleted successfully.").show();
                    loadAllDiscounts();
                    clearFields();
                } else new Alert(Alert.AlertType.ERROR, "Failed to delete discount.").show();
            } catch (SQLException | ClassNotFoundException e) { new Alert(Alert.AlertType.ERROR, e.getMessage()).show(); }
        }
    }

    @FXML
    void btnResetOnAction(ActionEvent event) { clearFields(); }

    private Double parseDouble(String text) {
        if (text == null || text.isEmpty()) return null;
        try { return Double.parseDouble(text); } catch (NumberFormatException e) { return null; }
    }
}
