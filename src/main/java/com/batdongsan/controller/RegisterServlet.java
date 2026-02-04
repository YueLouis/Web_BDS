package com.batdongsan.controller;

import com.google.gson.Gson;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.Map;

/**
 * Servlet xu ly dang ky thong tin
 */
@WebServlet("/api/register")
public class RegisterServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Set response type
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        // Get parameters
        String name = request.getParameter("name");
        String phone = request.getParameter("phone");
        String email = request.getParameter("email");

        // Create response
        Map<String, Object> result = new HashMap<>();

        if (name == null || name.trim().isEmpty() ||
            phone == null || phone.trim().isEmpty()) {
            result.put("success", false);
            result.put("message", "Vui lòng điền đầy đủ thông tin!");
        } else {
            // TODO: Save to database
            result.put("success", true);
            result.put("message", "Đăng ký thành công! Chúng tôi sẽ liên hệ với bạn sớm.");
            result.put("data", Map.of(
                "name", name,
                "phone", phone,
                "email", email != null ? email : ""
            ));
        }

        // Send response
        PrintWriter out = response.getWriter();
        out.print(new Gson().toJson(result));
        out.flush();
    }
}
