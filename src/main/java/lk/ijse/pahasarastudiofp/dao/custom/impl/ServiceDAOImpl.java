package lk.ijse.pahasarastudiofp.dao.custom.impl;

import lk.ijse.pahasarastudiofp.dao.SuperDAO;
import lk.ijse.pahasarastudiofp.dao.custom.ServiceDAO;
import lk.ijse.pahasarastudiofp.db.DBConnection;
import lk.ijse.pahasarastudiofp.dto.ServiceDTO;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ServiceDAOImpl implements ServiceDAO, SuperDAO {

    @Override
    public List<Integer> getServiceIds() throws SQLException, ClassNotFoundException {
        String sql = "SELECT service_id FROM service";
        try (Connection connection = DBConnection.getInstance().getConnection();
             PreparedStatement pstm = connection.prepareStatement(sql);
             ResultSet rs = pstm.executeQuery()) {

            List<Integer> ids = new ArrayList<>();
            while (rs.next()) {
                ids.add(rs.getInt("service_id"));
            }
            return ids;
        }
    }

    @Override
    public String getServiceName(int serviceId) throws SQLException, ClassNotFoundException {
        String sql = "SELECT name FROM service WHERE service_id = ?";
        try (Connection connection = DBConnection.getInstance().getConnection();
             PreparedStatement pstm = connection.prepareStatement(sql)) {
            pstm.setInt(1, serviceId);
            try (ResultSet rs = pstm.executeQuery()) {
                if (rs.next()) {
                    return rs.getString("name");
                }
            }
        }
        return null;
    }

    @Override
    public boolean save(ServiceDTO dto) throws SQLException, ClassNotFoundException {
        String sql = "INSERT INTO service (package_id, name, price) VALUES (?, ?, ?)";
        try (Connection connection = DBConnection.getInstance().getConnection();
             PreparedStatement pstm = connection.prepareStatement(sql)) {
            pstm.setInt(1, dto.getPackageId());
            pstm.setString(2, dto.getName());
            pstm.setDouble(3, dto.getPrice());
            return pstm.executeUpdate() > 0;
        }
    }

    @Override
    public boolean update(ServiceDTO dto) throws SQLException, ClassNotFoundException {
        String sql = "UPDATE service SET package_id=?, name=?, price=? WHERE service_id=?";
        try (Connection connection = DBConnection.getInstance().getConnection();
             PreparedStatement pstm = connection.prepareStatement(sql)) {
            pstm.setInt(1, dto.getPackageId());
            pstm.setString(2, dto.getName());
            pstm.setDouble(3, dto.getPrice());
            pstm.setInt(4, dto.getServiceId());
            return pstm.executeUpdate() > 0;
        }
    }

    @Override
    public boolean delete(Integer id) throws SQLException, ClassNotFoundException {
        String sql = "DELETE FROM service WHERE service_id=?";
        try (Connection connection = DBConnection.getInstance().getConnection();
             PreparedStatement pstm = connection.prepareStatement(sql)) {
            pstm.setInt(1, id);
            return pstm.executeUpdate() > 0;
        }
    }

    @Override
    public ServiceDTO get(Integer id) throws SQLException, ClassNotFoundException {
        String sql = "SELECT * FROM service WHERE service_id=?";
        try (Connection connection = DBConnection.getInstance().getConnection();
             PreparedStatement pstm = connection.prepareStatement(sql)) {
            pstm.setInt(1, id);
            try (ResultSet rs = pstm.executeQuery()) {
                if (rs.next()) {
                    return new ServiceDTO(
                            rs.getInt("service_id"),
                            rs.getInt("package_id"),
                            rs.getString("name"),
                            rs.getDouble("price")
                    );
                }
            }
        }
        return null;
    }

    @Override
    public List<ServiceDTO> getAll() throws SQLException, ClassNotFoundException {
        String sql = "SELECT * FROM service";
        try (Connection connection = DBConnection.getInstance().getConnection();
             PreparedStatement pstm = connection.prepareStatement(sql);
             ResultSet rs = pstm.executeQuery()) {

            List<ServiceDTO> list = new ArrayList<>();
            while (rs.next()) {
                list.add(new ServiceDTO(
                        rs.getInt("service_id"),
                        rs.getInt("package_id"),
                        rs.getString("name"),
                        rs.getDouble("price")
                ));
            }
            return list;
        }
    }
}
