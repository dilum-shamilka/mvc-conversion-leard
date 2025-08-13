package lk.ijse.pahasarastudiofp.bo.impl;

import lk.ijse.pahasarastudiofp.bo.custom.EventLocationBO;
import lk.ijse.pahasarastudiofp.dao.DAOFactory;
import lk.ijse.pahasarastudiofp.dao.custom.EventLocationDAO;
import lk.ijse.pahasarastudiofp.dto.EventLocationDTO;

import java.sql.SQLException;
import java.util.List;

public class EventLocationBOImpl implements EventLocationBO {

    private final EventLocationDAO dao = (EventLocationDAO) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.EVENT_LOCATION);

    @Override
    public boolean saveLocation(EventLocationDTO dto) throws SQLException, ClassNotFoundException {
        return dao.save(dto);
    }

    @Override
    public boolean updateLocation(EventLocationDTO dto) throws SQLException, ClassNotFoundException {
        return dao.update(dto);
    }

    @Override
    public boolean deleteLocation(int id) throws SQLException, ClassNotFoundException {
        return dao.delete(id);
    }

    @Override
    public List<EventLocationDTO> getAllLocations() throws SQLException, ClassNotFoundException {
        return dao.getAll();
    }

    @Override
    public EventLocationDTO getLocation(int id) throws SQLException, ClassNotFoundException {
        return dao.get(id);
    }
}