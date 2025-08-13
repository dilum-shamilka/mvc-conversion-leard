package lk.ijse.pahasarastudiofp.dao.custom;

import lk.ijse.pahasarastudiofp.dao.CrudDAO;
import lk.ijse.pahasarastudiofp.entity.Appointment;

import java.sql.SQLException;

public interface AppointmentDAO extends CrudDAO<Appointment, Integer> {
    int getCustomerIdForAppointment(int appointmentId) throws SQLException, ClassNotFoundException;
    int getAppointmentCountForCustomer(int customerId) throws SQLException, ClassNotFoundException;
    boolean deleteAppointmentAndCustomerIfNoOtherAppointments(int appointmentId) throws SQLException, ClassNotFoundException;
    String getCustomerName(int customerId) throws SQLException, ClassNotFoundException;
    String getPackageName(int packageId) throws SQLException, ClassNotFoundException;
}
