package lk.ijse.pahasarastudiofp.bo.custom;

import lk.ijse.pahasarastudiofp.bo.SuperBO;
import lk.ijse.pahasarastudiofp.dto.CustomerFeedbackDTO;

import java.sql.SQLException;
import java.util.List;

public interface CustomerFeedbackBO extends SuperBO {
    boolean saveFeedback(CustomerFeedbackDTO dto) throws SQLException, ClassNotFoundException;
    boolean updateFeedback(CustomerFeedbackDTO dto) throws SQLException, ClassNotFoundException;
    boolean deleteFeedback(int id) throws SQLException, ClassNotFoundException;
    List<CustomerFeedbackDTO> getAllFeedback() throws SQLException, ClassNotFoundException;
    String getCustomerName(int customerId) throws SQLException, ClassNotFoundException;
    String getAppointmentName(int appointmentId) throws SQLException, ClassNotFoundException;

    List<Integer> getAllCustomerIds();

    List<Integer> getAllAppointmentIds();
}