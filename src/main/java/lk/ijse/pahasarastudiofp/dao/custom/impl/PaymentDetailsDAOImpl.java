package lk.ijse.pahasarastudiofp.dao.custom.impl;

import lk.ijse.pahasarastudiofp.dao.SuperDAO;
import lk.ijse.pahasarastudiofp.dao.custom.PaymentDetailsDAO;
import lk.ijse.pahasarastudiofp.db.DBConnection;
import lk.ijse.pahasarastudiofp.dto.PaymentDetailsDTO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PaymentDetailsDAOImpl implements PaymentDetailsDAO, SuperDAO {

    @Override
    public boolean save(PaymentDetailsDTO dto) throws SQLException, ClassNotFoundException {
        Connection connection = DBConnection.getInstance().getConnection();
        String sql = "INSERT INTO payment_details (appointment_id, amount) VALUES (?, ?)";
        PreparedStatement pstm = connection.prepareStatement(sql);
        pstm.setInt(1, dto.getAppointmentId());
        pstm.setDouble(2, dto.getAmount());
        return pstm.executeUpdate() > 0;
    }

    @Override
    public boolean update(PaymentDetailsDTO dto) throws SQLException, ClassNotFoundException {
        Connection connection = DBConnection.getInstance().getConnection();
        String sql = "UPDATE payment_details SET appointment_id=?, amount=? WHERE payment_id=?";
        PreparedStatement pstm = connection.prepareStatement(sql);
        pstm.setInt(1, dto.getAppointmentId());
        pstm.setDouble(2, dto.getAmount());
        pstm.setInt(3, dto.getPaymentId());
        return pstm.executeUpdate() > 0;
    }

    @Override
    public boolean delete(Integer id) throws SQLException, ClassNotFoundException {
        Connection connection = DBConnection.getInstance().getConnection();
        String sql = "DELETE FROM payment_details WHERE payment_id=?";
        PreparedStatement pstm = connection.prepareStatement(sql);
        pstm.setInt(1, id);
        return pstm.executeUpdate() > 0;
    }

    @Override
    public PaymentDetailsDTO get(Integer id) throws SQLException, ClassNotFoundException {
        Connection connection = DBConnection.getInstance().getConnection();
        String sql = "SELECT payment_id, appointment_id, amount FROM payment_details WHERE payment_id=?";
        PreparedStatement pstm = connection.prepareStatement(sql);
        pstm.setInt(1, id);
        ResultSet rst = pstm.executeQuery();
        if (rst.next()) {
            return new PaymentDetailsDTO(
                    rst.getInt("payment_id"),
                    rst.getInt("appointment_id"),
                    rst.getDouble("amount")
            );
        }
        return null;
    }

    @Override
    public List<PaymentDetailsDTO> getAll() throws SQLException, ClassNotFoundException {
        Connection connection = DBConnection.getInstance().getConnection();
        String sql = "SELECT payment_id, appointment_id, amount FROM payment_details";
        PreparedStatement pstm = connection.prepareStatement(sql);
        ResultSet rst = pstm.executeQuery();
        List<PaymentDetailsDTO> list = new ArrayList<>();
        while (rst.next()) {
            list.add(new PaymentDetailsDTO(
                    rst.getInt("payment_id"),
                    rst.getInt("appointment_id"),
                    rst.getDouble("amount")
            ));
        }
        return list;
    }

    @Override
    public String getAppointmentName(int appointmentId) throws SQLException, ClassNotFoundException {
        // Correct implementation for getting appointment name from the appointment table
        Connection connection = DBConnection.getInstance().getConnection();
        String sql = "SELECT name FROM appointment WHERE appointment_id=?";
        PreparedStatement pstm = connection.prepareStatement(sql);
        pstm.setInt(1, appointmentId);
        ResultSet rst = pstm.executeQuery();
        if (rst.next()) {
            return rst.getString("name");
        }
        return "Unknown Appointment";
    }

    @Override
    public PaymentDetailsDTO getByAppointmentId(int appointmentId) throws SQLException, ClassNotFoundException {
        Connection connection = DBConnection.getInstance().getConnection();
        String sql = "SELECT payment_id, appointment_id, amount FROM payment_details WHERE appointment_id=?";
        PreparedStatement pstm = connection.prepareStatement(sql);
        pstm.setInt(1, appointmentId);
        ResultSet rst = pstm.executeQuery();
        if (rst.next()) {
            return new PaymentDetailsDTO(
                    rst.getInt("payment_id"),
                    rst.getInt("appointment_id"),
                    rst.getDouble("amount")
            );
        }
        return null;
    }
}