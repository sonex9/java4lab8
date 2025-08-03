package com.java4.util;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.BufferedReader;
import java.io.IOException;
import java.util.Map;

public class RestIO {
    private static final ObjectMapper mapper = new ObjectMapper();

    /**
     * Đọc chuỗi JSON thô từ body của request.
     */
    public static String readJson(HttpServletRequest req) throws IOException {
        req.setCharacterEncoding("utf-8");
        BufferedReader reader = req.getReader();
        StringBuilder buffer = new StringBuilder();
        String line;
        while ((line = reader.readLine()) != null) {
            buffer.append(line);
        }
        reader.close();
        return buffer.toString();
    }

    /**
     * Ghi chuỗi JSON thô vào body của response.
     */
    public static void writeJson(HttpServletResponse resp, String json) throws IOException {
        resp.setCharacterEncoding("utf-8");
        resp.setContentType("application/json");
        resp.getWriter().print(json);
        resp.getWriter().flush();
    }

    /**
     * Đọc chuỗi JSON từ client và chuyển đổi thành đối tượng Java.
     */
    public static <T> T readObject(HttpServletRequest req, Class<T> clazz) throws IOException {
        String json = RestIO.readJson(req);
        return mapper.readValue(json, clazz);
    }

    /**
     * Chuyển đổi đối tượng Java thành chuỗi JSON và gửi về client.
     */
    public static void writeObject(HttpServletResponse resp, Object data) throws IOException {
        String json = mapper.writeValueAsString(data);
        RestIO.writeJson(resp, json);
    }

    /**
     * Gửi một đối tượng JSON rỗng về client.
     */
    public static void writeEmptyObject(HttpServletResponse resp) throws IOException {
        RestIO.writeObject(resp, Map.of());
    }
}