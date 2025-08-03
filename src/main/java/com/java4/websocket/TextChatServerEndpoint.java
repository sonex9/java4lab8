package com.java4.websocket;

import jakarta.websocket.*;
import jakarta.websocket.server.ServerEndpoint;
import java.io.IOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/**
 * Lớp này đại diện cho một WebSocket server endpoint cho ứng dụng chat.
 * Nó xử lý các kết nối, tin nhắn, và các sự kiện đóng kết nối.
 */
@ServerEndpoint("/text/chat")
public class TextChatServerEndpoint {

    // Duy trì một danh sách thread-safe để lưu các session của client đang kết nối
    private static final Map<String, Session> sessions = Collections.synchronizedMap(new HashMap<>());

    /**
     * Gửi một tin nhắn đến tất cả các client đang kết nối.
     * @param message Tin nhắn cần gửi.
     */
    private void broadcast(String message) {
        // Lặp qua tất cả các session và gửi tin nhắn
        sessions.forEach((id, session) -> {
            try {
                // Gửi tin nhắn văn bản đến client
                session.getBasicRemote().sendText(message);
            } catch (IOException e) {
                e.printStackTrace();
            }
        });
    }

    /**
     * Được gọi khi một client mới kết nối đến server.
     * @param session Session của client vừa kết nối.
     */
    @OnOpen
    public void onOpen(Session session) {
        // Thêm session mới vào danh sách
        sessions.put(session.getId(), session);
        // Gửi thông báo có người mới tham gia đến tất cả mọi người
        this.broadcast("Someone joined the chat!");
    }

    /**
     * Được gọi khi server nhận được tin nhắn từ một client.
     * @param message Tin nhắn từ client.
     * @param session Session của client gửi tin.
     */
    @OnMessage
    public void onMessage(String message, Session session) {
        // Chuyển tiếp tin nhắn nhận được đến tất cả mọi người
        // Thêm ID của người gửi để biết ai đã nhắn
        this.broadcast(session.getId() + ": " + message);
    }

    /**
     * Được gọi khi một client đóng kết nối.
     * @param session Session của client vừa ngắt kết nối.
     */
    @OnClose
    public void onClose(Session session) {
        // Xóa session khỏi danh sách
        sessions.remove(session.getId());
        // Gửi thông báo có người đã rời đi đến những người còn lại
        this.broadcast("Someone left the chat!");
    }

    /**
     * Được gọi khi có lỗi xảy ra trong quá trình kết nối.
     * @param session Session xảy ra lỗi.
     * @param throwable Đối tượng lỗi.
     */
    @OnError
    public void onError(Session session, Throwable throwable) {
        // Cố gắng đóng kết nối nếu có lỗi
        try {
            session.close();
        } catch (IOException e) {
            // Bỏ qua lỗi khi đóng session
        }
        // In lỗi ra console để debug
        throwable.printStackTrace();
    }
}