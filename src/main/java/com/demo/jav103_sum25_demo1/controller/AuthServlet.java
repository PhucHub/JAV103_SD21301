package com.demo.jav103_sum25_demo1.controller;

import com.demo.jav103_sum25_demo1.model.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@WebServlet(name = "AuthServlet", value = "/auth")
public class AuthServlet extends HttpServlet {
    // Giả lập Database bằng static list
    private static List<User> users = new ArrayList<>();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");
        if ("register".equals(action)) {
            request.getRequestDispatcher("/views/register.jsp").forward(request, response);
        } else {
            request.getRequestDispatcher("/views/login.jsp").forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");
        String user = request.getParameter("username");
        String pass = request.getParameter("password");

        if ("register".equals(action)) {
            users.add(new User(user, pass));
            request.setAttribute("message", "Đăng ký thành công! Mời bạn đăng nhập.");
            request.getRequestDispatcher("/views/login.jsp").forward(request, response);
        }
        else if ("login".equals(action)) {
            boolean isFound = users.stream()
                    .anyMatch(u -> u.getUsername().equals(user) && u.getPassword().equals(pass));

            if (isFound) {
                request.setAttribute("user", user);
                // Bạn có thể tạo thêm file welcome.jsp để hiển thị khi thành công
                response.getWriter().println("<h1>Chao mung " + user + " da dang nhap thanh cong!</h1>");
            } else {
                request.setAttribute("error", "Sai tài khoản hoặc mật khẩu!");
                request.getRequestDispatcher("/views/login.jsp").forward(request, response);
            }
        }
    }
}