package lk.ijse.pahasarastudiofp.dao.custom.impl;

import lk.ijse.pahasarastudiofp.dao.SuperDAO;
import lk.ijse.pahasarastudiofp.dao.custom.PackageDAO;
import lk.ijse.pahasarastudiofp.db.DBConnection;
import lk.ijse.pahasarastudiofp.dto.PackageDTO;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PackageDAOImpl implements PackageDAO, SuperDAO {

    @Override
    public boolean save(PackageDTO dto) throws SQLException, ClassNotFoundException {
        Connection connection = DBConnection.getInstance().getConnection();
        String sql = "INSERT INTO package (name, description) VALUES (?, ?)";
        PreparedStatement pstm = connection.prepareStatement(sql);
        pstm.setString(1, dto.getName());
        pstm.setString(2, dto.getDescription());
        return pstm.executeUpdate() > 0;
    }

    @Override
    public boolean update(PackageDTO dto) throws SQLException, ClassNotFoundException {
        Connection connection = DBConnection.getInstance().getConnection();
        String sql = "UPDATE package SET name=?, description=? WHERE package_id=?";
        PreparedStatement pstm = connection.prepareStatement(sql);
        pstm.setString(1, dto.getName());
        pstm.setString(2, dto.getDescription());
        pstm.setInt(3, dto.getPackageId());
        return pstm.executeUpdate() > 0;
    }

    @Override
    public boolean delete(Integer id) throws SQLException, ClassNotFoundException {
        Connection connection = DBConnection.getInstance().getConnection();
        String sql = "DELETE FROM package WHERE package_id=?";
        PreparedStatement pstm = connection.prepareStatement(sql);
        pstm.setInt(1, id);
        return pstm.executeUpdate() > 0;
    }

    @Override
    public PackageDTO get(Integer id) throws SQLException, ClassNotFoundException {
        Connection connection = DBConnection.getInstance().getConnection();
        String sql = "SELECT * FROM package WHERE package_id=?";
        PreparedStatement pstm = connection.prepareStatement(sql);
        pstm.setInt(1, id);
        ResultSet rst = pstm.executeQuery();
        if (rst.next()) {
            return new PackageDTO(
                    rst.getInt("package_id"),
                    rst.getString("name"),
                    rst.getString("description")
            );
        }
        return null;
    }

    @Override
    public List<PackageDTO> getAll() throws SQLException, ClassNotFoundException {
        Connection connection = DBConnection.getInstance().getConnection();
        String sql = "SELECT * FROM package";
        PreparedStatement pstm = connection.prepareStatement(sql);
        ResultSet rst = pstm.executeQuery();
        ArrayList<PackageDTO> packages = new ArrayList<>();
        while (rst.next()) {
            packages.add(new PackageDTO(
                    rst.getInt("package_id"),
                    rst.getString("name"),
                    rst.getString("description")
            ));
        }
        return packages;
    }

    @Override
    public String getPackageName(int packageId) throws SQLException, ClassNotFoundException {
        Connection connection = DBConnection.getInstance().getConnection();
        String sql = "SELECT name FROM package WHERE package_id=?";
        PreparedStatement pstm = connection.prepareStatement(sql);
        pstm.setInt(1, packageId);
        ResultSet rst = pstm.executeQuery();
        if (rst.next()) {
            return rst.getString("name");
        }
        return null;
    }
}