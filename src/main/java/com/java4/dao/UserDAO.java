package com.java4.dao;

import com.java4.entity.User;
import java.util.List;

public interface UserDAO {
    User findByIdOrEmail(String idOrEmail);
    // Truy vấn tất cả
    List<User> findAll();

    // Truy vấn theo mã
    User findById(String id);

    // Thêm mới
    void create(User user);

    // Cập nhật
    void update(User user);

    // Xóa theo mã
    void deleteById(String id);
}