package com.java4.servlet;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.java4.entity.Employee; // Giả sử bạn có entity Employee
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

@WebServlet("/employees/*")
public class EmployeeRestServlet extends HttpServlet {
    private ObjectMapper mapper = new ObjectMapper();
    private Map<String, Employee> map = new HashMap<>(Map.of(
            "NV01", new Employee("NV01", "Nhân viên 01", true, 500),
            "NV02", new Employee("NV02", "Nhân viên 02", false, 1500),
            "NV03", new Employee("NV03", "Nhân viên 03", true, 5000)
    ));

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("application/json");
        resp.setCharacterEncoding("UTF-8");
        String pathInfo = req.getPathInfo();
        if (pathInfo == null || pathInfo.equals("/")) {
            // GET /employees -> Trả về tất cả
            mapper.writeValue(resp.getWriter(), map.values());
        } else {
            // GET /employees/{id} -> Trả về 1
            String id = pathInfo.substring(1);
            Employee employee = map.get(id);
            mapper.writeValue(resp.getWriter(), employee);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("application/json");
        resp.setCharacterEncoding("UTF-8");
        // POST /employees -> Thêm mới
        Employee employee = mapper.readValue(req.getReader(), Employee.class);
        map.put(employee.getId(), employee);
        mapper.writeValue(resp.getWriter(), employee);
    }

    @Override
    protected void doPut(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("application/json");
        resp.setCharacterEncoding("UTF-8");
        // PUT /employees/{id} -> Cập nhật
        String id = req.getPathInfo().substring(1);
        Employee employee = mapper.readValue(req.getReader(), Employee.class);
        map.put(id, employee);
        mapper.writeValue(resp.getWriter(), employee);
    }

    @Override
    protected void doDelete(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("application/json");
        resp.setCharacterEncoding("UTF-8");
        // DELETE /employees/{id} -> Xóa
        String id = req.getPathInfo().substring(1);
        map.remove(id);
        // Trả về một đối tượng rỗng để xác nhận
        mapper.writeValue(resp.getWriter(), Map.of());
    }
}