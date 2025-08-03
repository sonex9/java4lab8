package com.java4.filter;

import com.java4.dao.LogDAO;
import com.java4.dao.LogDAOImpl;
import com.java4.entity.Log;
import com.java4.entity.User;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import java.io.IOException;

@WebFilter("/*") // Áp dụng cho tất cả request
public class AppFilter implements Filter {
    private LogDAO logDAO = new LogDAOImpl();

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        // 1. Set encoding UTF-8
        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");

        // 2. Ghi log
        HttpServletRequest req = (HttpServletRequest) request;
        User user = (User) req.getSession().getAttribute("user");
        String uri = req.getRequestURI();

        // Chỉ ghi log nếu user đã đăng nhập
        if (user != null) {
            Log log = new Log(uri, user.getId());
            logDAO.create(log);
        }

        chain.doFilter(request, response);
    }
}