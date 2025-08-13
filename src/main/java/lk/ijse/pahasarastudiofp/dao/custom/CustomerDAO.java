package lk.ijse.pahasarastudiofp.dao.custom;

import lk.ijse.pahasarastudiofp.dao.CrudDAO;
import lk.ijse.pahasarastudiofp.dto.CustomerDTO;

import java.sql.SQLException;

public interface CustomerDAO extends CrudDAO<CustomerDTO, Integer> {

    String getCustomerName(int customerId) throws Exception;
}