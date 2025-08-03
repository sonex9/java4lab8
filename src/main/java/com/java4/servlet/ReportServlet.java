package com.java4.servlet;

import com.java4.dao.FavoriteDAO;
import com.java4.dao.FavoriteDAOImpl;
import com.java4.dao.UserDAO;
import com.java4.dao.UserDAOImpl;
import com.java4.entity.Favorite;
import com.java4.entity.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet({"/reports/favorites-by-user", "/reports/all-favorites"})
public class ReportServlet extends HttpServlet {
    private UserDAO userDAO = new UserDAOImpl();
    private FavoriteDAO favoriteDAO = new FavoriteDAOImpl();

    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String uri = req.getRequestURI();

        if (uri.contains("favorites-by-user")) {
            // Bài 3: Liệt kê video yêu thích của một user
            String userId = "U01"; // Giả sử user có id là U01
            User user = userDAO.findById(userId);
            req.setAttribute("user", user);
            req.getRequestDispatcher("/pages/my-favorites.jsp").forward(req, resp);
        } else if (uri.contains("all-favorites")) {
            // Bài 4: Liệt kê tất cả các lượt yêu thích
            List<Favorite> favorites = favoriteDAO.findAll();
            req.setAttribute("favorites", favorites);
            req.getRequestDispatcher("/pages/all-favorites.jsp").forward(req, resp);
        }
    }
}