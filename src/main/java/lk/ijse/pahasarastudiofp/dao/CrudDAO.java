package lk.ijse.pahasarastudiofp.dao;

import java.sql.SQLException;
import java.util.List;

public interface CrudDAO<T, ID> {
    boolean save(T dto) throws SQLException, ClassNotFoundException;
    boolean update(T dto) throws SQLException, ClassNotFoundException;
    boolean delete(ID id) throws SQLException, ClassNotFoundException;
    T get(ID id) throws SQLException, ClassNotFoundException;
    List<T> getAll() throws SQLException, ClassNotFoundException;
}
