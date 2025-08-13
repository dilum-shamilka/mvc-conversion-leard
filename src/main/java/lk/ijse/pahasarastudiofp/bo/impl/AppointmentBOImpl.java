package lk.ijse.pahasarastudiofp.bo.impl;

import lk.ijse.pahasarastudiofp.bo.SuperBO;
import lk.ijse.pahasarastudiofp.bo.custom.AppointmentBO;
import lk.ijse.pahasarastudiofp.dao.DAOFactory;
import lk.ijse.pahasarastudiofp.dao.custom.AppointmentDAO;
import lk.ijse.pahasarastudiofp.dto.AppointmentDTO;
import lk.ijse.pahasarastudiofp.entity.Appointment;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AppointmentBOImpl implements AppointmentBO, SuperBO {

    private final AppointmentDAO appointmentDAO = (AppointmentDAO) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.APPOINTMENT);

    @Override
    public boolean saveAppointment(AppointmentDTO dto) throws SQLException, ClassNotFoundException {
        return appointmentDAO.save(new Appointment(dto.getAppointmentId(), dto.getCustomerId(), dto.getPackageId(), dto.getName()));
    }

    @Override
    public boolean updateAppointment(AppointmentDTO dto) throws SQLException, ClassNotFoundException {
        return appointmentDAO.update(new Appointment(dto.getAppointmentId(), dto.getCustomerId(), dto.getPackageId(), dto.getName()));
    }

    @Override
    public boolean deleteAppointment(int id) throws SQLException, ClassNotFoundException {
        return appointmentDAO.delete(id);
    }

    @Override
    public List<AppointmentDTO> getAllAppointments() throws SQLException, ClassNotFoundException {
        List<Appointment> entityList = appointmentDAO.getAll();
        List<AppointmentDTO> dtoList = new ArrayList<>();
        for (Appointment a : entityList) {
            dtoList.add(new AppointmentDTO(a.getAppointmentId(), a.getCustomerId(), a.getPackageId(), a.getName()));
        }
        return dtoList;
    }

    @Override
    public boolean deleteAppointmentAndCustomerIfNoOtherAppointments(int appointmentId) throws SQLException, ClassNotFoundException {
        return appointmentDAO.deleteAppointmentAndCustomerIfNoOtherAppointments(appointmentId);
    }

    @Override
    public String getCustomerName(int customerId) throws SQLException, ClassNotFoundException {
        return appointmentDAO.getCustomerName(customerId);
    }

    @Override
    public String getPackageName(int packageId) throws SQLException, ClassNotFoundException {
        return appointmentDAO.getPackageName(packageId);
    }
}