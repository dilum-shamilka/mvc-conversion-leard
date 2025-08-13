package lk.ijse.pahasarastudiofp.dao.custom;

import lk.ijse.pahasarastudiofp.dao.CrudDAO;
import lk.ijse.pahasarastudiofp.dto.ServiceDTO;
import java.sql.SQLException;
import java.util.List;

public interface ServiceDAO extends CrudDAO<ServiceDTO, Integer> {
 List<Integer> getServiceIds() throws SQLException, ClassNotFoundException;
 String getServiceName(int serviceId) throws SQLException, ClassNotFoundException;
}
