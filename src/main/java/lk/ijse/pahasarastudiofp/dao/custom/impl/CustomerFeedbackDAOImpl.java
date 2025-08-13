package lk.ijse.pahasarastudiofp.dao.custom.impl;

import lk.ijse.pahasarastudiofp.dao.SuperDAO;
import lk.ijse.pahasarastudiofp.dao.custom.CustomerFeedbackDAO;
import lk.ijse.pahasarastudiofp.db.DBConnection;
import lk.ijse.pahasarastudiofp.entity.CustomerFeedback;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CustomerFeedbackDAOImpl implements CustomerFeedbackDAO, SuperDAO {

    @Override
    public boolean save(CustomerFeedback entity) throws SQLException, ClassNotFoundException {
        Connection connection = DBConnection.getInstance().getConnection();
        String sql = "INSERT INTO customer_feedback (customer_id, appointment_id, rating) VALUES (?, ?, ?)";
        PreparedStatement pstm = connection.prepareStatement(sql);
        pstm.setInt(1, entity.getCustomerId());
        pstm.setInt(2, entity.getAppointmentId());
        pstm.setInt(3, entity.getRating());
        return pstm.executeUpdate() > 0;
    }

    @Override
    public boolean update(CustomerFeedback entity) throws SQLException, ClassNotFoundException {
        Connection connection = DBConnection.getInstance().getConnection();
        String sql = "UPDATE customer_feedback SET customer_id=?, appointment_id=?, rating=? WHERE feedback_id=?";
        PreparedStatement pstm = connection.prepareStatement(sql);
        pstm.setInt(1, entity.getCustomerId());
        pstm.setInt(2, entity.getAppointmentId());
        pstm.setInt(3, entity.getRating());
        pstm.setInt(4, entity.getFeedbackId());
        return pstm.executeUpdate() > 0;
    }

    @Override
    public boolean delete(Integer id) throws SQLException, ClassNotFoundException {
        Connection connection = DBConnection.getInstance().getConnection();
        String sql = "DELETE FROM customer_feedback WHERE feedback_id=?";
        PreparedStatement pstm = connection.prepareStatement(sql);
        pstm.setInt(1, id);
        return pstm.executeUpdate() > 0;
    }

    @Override
    public CustomerFeedback get(Integer id) throws SQLException, ClassNotFoundException {
        Connection connection = DBConnection.getInstance().getConnection();
        String sql = "SELECT * FROM customer_feedback WHERE feedback_id=?";
        PreparedStatement pstm = connection.prepareStatement(sql);
        pstm.setInt(1, id);
        ResultSet rst = pstm.executeQuery();
        if (rst.next()) {
            return new CustomerFeedback(
                    rst.getInt("feedback_id"),
                    rst.getInt("customer_id"),
                    rst.getInt("appointment_id"),
                    rst.getInt("rating")
            );
        }
        return null;
    }

    @Override
    public List<CustomerFeedback> getAll() throws SQLException, ClassNotFoundException {
        Connection connection = DBConnection.getInstance().getConnection();
        String sql = "SELECT * FROM customer_feedback";
        PreparedStatement pstm = connection.prepareStatement(sql);
        ResultSet rst = pstm.executeQuery();
        List<CustomerFeedback> feedbackList = new ArrayList<>();
        while (rst.next()) {
            feedbackList.add(new CustomerFeedback(
                    rst.getInt("feedback_id"),
                    rst.getInt("customer_id"),
                    rst.getInt("appointment_id"),
                    rst.getInt("rating")
            ));
        }
        return feedbackList;
    }

    @Override
    public String getCustomerName(int customerId) throws SQLException, ClassNotFoundException {
        Connection connection = DBConnection.getInstance().getConnection();
        String sql = "SELECT name FROM customer WHERE customer_id=?";
        PreparedStatement pstm = connection.prepareStatement(sql);
        pstm.setInt(1, customerId);
        ResultSet rst = pstm.executeQuery();
        if (rst.next()) {
            return rst.getString("name");
        }
        return null;
    }

    @Override
    public String getAppointmentName(int appointmentId) throws SQLException, ClassNotFoundException {
        Connection connection = DBConnection.getInstance().getConnection();
        String sql = "SELECT name FROM appointment WHERE appointment_id=?";
        PreparedStatement pstm = connection.prepareStatement(sql);
        pstm.setInt(1, appointmentId);
        ResultSet rst = pstm.executeQuery();
        if (rst.next()) {
            return rst.getString("name");
        }
        return null;
    }
}