package lk.ijse.pahasarastudiofp.bo.impl;

import lk.ijse.pahasarastudiofp.bo.SuperBO;
import lk.ijse.pahasarastudiofp.bo.custom.InvoiceBO;
import lk.ijse.pahasarastudiofp.dao.DAOFactory;
import lk.ijse.pahasarastudiofp.dao.custom.InvoiceDAO;
import lk.ijse.pahasarastudiofp.dto.InvoiceDTO;

import java.sql.SQLException;
import java.util.List;

public class InvoiceBOImpl implements InvoiceBO {

    private final InvoiceDAO invoiceDAO = (InvoiceDAO) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.INVOICE);

    @Override
    public boolean saveInvoice(InvoiceDTO dto) throws SQLException, ClassNotFoundException {
        return invoiceDAO.save(dto);
    }

    @Override
    public boolean updateInvoice(InvoiceDTO dto) throws SQLException, ClassNotFoundException {
        return invoiceDAO.update(dto);
    }

    @Override
    public boolean deleteInvoice(int id) throws SQLException, ClassNotFoundException {
        return invoiceDAO.delete(id);
    }

    @Override
    public List<InvoiceDTO> getAllInvoices() throws SQLException, ClassNotFoundException {
        return invoiceDAO.getAll();
    }

    @Override
    public List<Integer> getAppointmentIds() throws SQLException, ClassNotFoundException {
        return invoiceDAO.getAllAppointmentIds();
    }

    @Override
    public String getAppointmentName(int appointmentId) throws SQLException, ClassNotFoundException {
        return invoiceDAO.getAppointmentName(appointmentId);
    }
}