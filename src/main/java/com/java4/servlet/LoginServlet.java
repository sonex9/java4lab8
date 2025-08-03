package com.java4.servlet;

import com.java4.dao.UserDAO;
import com.java4.dao.UserDAOImpl;
import com.java4.entity.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    private UserDAO userDAO = new UserDAOImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // Hiển thị trang login.jsp
        req.getRequestDispatcher("/pages/login.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String id = req.getParameter("id");
        String password = req.getParameter("password");

        try {
            User user = userDAO.findById(id);

            // Kiểm tra user tồn tại và mật khẩu chính xác
            if (user != null && user.getPassword().equals(password)) {
                HttpSession session = req.getSession();
                session.setAttribute("user", user); 

                // Kiểm tra xem có URI nào được lưu để quay lại không
                String securityUri = (String) session.getAttribute("security_uri");
                if (securityUri != null && !securityUri.isEmpty()) {
                    session.removeAttribute("security_uri"); // Xóa URI sau khi dùng
                    resp.sendRedirect(securityUri);
                } else {
                    // Nếu không, chuyển hướng về trang chủ mặc định
                    resp.sendRedirect(req.getContextPath() + "/home");
                }
            } else {
                req.setAttribute("message", "Invalid username or password");
                req.getRequestDispatcher("/pages/login.jsp").forward(req, resp);
            }
        } catch (Exception e) {
            req.setAttribute("message", "An error occurred: " + e.getMessage());
            req.getRequestDispatcher("/pages/login.jsp").forward(req, resp);
        }
    }
}