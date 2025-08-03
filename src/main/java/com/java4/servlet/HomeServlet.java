package com.java4.servlet;

import com.java4.dao.VideoDAO;
import com.java4.dao.VideoDAOImpl;
import com.java4.entity.Video;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/home")
public class HomeServlet extends HttpServlet {
    private VideoDAO videoDAO = new VideoDAOImpl();
    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        List<Video> videos = videoDAO.findAll();
        req.setAttribute("videos", videos);
        req.getRequestDispatcher("/pages/home.jsp").forward(req, resp);
    }
}