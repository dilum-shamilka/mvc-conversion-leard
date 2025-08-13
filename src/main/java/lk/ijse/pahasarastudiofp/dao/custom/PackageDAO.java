package lk.ijse.pahasarastudiofp.dao.custom;

import lk.ijse.pahasarastudiofp.dao.CrudDAO;
import lk.ijse.pahasarastudiofp.dto.PackageDTO;

public interface PackageDAO extends CrudDAO<PackageDTO, Integer> {

    String getPackageName(int packageId) throws Exception;
}