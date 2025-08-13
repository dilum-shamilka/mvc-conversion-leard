package lk.ijse.pahasarastudiofp.bo.custom;

import lk.ijse.pahasarastudiofp.bo.SuperBO;
import lk.ijse.pahasarastudiofp.dto.PaymentDetailsDTO;

import java.sql.SQLException;
import java.util.List;

public interface PaymentDetailsBO extends SuperBO {
    List<PaymentDetailsDTO> getAll() throws SQLException, ClassNotFoundException;
    boolean save(PaymentDetailsDTO dto) throws SQLException, ClassNotFoundException;
    boolean update(PaymentDetailsDTO dto) throws SQLException, ClassNotFoundException;
    boolean delete(int paymentId) throws SQLException, ClassNotFoundException;
    String getAppointmentName(int appointmentId) throws SQLException, ClassNotFoundException;
}