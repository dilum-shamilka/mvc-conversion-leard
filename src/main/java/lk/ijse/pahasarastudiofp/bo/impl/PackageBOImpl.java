package lk.ijse.pahasarastudiofp.bo.impl;

import lk.ijse.pahasarastudiofp.bo.custom.PackageBO;
import lk.ijse.pahasarastudiofp.dao.DAOFactory;
import lk.ijse.pahasarastudiofp.dao.custom.PackageDAO;
import lk.ijse.pahasarastudiofp.dto.PackageDTO;

import java.sql.SQLException;
import java.util.List;

public class PackageBOImpl implements PackageBO {

    private final PackageDAO packageDAO = (PackageDAO) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.PACKAGE);

    @Override
    public boolean savePackage(PackageDTO dto) throws SQLException, ClassNotFoundException {
        return packageDAO.save(dto);
    }

    @Override
    public boolean updatePackage(PackageDTO dto) throws SQLException, ClassNotFoundException {
        return packageDAO.update(dto);
    }

    @Override
    public boolean deletePackage(int id) throws SQLException, ClassNotFoundException {
        return packageDAO.delete(id);
    }

    @Override
    public List<PackageDTO> getAllPackages() throws SQLException, ClassNotFoundException {
        return packageDAO.getAll();
    }

    @Override
    public PackageDTO getPackage(int id) throws SQLException, ClassNotFoundException {
        return packageDAO.get(id);
    }
}