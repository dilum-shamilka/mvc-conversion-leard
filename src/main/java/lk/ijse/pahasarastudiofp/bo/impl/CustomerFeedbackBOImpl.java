package lk.ijse.pahasarastudiofp.bo.impl;


import lk.ijse.pahasarastudiofp.bo.custom.CustomerFeedbackBO;
import lk.ijse.pahasarastudiofp.dao.DAOFactory;
import lk.ijse.pahasarastudiofp.dao.custom.CustomerFeedbackDAO;
import lk.ijse.pahasarastudiofp.dto.CustomerFeedbackDTO;
import lk.ijse.pahasarastudiofp.entity.CustomerFeedback;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CustomerFeedbackBOImpl implements CustomerFeedbackBO {

    private final CustomerFeedbackDAO feedbackDAO = (CustomerFeedbackDAO) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.CUSTOMER_FEEDBACK);

    @Override
    public boolean saveFeedback(CustomerFeedbackDTO dto) throws SQLException, ClassNotFoundException {
        CustomerFeedback entity = new CustomerFeedback(
                dto.getFeedbackId(),
                dto.getCustomerId(),
                dto.getAppointmentId(),
                dto.getRating()
        );
        return feedbackDAO.save(entity);
    }

    @Override
    public boolean updateFeedback(CustomerFeedbackDTO dto) throws SQLException, ClassNotFoundException {
        CustomerFeedback entity = new CustomerFeedback(
                dto.getFeedbackId(),
                dto.getCustomerId(),
                dto.getAppointmentId(),
                dto.getRating()
        );
        return feedbackDAO.update(entity);
    }

    @Override
    public boolean deleteFeedback(int id) throws SQLException, ClassNotFoundException {
        return feedbackDAO.delete(id);
    }

    @Override
    public List<CustomerFeedbackDTO> getAllFeedback() throws SQLException, ClassNotFoundException {
        List<CustomerFeedback> entities = feedbackDAO.getAll();
        List<CustomerFeedbackDTO> dtoList = new ArrayList<>();
        for (CustomerFeedback entity : entities) {
            dtoList.add(new CustomerFeedbackDTO(
                    entity.getFeedbackId(),
                    entity.getCustomerId(),
                    entity.getAppointmentId(),
                    entity.getRating()
            ));
        }
        return dtoList;
    }

    @Override
    public String getCustomerName(int customerId) throws SQLException, ClassNotFoundException {
        return feedbackDAO.getCustomerName(customerId);
    }

    @Override
    public String getAppointmentName(int appointmentId) throws SQLException, ClassNotFoundException {
        return feedbackDAO.getAppointmentName(appointmentId);
    }

    @Override
    public List<Integer> getAllCustomerIds() {
        return List.of();
    }

    @Override
    public List<Integer> getAllAppointmentIds() {
        return List.of();
    }
}