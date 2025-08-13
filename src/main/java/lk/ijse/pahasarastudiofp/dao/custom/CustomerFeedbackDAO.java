package lk.ijse.pahasarastudiofp.dao.custom;

import lk.ijse.pahasarastudiofp.dao.CrudDAO;
import lk.ijse.pahasarastudiofp.entity.CustomerFeedback;

import java.sql.SQLException;
import java.util.List;

public interface CustomerFeedbackDAO extends CrudDAO<CustomerFeedback, Integer> {
     String getCustomerName(int customerId) throws SQLException, ClassNotFoundException;
     String getAppointmentName(int appointmentId) throws SQLException, ClassNotFoundException;
}