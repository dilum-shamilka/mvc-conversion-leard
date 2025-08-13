package lk.ijse.pahasarastudiofp.dao.custom.impl;

import lk.ijse.pahasarastudiofp.dao.SuperDAO;
import lk.ijse.pahasarastudiofp.dao.custom.DiscountDAO;
import lk.ijse.pahasarastudiofp.db.DBConnection;
import lk.ijse.pahasarastudiofp.dto.DiscountDTO;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DiscountDAOImpl implements DiscountDAO, SuperDAO {

    @Override
    public boolean save(DiscountDTO dto) throws SQLException, ClassNotFoundException {
        String sql = "INSERT INTO discount(name, percentage, amount) VALUES (?, ?, ?)";
        Connection con = DBConnection.getInstance().getConnection();
        PreparedStatement pst = con.prepareStatement(sql);
        pst.setString(1, dto.getName());
        if (dto.getPercentage() != null) {
            pst.setDouble(2, dto.getPercentage());
        } else {
            pst.setNull(2, Types.DOUBLE);
        }
        if (dto.getAmount() != null) {
            pst.setDouble(3, dto.getAmount());
        } else {
            pst.setNull(3, Types.DOUBLE);
        }
        return pst.executeUpdate() > 0;
    }

    @Override
    public boolean update(DiscountDTO dto) throws SQLException, ClassNotFoundException {
        String sql = "UPDATE discount SET name=?, percentage=?, amount=? WHERE discount_id=?";
        Connection con = DBConnection.getInstance().getConnection();
        PreparedStatement pst = con.prepareStatement(sql);
        pst.setString(1, dto.getName());
        if (dto.getPercentage() != null) {
            pst.setDouble(2, dto.getPercentage());
        } else {
            pst.setNull(2, Types.DOUBLE);
        }
        if (dto.getAmount() != null) {
            pst.setDouble(3, dto.getAmount());
        } else {
            pst.setNull(3, Types.DOUBLE);
        }
        pst.setInt(4, dto.getDiscountId());
        return pst.executeUpdate() > 0;
    }

    @Override
    public boolean delete(Integer id) throws SQLException, ClassNotFoundException {
        String sql = "DELETE FROM discount WHERE discount_id=?";
        Connection con = DBConnection.getInstance().getConnection();
        PreparedStatement pst = con.prepareStatement(sql);
        pst.setInt(1, id);
        return pst.executeUpdate() > 0;
    }

    @Override
    public DiscountDTO get(Integer id) throws SQLException, ClassNotFoundException {
        String sql = "SELECT * FROM discount WHERE discount_id=?";
        Connection con = DBConnection.getInstance().getConnection();
        PreparedStatement pst = con.prepareStatement(sql);
        pst.setInt(1, id);
        ResultSet rs = pst.executeQuery();
        if (rs.next()) {
            return new DiscountDTO(
                    rs.getInt("discount_id"),
                    rs.getString("name"),
                    rs.getObject("percentage", Double.class),
                    rs.getObject("amount", Double.class)
            );
        }
        return null;
    }

    @Override
    public List<DiscountDTO> getAll() throws SQLException, ClassNotFoundException {
        String sql = "SELECT * FROM discount";
        Connection con = DBConnection.getInstance().getConnection();
        ResultSet rs = con.prepareStatement(sql).executeQuery();
        List<DiscountDTO> list = new ArrayList<>();
        while (rs.next()) {
            list.add(new DiscountDTO(
                    rs.getInt("discount_id"),
                    rs.getString("discount_name"),
                    rs.getObject("discount_percentage", Double.class),
                    rs.getObject("discount_amount", Double.class)
            ));
        }
        return list;
    }
}
