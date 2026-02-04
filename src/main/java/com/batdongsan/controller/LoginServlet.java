package com.batdongsan.controller;

import com.batdongsan.dao.UserDAO;
import com.batdongsan.model.User;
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
import java.util.Map;

/**
 * A02, A03, A07: Login Servlet
 * Demonstrates vulnerable and secure authentication
 */
@WebServlet("/api/login")
public class LoginServlet extends HttpServlet {

    private UserDAO userDAO = new UserDAO();
    private Gson gson = new Gson();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String mode = request.getParameter("mode"); // "vulnerable" or "secure"

        Map<String, Object> result = new HashMap<>();

        if (username == null || password == null) {
            result.put("success", false);
            result.put("message", "Username and password required");
            sendResponse(response, result);
            return;
        }

        User user = null;

        // Demo: Toggle between vulnerable and secure mode
        if ("vulnerable".equals(mode)) {
            // A03: SQL Injection vulnerability
            // Try: username = admin' OR '1'='1' -- &password=anything
            user = userDAO.loginVulnerable(username, password);
            result.put("mode", "vulnerable");
            result.put("warning", "Using vulnerable SQL injection method!");
        } else {
            // SECURE: Parameterized query + BCrypt
            user = userDAO.loginSecure(username, password);
            result.put("mode", "secure");
        }

        if (user != null) {
            // A07: Check if account is locked
            if (user.isLocked()) {
                result.put("success", false);
                result.put("message", "Account locked due to too many failed attempts");
                SecurityLogger.logWarning("Login attempt on locked account: " + username);
            } else {
                HttpSession session = request.getSession();
                session.setAttribute("userId", user.getId());
                session.setAttribute("username", user.getUsername());
                session.setAttribute("role", user.getRole());

                // A05: Session timeout configured in web.xml (30 minutes)

                result.put("success", true);
                result.put("message", "Login successful");
                result.put("user", Map.of(
                    "id", user.getId(),
                    "username", user.getUsername(),
                    "role", user.getRole()
                ));
            }
        } else {
            result.put("success", false);
            result.put("message", "Invalid credentials");
        }

        sendResponse(response, result);
    }

    private void sendResponse(HttpServletResponse response, Map<String, Object> result) throws IOException {
        PrintWriter out = response.getWriter();
        out.print(gson.toJson(result));
        out.flush();
    }
}
