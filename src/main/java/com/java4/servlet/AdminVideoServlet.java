package com.java4.servlet;

import com.java4.dao.VideoDAO;
import com.java4.dao.VideoDAOImpl;
import com.java4.entity.Video;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.commons.beanutils.BeanUtils;
import java.io.IOException;
import java.util.List;

@WebServlet({"/admin/videos", "/admin/videos/edit/*", "/admin/videos/create",
        "/admin/videos/update", "/admin/videos/delete", "/admin/videos/reset"})
public class AdminVideoServlet extends HttpServlet {
    private VideoDAO videoDAO = new VideoDAOImpl();

    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String uri = req.getRequestURI();
        Video video = new Video();
        try {
            if (uri.contains("edit")) {
                String id = uri.substring(uri.lastIndexOf("/") + 1);
                video = videoDAO.findById(id);
            } else if (uri.contains("create")) {
                BeanUtils.populate(video, req.getParameterMap());
                videoDAO.create(video);
                req.setAttribute("message", "Video created!");
            } else if (uri.contains("update")) {
                BeanUtils.populate(video, req.getParameterMap());
                videoDAO.update(video);
                req.setAttribute("message", "Video updated!");
            } else if (uri.contains("delete")) {
                String id = req.getParameter("id");
                videoDAO.deleteById(id);
                req.setAttribute("message", "Video deleted!");
            }
            if(uri.contains("create") || uri.contains("delete") || uri.contains("reset")){
                video = new Video();
            }
        } catch (Exception e) {
            req.setAttribute("message", "Error: " + e.getMessage());
        }
        List<Video> videos = videoDAO.findAll();
        req.setAttribute("form", video);
        req.setAttribute("videos", videos);
        req.getRequestDispatcher("/pages/admin-videos.jsp").forward(req, resp);
    }
}