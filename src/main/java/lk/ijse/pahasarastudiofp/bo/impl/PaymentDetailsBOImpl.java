package lk.ijse.pahasarastudiofp.bo.impl;

import lk.ijse.pahasarastudiofp.bo.custom.PaymentDetailsBO;
import lk.ijse.pahasarastudiofp.dao.DAOFactory;
import lk.ijse.pahasarastudiofp.dao.custom.PaymentDetailsDAO;
import lk.ijse.pahasarastudiofp.dto.PaymentDetailsDTO;

import java.sql.SQLException;
import java.util.List;

public class PaymentDetailsBOImpl implements PaymentDetailsBO {

    private final PaymentDetailsDAO paymentDetailsDAO =
            (PaymentDetailsDAO) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.PAYMENT_DETAILS);

    @Override
    public List<PaymentDetailsDTO> getAll() throws SQLException, ClassNotFoundException {
        return paymentDetailsDAO.getAll();
    }

    @Override
    public boolean save(PaymentDetailsDTO dto) throws SQLException, ClassNotFoundException {
        return paymentDetailsDAO.save(dto);
    }

    @Override
    public boolean update(PaymentDetailsDTO dto) throws SQLException, ClassNotFoundException {
        return paymentDetailsDAO.update(dto);
    }

    @Override
    public boolean delete(int paymentId) throws SQLException, ClassNotFoundException {
        return paymentDetailsDAO.delete(paymentId);
    }

    @Override
    public String getAppointmentName(int appointmentId) throws SQLException, ClassNotFoundException {
        return paymentDetailsDAO.getAppointmentName(appointmentId);
    }
}