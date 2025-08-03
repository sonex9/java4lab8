package com.java4.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.commons.beanutils.BeanUtils;
import com.java4.dao.UserDAO;
import com.java4.dao.UserDAOImpl; // Thêm import mới
import com.java4.entity.User;

import java.io.IOException;
import java.util.List;

@WebServlet({"/admin/users", "/admin/users/edit/*", "/admin/users/create",
        "/admin/users/update", "/admin/users/delete", "/admin/users/reset"})
public class UserCRUDServlet extends HttpServlet {
    private UserDAO dao; // THAY ĐỔI: Khai báo theo interface

    @Override
    public void init() throws ServletException {
        dao = new UserDAOImpl(); // THAY ĐỔI: Khởi tạo lớp implementation
    }

    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String uri = req.getRequestURI();
        User user = new User();

        try {
            if (uri.contains("edit")) {
                String id = uri.substring(uri.lastIndexOf("/") + 1);
                user = dao.findById(id); // THAY ĐỔI: Gọi hàm từ DAO
            } else if (uri.contains("create")) {
                BeanUtils.populate(user, req.getParameterMap());
                dao.create(user); // THAY ĐỔI: Gọi hàm từ DAO
                req.setAttribute("message", "User created successfully!");
            } else if (uri.contains("update")) {
                BeanUtils.populate(user, req.getParameterMap());
                dao.update(user); // THAY ĐỔI: Gọi hàm từ DAO
                req.setAttribute("message", "User updated successfully!");
            } else if (uri.contains("delete")) {
                String idToDelete = req.getParameter("id");
                dao.deleteById(idToDelete); // THAY ĐỔI: Gọi hàm từ DAO
                req.setAttribute("message", "User deleted successfully!");
            }

            if (uri.contains("create") || uri.contains("delete") || uri.contains("reset")) {
                user = new User();
            }

        } catch (Exception e) {
            e.printStackTrace();
            req.setAttribute("message", "An error occurred: " + e.getMessage());
        }

        List<User> users = dao.findAll(); // THAY ĐỔI: Gọi hàm từ DAO

        req.setAttribute("form", user);

        req.setAttribute("users", users);

        req.getRequestDispatcher("/pages/user-crud.jsp").forward(req, resp);
    }
}