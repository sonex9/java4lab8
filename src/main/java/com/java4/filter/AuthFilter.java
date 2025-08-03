package com.java4.filter;

import com.java4.entity.User;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

// Áp dụng filter này cho các trang cần bảo vệ
@WebFilter({"/admin/*", "/account/change-password", "/account/edit-profile", "/video/like/*", "/video/share/*"})
public class AuthFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse resp = (HttpServletResponse) response;
        HttpSession session = req.getSession();
        User user = (User) session.getAttribute("user");
        String uri = req.getRequestURI();

        // Kiểm tra trường hợp chưa đăng nhập
        if (user == null) {
            // Lưu lại trang đang yêu cầu để quay lại sau khi đăng nhập thành công
            session.setAttribute("security_uri", uri);
            resp.sendRedirect(req.getContextPath() + "/login");
        }
        // Kiểm tra trường hợp đã đăng nhập nhưng không phải admin mà lại truy cập trang admin
        else if (!user.getAdmin() && uri.contains("/admin/")) {
            session.setAttribute("security_uri", uri);
            resp.sendRedirect(req.getContextPath() + "/login");
        }
        // Cho phép truy cập
        else {
            chain.doFilter(request, response);
        }
    }
}