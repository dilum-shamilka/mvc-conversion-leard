package lk.ijse.pahasarastudiofp.dao.custom.impl;

import lk.ijse.pahasarastudiofp.dao.SuperDAO;
import lk.ijse.pahasarastudiofp.dao.custom.InvoiceDAO;
import lk.ijse.pahasarastudiofp.db.DBConnection;
import lk.ijse.pahasarastudiofp.dto.InvoiceDTO;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class InvoiceDAOImpl implements InvoiceDAO, SuperDAO {

    @Override
    public boolean save(InvoiceDTO dto) throws SQLException, ClassNotFoundException {
        Connection connection = DBConnection.getInstance().getConnection();
        String sql = "INSERT INTO invoice (appointment_id, date, amount, report_id) VALUES (?, ?, ?, ?)";
        PreparedStatement pstm = connection.prepareStatement(sql);
        pstm.setInt(1, dto.getAppointmentId());
        pstm.setDate(2, new java.sql.Date(dto.getDate().getTime()));
        pstm.setDouble(3, dto.getAmount());
        pstm.setObject(4, dto.getReportId());
        return pstm.executeUpdate() > 0;
    }

    @Override
    public boolean update(InvoiceDTO dto) throws SQLException, ClassNotFoundException {
        Connection connection = DBConnection.getInstance().getConnection();
        String sql = "UPDATE invoice SET appointment_id=?, date=?, amount=?, report_id=? WHERE invoice_id=?";
        PreparedStatement pstm = connection.prepareStatement(sql);
        pstm.setInt(1, dto.getAppointmentId());
        pstm.setDate(2, new java.sql.Date(dto.getDate().getTime()));
        pstm.setDouble(3, dto.getAmount());
        pstm.setObject(4, dto.getReportId());
        pstm.setInt(5, dto.getInvoiceId());
        return pstm.executeUpdate() > 0;
    }

    @Override
    public boolean delete(Integer id) throws SQLException, ClassNotFoundException {
        Connection connection = DBConnection.getInstance().getConnection();
        String sql = "DELETE FROM invoice WHERE invoice_id=?";
        PreparedStatement pstm = connection.prepareStatement(sql);
        pstm.setInt(1, id);
        return pstm.executeUpdate() > 0;
    }

    @Override
    public InvoiceDTO get(Integer id) throws SQLException, ClassNotFoundException {
        Connection connection = DBConnection.getInstance().getConnection();
        String sql = "SELECT * FROM invoice WHERE invoice_id=?";
        PreparedStatement pstm = connection.prepareStatement(sql);
        pstm.setInt(1, id);
        ResultSet rst = pstm.executeQuery();
        if (rst.next()) {
            return new InvoiceDTO(
                    rst.getInt("invoice_id"),
                    rst.getInt("appointment_id"),
                    rst.getDate("date"),
                    rst.getDouble("amount"),
                    rst.getObject("report_id", Integer.class)
            );
        }
        return null;
    }

    @Override
    public List<InvoiceDTO> getAll() throws SQLException, ClassNotFoundException {
        Connection connection = DBConnection.getInstance().getConnection();
        String sql = "SELECT * FROM invoice";
        PreparedStatement pstm = connection.prepareStatement(sql);
        ResultSet rst = pstm.executeQuery();
        List<InvoiceDTO> list = new ArrayList<>();
        while (rst.next()) {
            list.add(new InvoiceDTO(
                    rst.getInt("invoice_id"),
                    rst.getInt("appointment_id"),
                    rst.getDate("date"),
                    rst.getDouble("amount"),
                    rst.getObject("report_id", Integer.class)
            ));
        }
        return list;
    }

    @Override
    public List<Integer> getAllAppointmentIds() throws SQLException, ClassNotFoundException {
        Connection connection = DBConnection.getInstance().getConnection();
        String sql = "SELECT appointment_id FROM appointment";
        PreparedStatement pstm = connection.prepareStatement(sql);
        ResultSet rst = pstm.executeQuery();
        List<Integer> ids = new ArrayList<>();
        while (rst.next()) {
            ids.add(rst.getInt("appointment_id"));
        }
        return ids;
    }

    @Override
    public String getAppointmentName(int appointmentId) throws SQLException, ClassNotFoundException {
        Connection connection = DBConnection.getInstance().getConnection();
        String sql = "SELECT name FROM appointment WHERE appointment_id = ?";
        PreparedStatement pstm = connection.prepareStatement(sql);
        pstm.setInt(1, appointmentId);
        ResultSet rst = pstm.executeQuery();
        if (rst.next()) {
            return rst.getString("name");
        }
        return "Unknown";
    }
}