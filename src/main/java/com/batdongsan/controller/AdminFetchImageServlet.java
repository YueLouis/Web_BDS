package com.batdongsan.controller;

import com.batdongsan.util.SecurityLogger;
import com.google.gson.Gson;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/**
 * A10: Server-Side Request Forgery (SSRF)
 * Admin can fetch images from URL - demonstrates SSRF vulnerability
 */
@WebServlet("/admin/fetch-image")
public class AdminFetchImageServlet extends HttpServlet {

    private Gson gson = new Gson();

    // Whitelist for secure mode
    private static final Set<String> ALLOWED_DOMAINS = new HashSet<>();
    static {
        ALLOWED_DOMAINS.add("images.unsplash.com");
        ALLOWED_DOMAINS.add("cdn.pixabay.com");
        ALLOWED_DOMAINS.add("www.pexels.com");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        HttpSession session = request.getSession(false);
        Map<String, Object> result = new HashMap<>();

        // Check authentication and admin role
        if (session == null || session.getAttribute("userId") == null) {
            result.put("success", false);
            result.put("message", "Authentication required");
            sendResponse(response, result);
            return;
        }

        String userRole = (String) session.getAttribute("role");
        if (!"ADMIN".equals(userRole)) {
            result.put("success", false);
            result.put("message", "Admin access required");
            SecurityLogger.logWarning("Non-admin tried to access fetch-image: " + session.getAttribute("username"));
            sendResponse(response, result);
            return;
        }

        String imageUrl = request.getParameter("url");
        String mode = request.getParameter("mode"); // "vulnerable" or "secure"

        if (imageUrl == null || imageUrl.isEmpty()) {
            result.put("success", false);
            result.put("message", "URL required");
            sendResponse(response, result);
            return;
        }

        if ("vulnerable".equals(mode)) {
            // A10: SSRF vulnerability
            result = fetchImageVulnerable(imageUrl);
            result.put("mode", "vulnerable");
            result.put("warning", "Using vulnerable SSRF method!");
        } else {
            // SECURE: Domain whitelist + IP blocking
            result = fetchImageSecure(imageUrl);
            result.put("mode", "secure");
        }

        sendResponse(response, result);
    }

    /**
     * A10: SSRF - VULNERABLE
     * Allows fetching from any URL including internal IPs
     * Try: http://127.0.0.1:8080/admin or http://169.254.169.254/latest/meta-data
     */
    private Map<String, Object> fetchImageVulnerable(String imageUrl) {
        Map<String, Object> result = new HashMap<>();

        try {
            // VULNERABLE: No validation
            URL url = new URL(imageUrl);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");
            conn.setConnectTimeout(5000);

            int responseCode = conn.getResponseCode();

            if (responseCode == 200) {
                BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()));
                String inputLine;
                StringBuilder content = new StringBuilder();

                while ((inputLine = in.readLine()) != null) {
                    content.append(inputLine);
                }
                in.close();

                result.put("success", true);
                result.put("message", "Image fetched (vulnerable mode)");
                result.put("contentLength", conn.getContentLength());
                result.put("contentType", conn.getContentType());

                SecurityLogger.logWarning("SSRF vulnerability exploited: " + imageUrl);
            } else {
                result.put("success", false);
                result.put("message", "Failed to fetch image: " + responseCode);
            }

            conn.disconnect();

        } catch (Exception e) {
            result.put("success", false);
            result.put("message", "Error: " + e.getMessage());
            SecurityLogger.logError("SSRF error", e);
        }

        return result;
    }

    /**
     * A10: SSRF - SECURE
     * Validates domain against whitelist and blocks internal IPs
     */
    private Map<String, Object> fetchImageSecure(String imageUrl) {
        Map<String, Object> result = new HashMap<>();

        try {
            URL url = new URL(imageUrl);
            String host = url.getHost();

            // Check protocol
            if (!"http".equals(url.getProtocol()) && !"https".equals(url.getProtocol())) {
                result.put("success", false);
                result.put("message", "Only HTTP/HTTPS allowed");
                SecurityLogger.logWarning("Blocked non-HTTP protocol: " + url.getProtocol());
                return result;
            }

            // Check if domain is in whitelist
            boolean domainAllowed = false;
            for (String allowedDomain : ALLOWED_DOMAINS) {
                if (host.equals(allowedDomain) || host.endsWith("." + allowedDomain)) {
                    domainAllowed = true;
                    break;
                }
            }

            if (!domainAllowed) {
                result.put("success", false);
                result.put("message", "Domain not in whitelist");
                SecurityLogger.logWarning("Blocked non-whitelisted domain: " + host);
                return result;
            }

            // Block internal/private IP ranges
            if (isInternalIP(host)) {
                result.put("success", false);
                result.put("message", "Internal IP addresses are blocked");
                SecurityLogger.logCritical("SSRF attempt blocked - internal IP: " + host);
                return result;
            }

            // Proceed with fetch
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");
            conn.setConnectTimeout(5000);
            conn.setInstanceFollowRedirects(false); // Prevent redirect bypass

            int responseCode = conn.getResponseCode();

            if (responseCode == 200) {
                result.put("success", true);
                result.put("message", "Image fetched successfully");
                result.put("contentLength", conn.getContentLength());
                result.put("contentType", conn.getContentType());

                SecurityLogger.logInfo("Secure image fetch: " + imageUrl);
            } else {
                result.put("success", false);
                result.put("message", "Failed to fetch image: " + responseCode);
            }

            conn.disconnect();

        } catch (Exception e) {
            result.put("success", false);
            result.put("message", "Error: " + e.getMessage());
            SecurityLogger.logError("Secure fetch error", e);
        }

        return result;
    }

    /**
     * Check if host is internal/private IP
     */
    private boolean isInternalIP(String host) {
        // Check for localhost
        if (host.equals("localhost") || host.equals("127.0.0.1") || host.startsWith("127.")) {
            return true;
        }

        // Check for private IP ranges
        if (host.startsWith("10.") ||
            host.startsWith("192.168.") ||
            host.startsWith("172.16.") || host.startsWith("172.17.") ||
            host.startsWith("172.18.") || host.startsWith("172.19.") ||
            host.startsWith("172.20.") || host.startsWith("172.21.") ||
            host.startsWith("172.22.") || host.startsWith("172.23.") ||
            host.startsWith("172.24.") || host.startsWith("172.25.") ||
            host.startsWith("172.26.") || host.startsWith("172.27.") ||
            host.startsWith("172.28.") || host.startsWith("172.29.") ||
            host.startsWith("172.30.") || host.startsWith("172.31.")) {
            return true;
        }

        // Check for link-local
        if (host.startsWith("169.254.")) {
            return true;
        }

        return false;
    }

    private void sendResponse(HttpServletResponse response, Map<String, Object> result) throws IOException {
        PrintWriter out = response.getWriter();
        out.print(gson.toJson(result));
        out.flush();
    }
}
