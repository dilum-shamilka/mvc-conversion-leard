package lk.ijse.pahasarastudiofp.bo.custom;

import lk.ijse.pahasarastudiofp.bo.SuperBO;
import lk.ijse.pahasarastudiofp.dto.PackageDTO;

import java.sql.SQLException;
import java.util.List;

public interface PackageBO extends SuperBO {
    boolean savePackage(PackageDTO dto) throws SQLException, ClassNotFoundException;
    boolean updatePackage(PackageDTO dto) throws SQLException, ClassNotFoundException;
    boolean deletePackage(int id) throws SQLException, ClassNotFoundException;
    List<PackageDTO> getAllPackages() throws SQLException, ClassNotFoundException;
    PackageDTO getPackage(int id) throws SQLException, ClassNotFoundException;
}