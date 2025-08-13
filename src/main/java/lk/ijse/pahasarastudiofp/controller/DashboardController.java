package lk.ijse.pahasarastudiofp.controller;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Modality;
import javafx.stage.Stage;
import lk.ijse.pahasarastudiofp.db.DBConnection;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.view.JasperViewer;

import java.io.IOException;
import java.net.URL;
import java.sql.Connection;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class DashboardController {

    public void openUserPage(ActionEvent e) throws IOException { loadAndShowStage(e, "user.fxml", "User Management"); }
    public void openCustomerPage(ActionEvent e) throws IOException { loadAndShowStage(e, "customer.fxml", "Customer Management"); }
    public void openAppointmentPage(ActionEvent e) throws IOException { loadAndShowStage(e, "Appoinment.fxml", "Appointment Management"); }
    public void openPackagePage(ActionEvent e) throws IOException { loadAndShowStage(e, "package.fxml", "Package Management"); }
    public void openPaymentDetailsPage(ActionEvent e) throws IOException { loadAndShowStage(e, "paymentdetails.fxml", "Payment Details Management"); }
    public void openInvoicePage(ActionEvent e) throws IOException { loadAndShowStage(e, "Invoice.fxml", "Invoice Management"); }
    public void openDiscountPage(ActionEvent e) throws IOException { loadAndShowStage(e, "DiscountsPage.fxml", "Discount Management"); }
    public void openServicePage(ActionEvent e) throws IOException { loadAndShowStage(e, "service.fxml", "Service Management"); }
    public void openEmployeePage(ActionEvent e) throws IOException { loadAndShowStage(e, "employee.fxml", "Employee Management"); }
    public void openExpensesPage(ActionEvent e) throws IOException { loadAndShowStage(e, "Expenses.fxml", "Expenses Management"); }
    public void openEventLocationPage(ActionEvent e) throws IOException { loadAndShowStage(e, "eventlocation.fxml", "Event Location Management"); }
    public void openCustomerFeedbackPage(ActionEvent e) throws IOException { loadAndShowStage(e, "Customerfeedback.fxml", "Customer Feedback Management"); }
    public void openEmailSenderPage(ActionEvent e) throws IOException { loadAndShowStage(e, "email.fxml", "Send Email"); }

    public void openReportPage(ActionEvent actionEvent) {
        try {
            JasperReport report = JasperCompileManager.compileReport(
                    Objects.requireNonNull(getClass().getResourceAsStream("/Report/customer.jrxml"),
                            "Report not found: /Report/customer.jrxml")
            );
            Connection connection = DBConnection.getInstance().getConnection();
            Map<String, Object> parameters = new HashMap<>();
            parameters.put("P_DATE", LocalDate.now().toString());
            JasperPrint jasperPrint = JasperFillManager.fillReport(report, parameters, connection);
            JasperViewer.viewReport(jasperPrint, false);
        } catch (Exception e) {
            e.printStackTrace();
            System.err.println("Failed to open report: " + e.getMessage());
        }
    }

    public void logout(ActionEvent event) {
        try {
            Stage current = (Stage) ((Node) event.getSource()).getScene().getWindow();

            URL goodbyeUrl = getClass().getResource("/view/Goodbye.fxml");
            if (goodbyeUrl == null) {
                System.err.println("Error: Goodbye.fxml not found at /view/Goodbye.fxml. Check your resource path.");
                return;
            }

            Parent goodbyeRoot = FXMLLoader.load(goodbyeUrl);
            Stage goodbyeStage = new Stage();
            goodbyeStage.setTitle("Farewell!");
            goodbyeStage.initOwner(current);
            goodbyeStage.initModality(Modality.APPLICATION_MODAL);
            goodbyeStage.setScene(new Scene(goodbyeRoot));
            goodbyeStage.showAndWait();

            current.close();
            Platform.exit();
        } catch (IOException e) {
            e.printStackTrace();
            System.err.println("An error occurred during logout sequence: " + e.getMessage());
        }
    }

    /* --------- Shared loader ---------- */

    private void loadAndShowStage(ActionEvent trigger, String fxmlFileName, String title) throws IOException {
        URL fxmlUrl = getClass().getResource("/view/" + fxmlFileName);
        if (fxmlUrl == null) {
            String msg = "FXML file not found at /view/" + fxmlFileName + ". " +
                    "Ensure the file exists and is placed under src/main/resources/view.";
            System.err.println(msg);
            throw new IOException(msg);
        }

        FXMLLoader loader = new FXMLLoader(fxmlUrl);
        Parent root = loader.load();

        Stage owner = (Stage) ((Node) trigger.getSource()).getScene().getWindow();
        Stage stage = new Stage();
        stage.setTitle(title);
        stage.setScene(new Scene(root));
        stage.initOwner(owner);
        stage.show();
    }
}
