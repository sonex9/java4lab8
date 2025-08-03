package com.java4.entity;

import jakarta.persistence.*;
import java.util.Date;

@Entity
@Table(name = "Favorite", uniqueConstraints = {
        @UniqueConstraint(columnNames = {"VideoId", "UserId"})
})
public class Favorite {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Id")
    private Long id;

    // Quan hệ nhiều Favorite thuộc 1 User
    @ManyToOne @JoinColumn(name = "UserId")
    private User user;

    public Video getVideo() {
        return video;
    }

    public void setVideo(Video video) {
        this.video = video;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Date getLikeDate() {
        return likeDate;
    }

    public void setLikeDate(Date likeDate) {
        this.likeDate = likeDate;
    }

    // Quan hệ nhiều Favorite thuộc 1 Video
    @ManyToOne @JoinColumn(name = "VideoId")
    private Video video;

    @Temporal(TemporalType.DATE)
    @Column(name = "LikeDate")
    private Date likeDate = new Date();

    // Getters and Setters...
}