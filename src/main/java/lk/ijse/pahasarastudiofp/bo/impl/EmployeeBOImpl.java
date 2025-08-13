package lk.ijse.pahasarastudiofp.bo.impl;


import lk.ijse.pahasarastudiofp.bo.SuperBO;
import lk.ijse.pahasarastudiofp.bo.custom.EmployeeBO;
import lk.ijse.pahasarastudiofp.dao.DAOFactory;
import lk.ijse.pahasarastudiofp.dao.custom.EmployeeDAO; // Corrected import
import lk.ijse.pahasarastudiofp.dto.EmployeeDTO;

import java.sql.SQLException;
import java.util.List;

public class EmployeeBOImpl implements EmployeeBO, SuperBO {

    private final EmployeeDAO employeeDAO;

    public EmployeeBOImpl() {
        // Corrected DAOFactory enum name from DAOType to DAOTypes
        this.employeeDAO = (EmployeeDAO) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.EMPLOYEE);
    }

    @Override
    public boolean saveEmployee(EmployeeDTO dto) throws SQLException, ClassNotFoundException {
        return employeeDAO.save(dto);
    }

    @Override
    public boolean updateEmployee(EmployeeDTO dto) throws SQLException, ClassNotFoundException {
        return employeeDAO.update(dto);
    }

    @Override
    public boolean deleteEmployee(int id) throws SQLException, ClassNotFoundException {
        return employeeDAO.delete(id);
    }

    @Override
    public List<EmployeeDTO> getAllEmployees() throws SQLException, ClassNotFoundException {
        return employeeDAO.getAll();
    }

    @Override
    public EmployeeDTO getEmployee(int id) throws SQLException, ClassNotFoundException {
        return employeeDAO.get(id);
    }

    @Override
    public List<String> getEmployeeIds() throws SQLException, ClassNotFoundException {
        return employeeDAO.getEmployeeIds();
    }

    @Override
    public String getEmployeeName(String employeeId) throws SQLException, ClassNotFoundException {
        return employeeDAO.getEmployeeName(employeeId);
    }
}