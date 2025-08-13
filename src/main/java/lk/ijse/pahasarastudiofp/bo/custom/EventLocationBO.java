package lk.ijse.pahasarastudiofp.bo.custom;

import lk.ijse.pahasarastudiofp.bo.SuperBO;
import lk.ijse.pahasarastudiofp.dto.EventLocationDTO;
import java.sql.SQLException;
import java.util.List;

public interface EventLocationBO extends SuperBO {
    boolean saveLocation(EventLocationDTO dto) throws SQLException, ClassNotFoundException;
    boolean updateLocation(EventLocationDTO dto) throws SQLException, ClassNotFoundException;
    boolean deleteLocation(int id) throws SQLException, ClassNotFoundException;
    List<EventLocationDTO> getAllLocations() throws SQLException, ClassNotFoundException;
    EventLocationDTO getLocation(int id) throws SQLException, ClassNotFoundException;
}