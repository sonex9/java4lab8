package com.java4.dao;

import com.java4.entity.Favorite;
import java.util.List;

public interface FavoriteDAO {
    void create(Favorite favorite);
    void update(Favorite favorite);
    void deleteById(Long id); // Khóa chính của Favorite là Long
    Favorite findById(Long id);
    List<Favorite> findAll();
}