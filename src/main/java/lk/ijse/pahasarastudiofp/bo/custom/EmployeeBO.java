package lk.ijse.pahasarastudiofp.bo.custom;

import lk.ijse.pahasarastudiofp.dto.EmployeeDTO;

import java.sql.SQLException;
import java.util.List;

public interface EmployeeBO {
    boolean saveEmployee(EmployeeDTO dto) throws SQLException, ClassNotFoundException;
    boolean updateEmployee(EmployeeDTO dto) throws SQLException, ClassNotFoundException;
    boolean deleteEmployee(int id) throws SQLException, ClassNotFoundException;
    List<EmployeeDTO> getAllEmployees() throws SQLException, ClassNotFoundException;
    EmployeeDTO getEmployee(int id) throws SQLException, ClassNotFoundException;
    List<String> getEmployeeIds() throws SQLException, ClassNotFoundException;
    String getEmployeeName(String employeeId) throws SQLException, ClassNotFoundException;
}
