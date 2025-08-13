package lk.ijse.pahasarastudiofp.dao.custom;

import lk.ijse.pahasarastudiofp.dao.CrudDAO;
import lk.ijse.pahasarastudiofp.dto.EmployeeDTO;

import java.sql.SQLException;
import java.util.List;

public interface EmployeeDAO extends CrudDAO<EmployeeDTO, Integer> {
    List<String> getEmployeeIds() throws SQLException, ClassNotFoundException;
    String getEmployeeName(String employeeId) throws SQLException, ClassNotFoundException;
}