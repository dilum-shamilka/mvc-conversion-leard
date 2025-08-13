package lk.ijse.pahasarastudiofp.bo.custom;

import lk.ijse.pahasarastudiofp.dto.AppointmentDTO;

import java.sql.SQLException;
import java.util.List;

public interface AppointmentBO {
    boolean saveAppointment(AppointmentDTO dto) throws SQLException, ClassNotFoundException;
    boolean updateAppointment(AppointmentDTO dto) throws SQLException, ClassNotFoundException;
    boolean deleteAppointment(int id) throws SQLException, ClassNotFoundException;
    List<AppointmentDTO> getAllAppointments() throws SQLException, ClassNotFoundException;
    boolean deleteAppointmentAndCustomerIfNoOtherAppointments(int appointmentId) throws SQLException, ClassNotFoundException;
    String getCustomerName(int customerId) throws SQLException, ClassNotFoundException;
    String getPackageName(int packageId) throws SQLException, ClassNotFoundException;
}
