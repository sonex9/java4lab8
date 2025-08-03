package com.java4.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;
import java.io.File;
import java.io.IOException;

@MultipartConfig // Bắt buộc phải có để xử lý upload
@WebServlet("/api/upload")
public class UploadServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // Tạo thư mục lưu file nếu chưa tồn tại
        File uploadDir = new File(req.getServletContext().getRealPath("/uploads"));
        if (!uploadDir.exists()) {
            uploadDir.mkdirs();
        }

        Part filePart = req.getPart("file"); // "file" là name của input
        String fileName = filePart.getSubmittedFileName();
        filePart.write(uploadDir.getAbsolutePath() + "/" + fileName);

        resp.setContentType("application/json");
        resp.setCharacterEncoding("UTF-8");

        String json = "{"
                + "\"name\": \"" + fileName + "\","
                + "\"type\": \"" + filePart.getContentType() + "\","
                + "\"size\": " + filePart.getSize()
                + "}";

        resp.getWriter().write(json);
    }
}