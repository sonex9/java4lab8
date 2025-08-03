package com.java4.dao;

import com.java4.entity.Video;
import java.util.List;

public interface VideoDAO {
    List<Video> findByKeyword(String keyword);
    void create(Video video);
    void update(Video video);
    void deleteById(String id);
    Video findById(String id);
    List<Video> findAll();
}