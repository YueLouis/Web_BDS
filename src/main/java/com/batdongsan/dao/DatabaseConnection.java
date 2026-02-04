package com.batdongsan.dao;

import com.batdongsan.util.ConfigUtil;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Database connection manager
 * Supports both local (ConfigUtil) and Railway (ENV variables) deployment
 */
public class DatabaseConnection {

    private static final String URL;
    private static final String USERNAME;
    private static final String PASSWORD;

    static {
        // Try Railway ENV variables first
        String railwayUrl = System.getenv("MYSQL_PUBLIC_URL");

        if (railwayUrl != null && railwayUrl.startsWith("mysql://")) {
            // Parse Railway MySQL URL: mysql://user:password@host:port/database
            try {
                railwayUrl = railwayUrl.substring(8); // Remove "mysql://"
                String[] parts = railwayUrl.split("@");
                String[] userPass = parts[0].split(":");
                String[] hostDb = parts[1].split("/");

                USERNAME = userPass[0];
                PASSWORD = userPass[1];
                String hostPort = hostDb[0];
                String database = hostDb[1];

                URL = "jdbc:mysql://" + hostPort + "/" + database +
                      "?useSSL=true&requireSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";

                System.out.println("[DatabaseConnection] Using Railway MySQL: " + hostPort + "/" + database);
            } catch (Exception e) {
                throw new RuntimeException("Failed to parse Railway MySQL URL", e);
            }
        } else {
            // Fall back to local configuration
            URL = ConfigUtil.getDatabaseUrl();
            USERNAME = ConfigUtil.getDatabaseUsername();
            PASSWORD = ConfigUtil.getDatabasePassword();
            System.out.println("[DatabaseConnection] Using local MySQL");
        }

        try {
            // Load MySQL JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("MySQL JDBC Driver not found", e);
        }
    }

    /**
     * Get database connection
     */
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USERNAME, PASSWORD);
    }

    /**
     * Close connection
     */
    public static void closeConnection(Connection connection) {
        if (connection != null) {
            try {
                connection.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    /**
     * Test connection
     */
    public static boolean testConnection() {
        try (Connection conn = getConnection()) {
            return conn != null && !conn.isClosed();
        } catch (SQLException e) {
            System.err.println("Database connection failed: " + e.getMessage());
            return false;
        }
    }
}
