package com.batdongsan.dao;

import com.batdongsan.model.Listing;
import com.batdongsan.util.SecurityLogger;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * ListingDAO - demonstrates A01, A03, A09
 * Contains both VULNERABLE and SECURE methods for demo
 */
public class ListingDAO {

    // ==================== VULNERABLE METHODS (FOR DEMO) ====================

    /**
     * A03: SQL Injection - VULNERABLE
     * Search with string concatenation
     */
    public List<Listing> searchVulnerable(String keyword) {
        List<Listing> listings = new ArrayList<>();
        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;

        try {
            conn = DatabaseConnection.getConnection();
            stmt = conn.createStatement();

            // VULNERABLE: SQL Injection
            String sql = "SELECT * FROM listings WHERE title LIKE '%" + keyword + "%' OR location LIKE '%" + keyword + "%'";
            System.out.println("[VULNERABLE] Executing: " + sql);

            rs = stmt.executeQuery(sql);

            while (rs.next()) {
                listings.add(mapResultSetToListing(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            closeResources(conn, stmt, rs);
        }
        return listings;
    }

    /**
     * A01: Broken Access Control - VULNERABLE
     * Delete without checking ownership
     */
    public boolean deleteVulnerable(int listingId) {
        Connection conn = null;
        PreparedStatement pstmt = null;

        try {
            conn = DatabaseConnection.getConnection();

            // VULNERABLE: No access control check
            String sql = "DELETE FROM listings WHERE id = ?";
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, listingId);

            int result = pstmt.executeUpdate();

            // A09: Missing logging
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
     * Search with PreparedStatement
     */
    public List<Listing> searchSecure(String keyword) {
        List<Listing> listings = new ArrayList<>();
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            conn = DatabaseConnection.getConnection();

            // SECURE: Using PreparedStatement
            String sql = "SELECT * FROM listings WHERE (title LIKE ? OR location LIKE ?) AND status = 'ACTIVE'";
            pstmt = conn.prepareStatement(sql);
            String searchPattern = "%" + keyword + "%";
            pstmt.setString(1, searchPattern);
            pstmt.setString(2, searchPattern);

            rs = pstmt.executeQuery();

            while (rs.next()) {
                listings.add(mapResultSetToListing(rs));
            }

            SecurityLogger.logInfo("Search performed for keyword: " + keyword);
        } catch (SQLException e) {
            SecurityLogger.logError("Search error", e);
        } finally {
            closeResources(conn, pstmt, rs);
        }
        return listings;
    }

    /**
     * A01: Broken Access Control - SECURE
     * Delete with ownership check
     */
    public boolean deleteSecure(int listingId, int userId, String userRole) {
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            conn = DatabaseConnection.getConnection();

            // SECURE: Check ownership first
            String checkSql = "SELECT owner_id FROM listings WHERE id = ?";
            pstmt = conn.prepareStatement(checkSql);
            pstmt.setInt(1, listingId);
            rs = pstmt.executeQuery();

            if (rs.next()) {
                int ownerId = rs.getInt("owner_id");

                // A01: Access control check
                if (ownerId != userId && !"ADMIN".equals(userRole)) {
                    SecurityLogger.logWarning("Unauthorized delete attempt by user " + userId + " on listing " + listingId);
                    return false;
                }

                rs.close();
                pstmt.close();

                // Proceed with delete
                String deleteSql = "DELETE FROM listings WHERE id = ?";
                pstmt = conn.prepareStatement(deleteSql);
                pstmt.setInt(1, listingId);
                int result = pstmt.executeUpdate();

                // A09: Security logging
                if (result > 0) {
                    SecurityLogger.logInfo("Listing deleted: " + listingId + " by user: " + userId);
                }

                return result > 0;
            }
        } catch (SQLException e) {
            SecurityLogger.logError("Delete error", e);
        } finally {
            closeResources(conn, pstmt, rs);
        }
        return false;
    }

    /**
     * Create listing
     */
    public boolean createListing(Listing listing) {
        Connection conn = null;
        PreparedStatement pstmt = null;

        try {
            conn = DatabaseConnection.getConnection();
            String sql = "INSERT INTO listings (title, description, price, location, owner_id, status) VALUES (?, ?, ?, ?, ?, 'ACTIVE')";
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, listing.getTitle());
            pstmt.setString(2, listing.getDescription());
            pstmt.setDouble(3, listing.getPrice());
            pstmt.setString(4, listing.getLocation());
            pstmt.setInt(5, listing.getOwnerId());

            int result = pstmt.executeUpdate();

            if (result > 0) {
                SecurityLogger.logInfo("New listing created by user: " + listing.getOwnerId());
            }

            return result > 0;
        } catch (SQLException e) {
            SecurityLogger.logError("Create listing error", e);
            return false;
        } finally {
            closeResources(conn, pstmt, null);
        }
    }

    /**
     * Get listing by ID
     */
    public Listing getListingById(int id) {
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            conn = DatabaseConnection.getConnection();
            String sql = "SELECT * FROM listings WHERE id = ?";
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, id);
            rs = pstmt.executeQuery();

            if (rs.next()) {
                return mapResultSetToListing(rs);
            }
        } catch (SQLException e) {
            SecurityLogger.logError("Get listing error", e);
        } finally {
            closeResources(conn, pstmt, rs);
        }
        return null;
    }

    /**
     * Get all listings for a user
     */
    public List<Listing> getListingsByUserId(int userId) {
        List<Listing> listings = new ArrayList<>();
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            conn = DatabaseConnection.getConnection();
            String sql = "SELECT * FROM listings WHERE owner_id = ? AND status = 'ACTIVE'";
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, userId);
            rs = pstmt.executeQuery();

            while (rs.next()) {
                listings.add(mapResultSetToListing(rs));
            }
        } catch (SQLException e) {
            SecurityLogger.logError("Get listings by user error", e);
        } finally {
            closeResources(conn, pstmt, rs);
        }
        return listings;
    }

    /**
     * Update listing image URL
     */
    public boolean updateListingImage(int listingId, String imageUrl) {
        Connection conn = null;
        PreparedStatement pstmt = null;

        try {
            conn = DatabaseConnection.getConnection();
            String sql = "UPDATE listings SET image_url = ? WHERE id = ?";
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, imageUrl);
            pstmt.setInt(2, listingId);

            int result = pstmt.executeUpdate();

            if (result > 0) {
                SecurityLogger.logInfo("Image updated for listing: " + listingId);
            }

            return result > 0;
        } catch (SQLException e) {
            SecurityLogger.logError("Update image error", e);
            return false;
        } finally {
            closeResources(conn, pstmt, null);
        }
    }

    private Listing mapResultSetToListing(ResultSet rs) throws SQLException {
        Listing listing = new Listing();
        listing.setId(rs.getInt("id"));
        listing.setTitle(rs.getString("title"));
        listing.setDescription(rs.getString("description"));
        listing.setPrice(rs.getDouble("price"));
        listing.setLocation(rs.getString("location"));
        listing.setOwnerId(rs.getInt("owner_id"));
        listing.setImageUrl(rs.getString("image_url"));
        listing.setStatus(rs.getString("status"));
        return listing;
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
