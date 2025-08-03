package com.java4.entity;

import jakarta.persistence.*;
import java.util.Date;

@Entity
@Table(name = "Logs")
public class Log {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Tự tăng
    @Column(name = "Id")
    private Integer id;

    @Column(name = "Uri")
    private String uri;

    @Temporal(TemporalType.TIMESTAMP) // Lưu cả ngày và giờ
    @Column(name = "AccessTime")
    private Date accessTime;

    @Column(name = "Username")
    private String username;

    // Constructors
    public Log() {
    }

    public Log(String uri, String username) {
        this.uri = uri;
        this.username = username;
        this.accessTime = new Date(); // Tự động lấy thời gian hiện tại
    }

    // Getters and Setters
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getUri() {
        return uri;
    }

    public void setUri(String uri) {
        this.uri = uri;
    }

    public Date getAccessTime() {
        return accessTime;
    }

    public void setAccessTime(Date accessTime) {
        this.accessTime = accessTime;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }
}