package lk.ijse.pahasarastudiofp.dao.custom;

import lk.ijse.pahasarastudiofp.dao.CrudDAO;
import lk.ijse.pahasarastudiofp.dto.InvoiceDTO;

import java.sql.SQLException;
import java.util.List;

public interface InvoiceDAO extends CrudDAO<InvoiceDTO, Integer> {
    List<Integer> getAllAppointmentIds() throws SQLException, ClassNotFoundException;
    String getAppointmentName(int appointmentId) throws SQLException, ClassNotFoundException;
}