package lk.ijse.pahasarastudiofp.dao.custom;

import lk.ijse.pahasarastudiofp.dao.CrudDAO;
import lk.ijse.pahasarastudiofp.dto.ExpensesDTO;

import java.sql.SQLException;

public interface ExpensesDAO extends CrudDAO<ExpensesDTO, Integer> {
    String getEmployeeName(int employeeId) throws SQLException, ClassNotFoundException;
}