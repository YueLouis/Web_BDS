package com.batdongsan.controller;

import com.batdongsan.dao.ListingDAO;
import com.batdongsan.model.Listing;
import com.batdongsan.util.SecurityLogger;
import com.google.gson.Gson;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * A01, A03: Listing CRUD operations
 * Demonstrates access control and SQL injection
 */
@WebServlet("/api/listings/*")
public class ListingServlet extends HttpServlet {

    private ListingDAO listingDAO = new ListingDAO();
    private Gson gson = new Gson();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        String pathInfo = request.getPathInfo();
        Map<String, Object> result = new HashMap<>();

        // Search listings
        if (pathInfo == null || pathInfo.equals("/") || pathInfo.equals("/search")) {
            String keyword = request.getParameter("keyword");
            String mode = request.getParameter("mode"); // "vulnerable" or "secure"

            if (keyword == null || keyword.isEmpty()) {
                result.put("success", false);
                result.put("message", "Keyword required");
            } else {
                List<Listing> listings;

                if ("vulnerable".equals(mode)) {
                    // A03: SQL Injection vulnerability
                    // Try: keyword = ' OR '1'='1
                    listings = listingDAO.searchVulnerable(keyword);
                    result.put("mode", "vulnerable");
                    result.put("warning", "Using vulnerable SQL injection method!");
                } else {
                    // SECURE: Parameterized query
                    listings = listingDAO.searchSecure(keyword);
                    result.put("mode", "secure");
                }

                result.put("success", true);
                result.put("listings", listings);
            }
        } else {
            // Get specific listing by ID
            try {
                int id = Integer.parseInt(pathInfo.substring(1));
                Listing listing = listingDAO.getListingById(id);

                if (listing != null) {
                    result.put("success", true);
                    result.put("listing", listing);
                } else {
                    result.put("success", false);
                    result.put("message", "Listing not found");
                }
            } catch (NumberFormatException e) {
                result.put("success", false);
                result.put("message", "Invalid listing ID");
            }
        }

        sendResponse(response, result);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        HttpSession session = request.getSession(false);
        Map<String, Object> result = new HashMap<>();

        // Check authentication
        if (session == null || session.getAttribute("userId") == null) {
            result.put("success", false);
            result.put("message", "Authentication required");
            sendResponse(response, result);
            return;
        }

        int userId = (Integer) session.getAttribute("userId");

        // Create new listing
        String title = request.getParameter("title");
        String description = request.getParameter("description");
        String priceStr = request.getParameter("price");
        String location = request.getParameter("location");

        if (title == null || description == null || priceStr == null || location == null) {
            result.put("success", false);
            result.put("message", "All fields required");
            sendResponse(response, result);
            return;
        }

        try {
            double price = Double.parseDouble(priceStr);

            Listing listing = new Listing();
            listing.setTitle(title);
            listing.setDescription(description);
            listing.setPrice(price);
            listing.setLocation(location);
            listing.setOwnerId(userId);

            boolean created = listingDAO.createListing(listing);

            if (created) {
                result.put("success", true);
                result.put("message", "Listing created successfully");
            } else {
                result.put("success", false);
                result.put("message", "Failed to create listing");
            }
        } catch (NumberFormatException e) {
            result.put("success", false);
            result.put("message", "Invalid price format");
        }

        sendResponse(response, result);
    }

    @Override
    protected void doDelete(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        HttpSession session = request.getSession(false);
        Map<String, Object> result = new HashMap<>();

        // Check authentication
        if (session == null || session.getAttribute("userId") == null) {
            result.put("success", false);
            result.put("message", "Authentication required");
            sendResponse(response, result);
            return;
        }

        int userId = (Integer) session.getAttribute("userId");
        String userRole = (String) session.getAttribute("role");
        String mode = request.getParameter("mode"); // "vulnerable" or "secure"

        String pathInfo = request.getPathInfo();
        if (pathInfo == null || pathInfo.equals("/")) {
            result.put("success", false);
            result.put("message", "Listing ID required");
            sendResponse(response, result);
            return;
        }

        try {
            int listingId = Integer.parseInt(pathInfo.substring(1));
            boolean deleted;

            if ("vulnerable".equals(mode)) {
                // A01: Broken Access Control - no ownership check
                deleted = listingDAO.deleteVulnerable(listingId);
                result.put("mode", "vulnerable");
                result.put("warning", "Using vulnerable method without access control!");
            } else {
                // SECURE: Check ownership before delete
                deleted = listingDAO.deleteSecure(listingId, userId, userRole);
                result.put("mode", "secure");
            }

            if (deleted) {
                result.put("success", true);
                result.put("message", "Listing deleted");
            } else {
                result.put("success", false);
                result.put("message", "Failed to delete listing or access denied");
            }
        } catch (NumberFormatException e) {
            result.put("success", false);
            result.put("message", "Invalid listing ID");
        }

        sendResponse(response, result);
    }

    private void sendResponse(HttpServletResponse response, Map<String, Object> result) throws IOException {
        PrintWriter out = response.getWriter();
        out.print(gson.toJson(result));
        out.flush();
    }
}
