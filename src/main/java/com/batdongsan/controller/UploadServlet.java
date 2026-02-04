package com.batdongsan.controller;

import com.batdongsan.dao.ListingDAO;
import com.batdongsan.model.Listing;
import com.batdongsan.util.SecurityLogger;
import com.google.gson.Gson;
import org.apache.commons.fileupload.FileItem;
import org.apache.commons.fileupload.disk.DiskFileItemFactory;
import org.apache.commons.fileupload.servlet.ServletFileUpload;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.*;

/**
 * A04, A08: File Upload
 * Demonstrates insecure design and data integrity failures
 */
@WebServlet("/api/upload")
public class UploadServlet extends HttpServlet {

    private ListingDAO listingDAO = new ListingDAO();
    private Gson gson = new Gson();

    // A04: Insecure Design - no size limit in vulnerable mode
    private static final long MAX_FILE_SIZE_SECURE = 5 * 1024 * 1024; // 5MB
    private static final Set<String> ALLOWED_EXTENSIONS = new HashSet<>(Arrays.asList("jpg", "jpeg", "png", "gif"));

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

        // Check if request is multipart
        if (!ServletFileUpload.isMultipartContent(request)) {
            result.put("success", false);
            result.put("message", "Form must be multipart/form-data");
            sendResponse(response, result);
            return;
        }

        try {
            DiskFileItemFactory factory = new DiskFileItemFactory();
            ServletFileUpload upload = new ServletFileUpload(factory);

            String mode = null;
            int listingId = 0;
            FileItem fileItem = null;

            // Parse request
            List<FileItem> items = upload.parseRequest(request);
            for (FileItem item : items) {
                if (item.isFormField()) {
                    if ("mode".equals(item.getFieldName())) {
                        mode = item.getString();
                    } else if ("listingId".equals(item.getFieldName())) {
                        listingId = Integer.parseInt(item.getString());
                    }
                } else {
                    fileItem = item;
                }
            }

            if (fileItem == null) {
                result.put("success", false);
                result.put("message", "No file uploaded");
                sendResponse(response, result);
                return;
            }

            // Check listing ownership
            Listing listing = listingDAO.getListingById(listingId);
            if (listing == null) {
                result.put("success", false);
                result.put("message", "Listing not found");
                sendResponse(response, result);
                return;
            }

            String userRole = (String) session.getAttribute("role");
            if (listing.getOwnerId() != userId && !"ADMIN".equals(userRole)) {
                result.put("success", false);
                result.put("message", "Access denied");
                SecurityLogger.logWarning("Unauthorized upload attempt by user " + userId);
                sendResponse(response, result);
                return;
            }

            if ("vulnerable".equals(mode)) {
                // A04 & A08: VULNERABLE - no validation
                result = uploadVulnerable(fileItem, listingId);
                result.put("mode", "vulnerable");
                result.put("warning", "Using vulnerable upload without validation!");
            } else {
                // SECURE: Proper validation
                result = uploadSecure(fileItem, listingId);
                result.put("mode", "secure");
            }

        } catch (Exception e) {
            SecurityLogger.logError("Upload error", e);
            result.put("success", false);
            result.put("message", "Upload failed: " + e.getMessage());
        }

        sendResponse(response, result);
    }

    /**
     * A04 & A08: VULNERABLE upload
     * - No size limit
     * - No file type validation
     * - No MIME type check
     * - Stores in webroot (security risk)
     */
    private Map<String, Object> uploadVulnerable(FileItem fileItem, int listingId) throws Exception {
        Map<String, Object> result = new HashMap<>();

        String fileName = fileItem.getName();

        // VULNERABLE: No validation at all
        String uploadPath = getServletContext().getRealPath("/") + "uploads";
        File uploadDir = new File(uploadPath);
        if (!uploadDir.exists()) {
            uploadDir.mkdir();
        }

        File file = new File(uploadPath + File.separator + fileName);
        fileItem.write(file);

        String fileUrl = "/uploads/" + fileName;
        listingDAO.updateListingImage(listingId, fileUrl);

        result.put("success", true);
        result.put("message", "File uploaded (vulnerable mode)");
        result.put("url", fileUrl);

        SecurityLogger.logWarning("Vulnerable upload executed for listing: " + listingId);

        return result;
    }

    /**
     * A04 & A08: SECURE upload
     * - Size limit enforced
     * - File extension whitelist
     * - Rename file to prevent path traversal
     * - Store outside webroot (best practice)
     */
    private Map<String, Object> uploadSecure(FileItem fileItem, int listingId) throws Exception {
        Map<String, Object> result = new HashMap<>();

        // Validate size
        long fileSize = fileItem.getSize();
        if (fileSize > MAX_FILE_SIZE_SECURE) {
            result.put("success", false);
            result.put("message", "File size exceeds 5MB limit");
            return result;
        }

        // Validate extension
        String fileName = fileItem.getName();
        String extension = fileName.substring(fileName.lastIndexOf(".") + 1).toLowerCase();

        if (!ALLOWED_EXTENSIONS.contains(extension)) {
            result.put("success", false);
            result.put("message", "Only JPG, PNG, GIF images allowed");
            SecurityLogger.logWarning("Rejected file upload with extension: " + extension);
            return result;
        }

        // Validate MIME type (A08: Data Integrity)
        String contentType = fileItem.getContentType();
        if (!contentType.startsWith("image/")) {
            result.put("success", false);
            result.put("message", "Invalid image file");
            SecurityLogger.logWarning("Rejected file with MIME type: " + contentType);
            return result;
        }

        // Generate secure filename
        String secureFileName = UUID.randomUUID().toString() + "." + extension;

        // Store in safe location (outside webroot in production)
        String uploadPath = getServletContext().getRealPath("/") + "uploads";
        File uploadDir = new File(uploadPath);
        if (!uploadDir.exists()) {
            uploadDir.mkdir();
        }

        File file = new File(uploadPath + File.separator + secureFileName);
        fileItem.write(file);

        String fileUrl = "/uploads/" + secureFileName;
        listingDAO.updateListingImage(listingId, fileUrl);

        result.put("success", true);
        result.put("message", "File uploaded successfully");
        result.put("url", fileUrl);

        SecurityLogger.logInfo("Secure upload completed for listing: " + listingId);

        return result;
    }

    private void sendResponse(HttpServletResponse response, Map<String, Object> result) throws IOException {
        PrintWriter out = response.getWriter();
        out.print(gson.toJson(result));
        out.flush();
    }
}
