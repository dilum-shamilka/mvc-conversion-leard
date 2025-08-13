package lk.ijse.pahasarastudiofp.dao;

import lk.ijse.pahasarastudiofp.db.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * Very small helper to prepare statements and execute common operations.
 * Keeps usage consistent across DAOs.
 */
public class SQLUtil {

    /**
     * Create a PreparedStatement for the given SQL and parameters.
     */
    public static PreparedStatement prepare(String sql, Object... params) throws SQLException, ClassNotFoundException {
        Connection conn = DBConnection.getInstance().getConnection();
        PreparedStatement pst = conn.prepareStatement(sql);
        if (params != null) {
            for (int i = 0; i < params.length; i++) {
                pst.setObject(i + 1, params[i]);
            }
        }
        return pst;
    }

    /**
     * Execute update (INSERT/UPDATE/DELETE). Caller is responsible for closing the PreparedStatement (try-with-resources recommended).
     */
    public static int executeUpdate(String sql, Object... params) throws SQLException, ClassNotFoundException {
        try (PreparedStatement pst = prepare(sql, params)) {
            return pst.executeUpdate();
        }
    }

    /**
     * Execute a query and return ResultSet.
     * NOTE: this does NOT close the PreparedStatement or Connection. Caller must handle closing the ResultSet and PreparedStatement.
     */
    public static ResultSet executeQuery(String sql, Object... params) throws SQLException, ClassNotFoundException {
        PreparedStatement pst = prepare(sql, params);
        return pst.executeQuery(); // caller must close ResultSet and PreparedStatement
    }

    public static String execute(String s, int id, int serviceId) {
        return s;
    }

    public static ResultSet execute(String query) {
        return null;
    }
}
