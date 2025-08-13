package lk.ijse.pahasarastudiofp.bo.custom;

import lk.ijse.pahasarastudiofp.bo.SuperBO;
import lk.ijse.pahasarastudiofp.dto.ServiceDTO;

import java.sql.SQLException;
import java.util.List;

public interface ServiceBO extends SuperBO {

    List<Integer> getServiceIds() throws SQLException, ClassNotFoundException;

    String getServiceName(int serviceId) throws SQLException, ClassNotFoundException;

    boolean saveService(ServiceDTO dto) throws SQLException, ClassNotFoundException;

    boolean updateService(ServiceDTO dto) throws SQLException, ClassNotFoundException;

    boolean deleteService(int id) throws SQLException, ClassNotFoundException;

    ServiceDTO getService(int id) throws SQLException, ClassNotFoundException;

    // This is the method you should call in your controller
    List<ServiceDTO> getAllServices() throws SQLException, ClassNotFoundException;
}
