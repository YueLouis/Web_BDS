package com.batdongsan.controller;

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
 * Logout Servlet
 */
@WebServlet("/api/logout")
public class LogoutServlet extends HttpServlet {

    private Gson gson = new Gson();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        HttpSession session = request.getSession(false);
        Map<String, Object> result = new HashMap<>();

        if (session != null) {
            String username = (String) session.getAttribute("username");
            session.invalidate();

            SecurityLogger.logInfo("User logged out: " + username);

            result.put("success", true);
            result.put("message", "Logged out successfully");
        } else {
            result.put("success", false);
            result.put("message", "No active session");
        }

        PrintWriter out = response.getWriter();
        out.print(gson.toJson(result));
        out.flush();
    }
}
