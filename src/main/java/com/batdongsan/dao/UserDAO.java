package com.batdongsan.dao;

import com.batdongsan.model.User;
import com.batdongsan.util.SecurityLogger;
import org.mindrot.jbcrypt.BCrypt;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * UserDAO - demonstrates A02, A03, A07
 * Contains both VULNERABLE and SECURE methods for demo
 */
public class UserDAO {

    // ==================== VULNERABLE METHODS (FOR DEMO) ====================

    /**
     * A03: SQL Injection - VULNERABLE
     * Login with string concatenation
     */
    public User loginVulnerable(String username, String password) {
        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;

        try {
            conn = DatabaseConnection.getConnection();
            stmt = conn.createStatement();

            // VULNERABLE: SQL Injection
            String sql = "SELECT * FROM users WHERE username='" + username +
                        "' AND password='" + password + "'";
            System.out.println("[VULNERABLE] Executing: " + sql);

            rs = stmt.executeQuery(sql);

            if (rs.next()) {
                User user = new User();
                user.setId(rs.getInt("id"));
                user.setUsername(rs.getString("username"));
                user.setPassword(rs.getString("password"));
                user.setEmail(rs.getString("email"));
                user.setRole(rs.getString("role"));
                return user;
            }
        } catch (SQLException e) {
            // A05: Security Misconfiguration - exposing stacktrace
            e.printStackTrace();
        } finally {
            closeResources(conn, stmt, rs);
        }
        return null;
    }

    /**
     * A02: Cryptographic Failures - VULNERABLE
     * Store password in plain text
     */
    public boolean registerVulnerable(String username, String password, String email, String role) {
        Connection conn = null;
        PreparedStatement pstmt = null;

        try {
            conn = DatabaseConnection.getConnection();
            String sql = "INSERT INTO users (username, password, email, role, login_attempts, locked) VALUES (?, ?, ?, ?, 0, false)";
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, username);
            pstmt.setString(2, password); // VULNERABLE: Plain text password
            pstmt.setString(3, email);
            pstmt.setString(4, role);

            int result = pstmt.executeUpdate();
            return result > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        } finally {
            closeResources(conn, pstmt, null);
        }
    }

    // ==================== SECURE METHODS (FIXED) ====================

    /**
     * A03: SQL Injection - SECURE
     * Login with PreparedStatement
     */
    public User loginSecure(String username, String password) {
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            conn = DatabaseConnection.getConnection();

            // SECURE: Using PreparedStatement
            String sql = "SELECT * FROM users WHERE username = ?";
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, username);

            rs = pstmt.executeQuery();

            if (rs.next()) {
                String storedPassword = rs.getString("password");

                // A02: SECURE - verify BCrypt hash
                if (BCrypt.checkpw(password, storedPassword)) {
                    User user = new User();
                    user.setId(rs.getInt("id"));
                    user.setUsername(rs.getString("username"));
                    user.setEmail(rs.getString("email"));
                    user.setRole(rs.getString("role"));
                    user.setLoginAttempts(rs.getInt("login_attempts"));
                    user.setLocked(rs.getBoolean("locked"));

                    // A09: Security Logging - log successful login
                    SecurityLogger.logInfo("User logged in successfully: " + username);

                    // Reset login attempts on success
                    resetLoginAttempts(user.getId());

                    return user;
                } else {
                    // A07 & A09: Track failed login attempts
                    incrementLoginAttempts(username);
                    SecurityLogger.logWarning("Failed login attempt for user: " + username);
                }
            }
        } catch (SQLException e) {
            SecurityLogger.logError("Login error", e);
        } finally {
            closeResources(conn, pstmt, rs);
        }
        return null;
    }

    /**
     * A02: Cryptographic Failures - SECURE
     * Store password with BCrypt hashing
     */
    public boolean registerSecure(String username, String password, String email, String role) {
        Connection conn = null;
        PreparedStatement pstmt = null;

        try {
            conn = DatabaseConnection.getConnection();

            // A02: SECURE - Hash password with BCrypt
            String hashedPassword = BCrypt.hashpw(password, BCrypt.gensalt(12));

            String sql = "INSERT INTO users (username, password, email, role, login_attempts, locked) VALUES (?, ?, ?, ?, 0, false)";
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, username);
            pstmt.setString(2, hashedPassword);
            pstmt.setString(3, email);
            pstmt.setString(4, role);

            int result = pstmt.executeUpdate();

            // A09: Log user registration
            if (result > 0) {
                SecurityLogger.logInfo("New user registered: " + username);
            }

            return result > 0;
        } catch (SQLException e) {
            SecurityLogger.logError("Registration error", e);
            return false;
        } finally {
            closeResources(conn, pstmt, null);
        }
    }

    /**
     * A07: Authentication Failures - SECURE
     * Increment login attempts and lock account if needed
     */
    private void incrementLoginAttempts(String username) {
        Connection conn = null;
        PreparedStatement pstmt = null;

        try {
            conn = DatabaseConnection.getConnection();
            String sql = "UPDATE users SET login_attempts = login_attempts + 1, " +
                        "locked = CASE WHEN login_attempts >= 4 THEN true ELSE false END " +
                        "WHERE username = ?";
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, username);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            SecurityLogger.logError("Error incrementing login attempts", e);
        } finally {
            closeResources(conn, pstmt, null);
        }
    }

    /**
     * Reset login attempts after successful login
     */
    private void resetLoginAttempts(int userId) {
        Connection conn = null;
        PreparedStatement pstmt = null;

        try {
            conn = DatabaseConnection.getConnection();
            String sql = "UPDATE users SET login_attempts = 0, locked = false WHERE id = ?";
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, userId);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            SecurityLogger.logError("Error resetting login attempts", e);
        } finally {
            closeResources(conn, pstmt, null);
        }
    }

    /**
     * Get user by ID - for access control checks
     */
    public User getUserById(int id) {
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            conn = DatabaseConnection.getConnection();
            String sql = "SELECT * FROM users WHERE id = ?";
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, id);
            rs = pstmt.executeQuery();

            if (rs.next()) {
                User user = new User();
                user.setId(rs.getInt("id"));
                user.setUsername(rs.getString("username"));
                user.setEmail(rs.getString("email"));
                user.setRole(rs.getString("role"));
                return user;
            }
        } catch (SQLException e) {
            SecurityLogger.logError("Error getting user by ID", e);
        } finally {
            closeResources(conn, pstmt, rs);
        }
        return null;
    }

    private void closeResources(Connection conn, Statement stmt, ResultSet rs) {
        try {
            if (rs != null) rs.close();
            if (stmt != null) stmt.close();
            if (conn != null) conn.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
