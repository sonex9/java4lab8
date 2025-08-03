package com.java4.listener;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;
import jakarta.servlet.http.HttpSessionEvent;
import jakarta.servlet.http.HttpSessionListener;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.List;

@WebListener
public class AppListener implements ServletContextListener, HttpSessionListener {

    private final Path visitorLogFile = Paths.get("C:/temp/visitors.log"); // Thay đổi đường dẫn nếu cần

    @Override
    public void contextInitialized(ServletContextEvent sce) {
        // Hàm này chạy khi ứng dụng khởi động
        ServletContext context = sce.getServletContext();
        int visitors = 0;
        try {
            if (Files.exists(visitorLogFile)) {
                List<String> lines = Files.readAllLines(visitorLogFile);
                if (!lines.isEmpty()) {
                    visitors = Integer.parseInt(lines.get(0));
                }
            }
        } catch (IOException | NumberFormatException e) {
            System.err.println("Error reading visitor count: " + e.getMessage());
        }
        context.setAttribute("visitors", visitors);
        System.out.println("Application started. Visitor count loaded: " + visitors);
    }

    @Override
    public void sessionCreated(HttpSessionEvent se) {
        // Hàm này chạy mỗi khi có một khách truy cập mới (tạo session mới)
        ServletContext context = se.getSession().getServletContext();
        Integer visitors = (Integer) context.getAttribute("visitors");
        visitors++;
        context.setAttribute("visitors", visitors);
        System.out.println("New session created. Visitor count: " + visitors);
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        // Hàm này chạy khi ứng dụng dừng
        ServletContext context = sce.getServletContext();
        Integer visitors = (Integer) context.getAttribute("visitors");
        try {
            Files.writeString(visitorLogFile, String.valueOf(visitors), StandardOpenOption.CREATE, StandardOpenOption.WRITE, StandardOpenOption.TRUNCATE_EXISTING);
        } catch (IOException e) {
            System.err.println("Error saving visitor count: " + e.getMessage());
        }
        System.out.println("Application stopped. Visitor count saved: " + visitors);
    }
}