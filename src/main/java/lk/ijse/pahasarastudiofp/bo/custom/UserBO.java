package lk.ijse.pahasarastudiofp.bo.custom;

import lk.ijse.pahasarastudiofp.bo.SuperBO;
import lk.ijse.pahasarastudiofp.dto.UserDTO;
import java.sql.SQLException;
import java.util.List;

public interface UserBO extends SuperBO {
    boolean saveUser(UserDTO dto) throws SQLException, ClassNotFoundException;
    boolean updateUser(UserDTO dto) throws SQLException, ClassNotFoundException;
    boolean deleteUser(int id) throws SQLException, ClassNotFoundException;
    UserDTO getUser(int id) throws SQLException, ClassNotFoundException;
    List<UserDTO> getAllUsers() throws SQLException, ClassNotFoundException;
}