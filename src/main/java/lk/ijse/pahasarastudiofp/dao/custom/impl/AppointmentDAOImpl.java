package lk.ijse.pahasarastudiofp.dao.custom.impl;

import lk.ijse.pahasarastudiofp.dao.SuperDAO;
import lk.ijse.pahasarastudiofp.dao.custom.AppointmentDAO;
import lk.ijse.pahasarastudiofp.db.DBConnection;
import lk.ijse.pahasarastudiofp.entity.Appointment;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AppointmentDAOImpl implements AppointmentDAO, SuperDAO {

    @Override
    public boolean save(Appointment entity) throws SQLException, ClassNotFoundException {
        Connection connection = DBConnection.getInstance().getConnection();
        PreparedStatement pstm = connection.prepareStatement("INSERT INTO appointment (customer_id, package_id, name) VALUES (?, ?, ?)");
        pstm.setInt(1, entity.getCustomerId());
        pstm.setInt(2, entity.getPackageId());
        pstm.setString(3, entity.getName());
        return pstm.executeUpdate() > 0;
    }

    @Override
    public boolean update(Appointment entity) throws SQLException, ClassNotFoundException {
        Connection connection = DBConnection.getInstance().getConnection();
        PreparedStatement pstm = connection.prepareStatement("UPDATE appointment SET customer_id=?, package_id=?, name=? WHERE appointment_id=?");
        pstm.setInt(1, entity.getCustomerId());
        pstm.setInt(2, entity.getPackageId());
        pstm.setString(3, entity.getName());
        pstm.setInt(4, entity.getAppointmentId());
        return pstm.executeUpdate() > 0;
    }

    @Override
    public boolean delete(Integer id) throws SQLException, ClassNotFoundException {
        Connection connection = DBConnection.getInstance().getConnection();
        PreparedStatement pstm = connection.prepareStatement("DELETE FROM appointment WHERE appointment_id=?");
        pstm.setInt(1, id);
        return pstm.executeUpdate() > 0;
    }

    @Override
    public Appointment get(Integer id) throws SQLException, ClassNotFoundException {
        Connection connection = DBConnection.getInstance().getConnection();
        PreparedStatement pstm = connection.prepareStatement("SELECT * FROM appointment WHERE appointment_id=?");
        pstm.setInt(1, id);
        ResultSet rst = pstm.executeQuery();
        if (rst.next()) {
            return new Appointment(rst.getInt(1), rst.getInt(2), rst.getInt(3), rst.getString(4));
        }
        return null;
    }

    @Override
    public List<Appointment> getAll() throws SQLException, ClassNotFoundException {
        Connection connection = DBConnection.getInstance().getConnection();
        ResultSet rst = connection.prepareStatement("SELECT * FROM appointment").executeQuery();
        List<Appointment> list = new ArrayList<>();
        while (rst.next()) {
            list.add(new Appointment(rst.getInt(1), rst.getInt(2), rst.getInt(3), rst.getString(4)));
        }
        return list;
    }

    @Override
    public int getCustomerIdForAppointment(int appointmentId) throws SQLException, ClassNotFoundException {
        Connection connection = DBConnection.getInstance().getConnection();
        PreparedStatement pstm = connection.prepareStatement("SELECT customer_id FROM appointment WHERE appointment_id = ?");
        pstm.setInt(1, appointmentId);
        ResultSet rst = pstm.executeQuery();
        return rst.next() ? rst.getInt(1) : -1;
    }

    @Override
    public int getAppointmentCountForCustomer(int customerId) throws SQLException, ClassNotFoundException {
        Connection connection = DBConnection.getInstance().getConnection();
        PreparedStatement pstm = connection.prepareStatement("SELECT COUNT(*) FROM appointment WHERE customer_id = ?");
        pstm.setInt(1, customerId);
        ResultSet rst = pstm.executeQuery();
        return rst.next() ? rst.getInt(1) : 0;
    }

    @Override
    public boolean deleteAppointmentAndCustomerIfNoOtherAppointments(int appointmentId) throws SQLException, ClassNotFoundException {
        Connection connection = null;
        try {
            connection = DBConnection.getInstance().getConnection();
            connection.setAutoCommit(false);

            int customerId = getCustomerIdForAppointment(appointmentId);
            if (customerId == -1) {
                connection.rollback();
                return false;
            }

            PreparedStatement pstmAppointment = connection.prepareStatement("DELETE FROM appointment WHERE appointment_id=?");
            pstmAppointment.setInt(1, appointmentId);
            if (pstmAppointment.executeUpdate() == 0) {
                connection.rollback();
                return false;
            }

            int remainingAppointments = getAppointmentCountForCustomer(customerId);
            if (remainingAppointments == 0) {
                PreparedStatement pstmCustomer = connection.prepareStatement("DELETE FROM customer WHERE customer_id=?");
                pstmCustomer.setInt(1, customerId);
                if (pstmCustomer.executeUpdate() == 0) {
                    connection.rollback();
                    return false;
                }
            }

            connection.commit();
            return true;
        } catch (Exception e) {
            if (connection != null) connection.rollback();
            throw e;
        } finally {
            if (connection != null) connection.setAutoCommit(true);
        }
    }

    @Override
    public String getCustomerName(int customerId) throws SQLException, ClassNotFoundException {
        Connection connection = DBConnection.getInstance().getConnection();
        PreparedStatement pstm = connection.prepareStatement("SELECT name FROM customer WHERE customer_id=?");
        pstm.setInt(1, customerId);
        ResultSet rst = pstm.executeQuery();
        return rst.next() ? rst.getString(1) : null;
    }

    @Override
    public String getPackageName(int packageId) throws SQLException, ClassNotFoundException {
        Connection connection = DBConnection.getInstance().getConnection();
        PreparedStatement pstm = connection.prepareStatement("SELECT name FROM package WHERE package_id=?");
        pstm.setInt(1, packageId);
        ResultSet rst = pstm.executeQuery();
        return rst.next() ? rst.getString(1) : null;
    }
}
