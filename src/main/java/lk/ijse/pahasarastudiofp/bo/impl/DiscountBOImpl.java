package lk.ijse.pahasarastudiofp.bo.impl;

import lk.ijse.pahasarastudiofp.bo.SuperBO;
import lk.ijse.pahasarastudiofp.bo.custom.DiscountBO;
import lk.ijse.pahasarastudiofp.dao.DAOFactory;
import lk.ijse.pahasarastudiofp.dao.custom.DiscountDAO;
import lk.ijse.pahasarastudiofp.dto.DiscountDTO;

import java.sql.SQLException;
import java.util.List;

public class DiscountBOImpl implements DiscountBO, SuperBO {

    private final DiscountDAO discountDAO = (DiscountDAO) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.DISCOUNT);

    @Override
    public boolean saveDiscount(DiscountDTO dto) throws SQLException, ClassNotFoundException {
        return discountDAO.save(dto);
    }

    @Override
    public boolean updateDiscount(DiscountDTO dto) throws SQLException, ClassNotFoundException {
        return discountDAO.update(dto);
    }

    @Override
    public boolean deleteDiscount(int id) throws SQLException, ClassNotFoundException {
        return discountDAO.delete(id);
    }

    @Override
    public DiscountDTO getDiscount(int id) throws SQLException, ClassNotFoundException {
        return discountDAO.get(id);
    }

    @Override
    public List<DiscountDTO> getAllDiscounts() throws SQLException, ClassNotFoundException {
        return discountDAO.getAll();
    }
}
