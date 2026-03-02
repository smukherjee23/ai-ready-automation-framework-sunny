package com.sunny.framework.db;

import java.sql.*;

public final class DbUtils {
    private DbUtils() {}

    public static Connection h2Connection() {
        try {
            return DriverManager.getConnection("jdbc:h2:mem:testdb;DB_CLOSE_DELAY=-1", "sa", "");
        } catch (SQLException e) {
            throw new RuntimeException("Failed to create H2 connection", e);
        }
    }

    public static void execute(Connection c, String sql) {
        try (Statement st = c.createStatement()) {
            st.execute(sql);
        } catch (SQLException e) {
            throw new RuntimeException("SQL failed: " + sql, e);
        }
    }

    public static String scalar(Connection c, String sql) {
        try (Statement st = c.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            if (rs.next()) return rs.getString(1);
            return null;
        } catch (SQLException e) {
            throw new RuntimeException("SQL query failed: " + sql, e);
        }
    }

    public static int count(Connection c, String sql) {
        String v = scalar(c, sql);
        return v == null ? 0 : Integer.parseInt(v);
    }
}
