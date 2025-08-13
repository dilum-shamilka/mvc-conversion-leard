package lk.ijse.pahasarastudiofp.bo.custom;// package lk.ijse.pahasarastudiofp.bo;

import lk.ijse.pahasarastudiofp.bo.SuperBO;
import lk.ijse.pahasarastudiofp.dto.InvoiceDTO;

import java.sql.SQLException;
import java.util.List;

public interface InvoiceBO extends SuperBO {
    boolean saveInvoice(InvoiceDTO dto) throws SQLException, ClassNotFoundException;
    boolean updateInvoice(InvoiceDTO dto) throws SQLException, ClassNotFoundException;
    boolean deleteInvoice(int id) throws SQLException, ClassNotFoundException;
    List<InvoiceDTO> getAllInvoices() throws SQLException, ClassNotFoundException;
    List<Integer> getAppointmentIds() throws SQLException, ClassNotFoundException;
    String getAppointmentName(int appointmentId) throws SQLException, ClassNotFoundException;
}
