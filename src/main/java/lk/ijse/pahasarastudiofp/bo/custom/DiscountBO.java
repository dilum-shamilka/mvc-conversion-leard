package lk.ijse.pahasarastudiofp.bo.custom;

import lk.ijse.pahasarastudiofp.dto.DiscountDTO;

import java.sql.SQLException;
import java.util.List;

public interface DiscountBO {
    boolean saveDiscount(DiscountDTO dto) throws SQLException, ClassNotFoundException;
    boolean updateDiscount(DiscountDTO dto) throws SQLException, ClassNotFoundException;
    boolean deleteDiscount(int id) throws SQLException, ClassNotFoundException;
    DiscountDTO getDiscount(int id) throws SQLException, ClassNotFoundException;
    List<DiscountDTO> getAllDiscounts() throws SQLException, ClassNotFoundException;
}