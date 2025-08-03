package com.java4.entity;

// Xóa import jakarta.persistence.Entity và jakarta.persistence.Id
import java.io.Serializable;
import java.util.Date;

public class Report {
    String group; // 3. Đổi từ Serializable thành String để rõ ràng hơn
    Long count;
    Date min;
    Date max;

    public Report(String group, Long count, Date min, Date max) {
        this.group = group;
        this.count = count;
        this.min = min;
        this.max = max;
    }

    // Getters and Setters
    public String getGroup() {
        return group;
    }

    public void setGroup(String group) {
        this.group = group;
    }

    public Long getCount() {
        return count;
    }

    public void setCount(Long count) {
        this.count = count;
    }

    public Date getMin() {
        return min;
    }

    public void setMin(Date min) {
        this.min = min;
    }

    public Date getMax() {
        return max;
    }

    public void setMax(Date max) {
        this.max = max;
    }
}