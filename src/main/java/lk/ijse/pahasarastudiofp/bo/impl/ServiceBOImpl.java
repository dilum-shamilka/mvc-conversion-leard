package lk.ijse.pahasarastudiofp.bo.impl;

import lk.ijse.pahasarastudiofp.bo.custom.ServiceBO;
import lk.ijse.pahasarastudiofp.dao.DAOFactory;
import lk.ijse.pahasarastudiofp.dao.custom.ServiceDAO;
import lk.ijse.pahasarastudiofp.dto.ServiceDTO;

import java.sql.SQLException;
import java.util.List;

public class ServiceBOImpl implements ServiceBO {

    private final ServiceDAO serviceDAO = (ServiceDAO) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.SERVICE);

    @Override
    public List<Integer> getServiceIds() throws SQLException, ClassNotFoundException {
        return serviceDAO.getServiceIds();
    }

    @Override
    public String getServiceName(int serviceId) throws SQLException, ClassNotFoundException {
        return serviceDAO.getServiceName(serviceId);
    }

    @Override
    public boolean saveService(ServiceDTO dto) throws SQLException, ClassNotFoundException {
        return serviceDAO.save(dto);
    }

    @Override
    public boolean updateService(ServiceDTO dto) throws SQLException, ClassNotFoundException {
        return serviceDAO.update(dto);
    }

    @Override
    public boolean deleteService(int id) throws SQLException, ClassNotFoundException {
        return serviceDAO.delete(id);
    }

    @Override
    public ServiceDTO getService(int id) throws SQLException, ClassNotFoundException {
        return serviceDAO.get(id);
    }

    @Override
    public List<ServiceDTO> getAllServices() throws SQLException, ClassNotFoundException {
        return serviceDAO.getAll();
    }

}