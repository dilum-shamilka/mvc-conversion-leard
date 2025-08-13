package lk.ijse.pahasarastudiofp.dao.custom;

import lk.ijse.pahasarastudiofp.dao.CrudDAO;
import lk.ijse.pahasarastudiofp.dto.PaymentDetailsDTO;

import java.sql.SQLException;

public interface PaymentDetailsDAO extends CrudDAO<PaymentDetailsDTO, Integer> {
    String getAppointmentName(int appointmentId) throws SQLException, ClassNotFoundException;
    PaymentDetailsDTO getByAppointmentId(int appointmentId) throws SQLException, ClassNotFoundException;
}