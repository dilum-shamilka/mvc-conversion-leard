package lk.ijse.pahasarastudiofp.bo.custom;

import lk.ijse.pahasarastudiofp.bo.SuperBO;
import lk.ijse.pahasarastudiofp.dto.ExpensesDTO;

import java.sql.SQLException;
import java.util.List;

public interface ExpensesBO extends SuperBO {
    boolean saveExpense(ExpensesDTO dto) throws SQLException, ClassNotFoundException;
    boolean updateExpense(ExpensesDTO dto) throws SQLException, ClassNotFoundException;
    boolean deleteExpense(int id) throws SQLException, ClassNotFoundException;
    List<ExpensesDTO> getAllExpenses() throws SQLException, ClassNotFoundException;
    ExpensesDTO getExpense(int id) throws SQLException, ClassNotFoundException;
    String getEmployeeName(int employeeId) throws SQLException, ClassNotFoundException;
}