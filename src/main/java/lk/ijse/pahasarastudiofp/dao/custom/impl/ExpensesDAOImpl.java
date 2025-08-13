package lk.ijse.pahasarastudiofp.dao.custom.impl;

import lk.ijse.pahasarastudiofp.dao.SuperDAO;
import lk.ijse.pahasarastudiofp.dao.custom.ExpensesDAO;
import lk.ijse.pahasarastudiofp.db.DBConnection;
import lk.ijse.pahasarastudiofp.dto.ExpensesDTO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ExpensesDAOImpl implements ExpensesDAO, SuperDAO {

    @Override
    public boolean save(ExpensesDTO dto) throws SQLException, ClassNotFoundException {
        String sql = "INSERT INTO expenses (employee_id, amount, description) VALUES (?, ?, ?)";
        Connection connection = DBConnection.getInstance().getConnection();
        PreparedStatement pstm = connection.prepareStatement(sql);
        pstm.setInt(1, dto.getEmployeeId());
        pstm.setDouble(2, dto.getAmount());
        pstm.setString(3, dto.getDescription());
        return pstm.executeUpdate() > 0;
    }

    @Override
    public boolean update(ExpensesDTO dto) throws SQLException, ClassNotFoundException {
        String sql = "UPDATE expenses SET employee_id=?, amount=?, description=? WHERE expenses_id=?";
        Connection connection = DBConnection.getInstance().getConnection();
        PreparedStatement pstm = connection.prepareStatement(sql);
        pstm.setInt(1, dto.getEmployeeId());
        pstm.setDouble(2, dto.getAmount());
        pstm.setString(3, dto.getDescription());
        pstm.setInt(4, dto.getExpensesId());
        return pstm.executeUpdate() > 0;
    }

    @Override
    public boolean delete(Integer id) throws SQLException, ClassNotFoundException {
        String sql = "DELETE FROM expenses WHERE expenses_id=?";
        Connection connection = DBConnection.getInstance().getConnection();
        PreparedStatement pstm = connection.prepareStatement(sql);
        pstm.setInt(1, id);
        return pstm.executeUpdate() > 0;
    }

    @Override
    public ExpensesDTO get(Integer id) throws SQLException, ClassNotFoundException {
        String sql = "SELECT * FROM expenses WHERE expenses_id=?";
        Connection connection = DBConnection.getInstance().getConnection();
        PreparedStatement pstm = connection.prepareStatement(sql);
        pstm.setInt(1, id);
        ResultSet rst = pstm.executeQuery();
        if (rst.next()) {
            return new ExpensesDTO(
                    rst.getInt("expenses_id"),
                    rst.getInt("employee_id"),
                    rst.getDouble("amount"),
                    rst.getString("description")
            );
        }
        return null;
    }

    @Override
    public List<ExpensesDTO> getAll() throws SQLException, ClassNotFoundException {
        String sql = "SELECT * FROM expenses";
        Connection connection = DBConnection.getInstance().getConnection();
        PreparedStatement pstm = connection.prepareStatement(sql);
        ResultSet rst = pstm.executeQuery();
        List<ExpensesDTO> expenses = new ArrayList<>();
        while (rst.next()) {
            expenses.add(new ExpensesDTO(
                    rst.getInt("expenses_id"),
                    rst.getInt("employee_id"),
                    rst.getDouble("amount"),
                    rst.getString("description")
            ));
        }
        return expenses;
    }

    @Override
    public String getEmployeeName(int employeeId) throws SQLException, ClassNotFoundException {
        String sql = "SELECT name FROM employee WHERE employee_id=?";
        Connection connection = DBConnection.getInstance().getConnection();
        PreparedStatement pstm = connection.prepareStatement(sql);
        pstm.setInt(1, employeeId);
        ResultSet rst = pstm.executeQuery();
        if (rst.next()) {
            return rst.getString("name");
        }
        return null;
    }
}