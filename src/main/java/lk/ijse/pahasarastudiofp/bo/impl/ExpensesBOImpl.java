package lk.ijse.pahasarastudiofp.bo.impl;

import lk.ijse.pahasarastudiofp.bo.custom.ExpensesBO;
import lk.ijse.pahasarastudiofp.dao.custom.ExpensesDAO;
import lk.ijse.pahasarastudiofp.dao.DAOFactory;
import lk.ijse.pahasarastudiofp.dto.ExpensesDTO;

import java.sql.SQLException;
import java.util.List;

public class ExpensesBOImpl implements ExpensesBO {

    private final ExpensesDAO expensesDAO = (ExpensesDAO) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.EXPENSES);

    @Override
    public boolean saveExpense(ExpensesDTO dto) throws SQLException, ClassNotFoundException {
        return expensesDAO.save(dto);
    }

    @Override
    public boolean updateExpense(ExpensesDTO dto) throws SQLException, ClassNotFoundException {
        return expensesDAO.update(dto);
    }

    @Override
    public boolean deleteExpense(int id) throws SQLException, ClassNotFoundException {
        return expensesDAO.delete(id);
    }

    @Override
    public List<ExpensesDTO> getAllExpenses() throws SQLException, ClassNotFoundException {
        return expensesDAO.getAll();
    }

    @Override
    public ExpensesDTO getExpense(int id) throws SQLException, ClassNotFoundException {
        return expensesDAO.get(id);
    }

    @Override
    public String getEmployeeName(int employeeId) throws SQLException, ClassNotFoundException {
        return expensesDAO.getEmployeeName(employeeId);
    }
}