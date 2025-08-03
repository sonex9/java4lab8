package com.java4.entity;

// Đây là một POJO đơn giản, không cần @Entity
public class Employee {
    String id;
    String name;
    Boolean gender = false;
    double salary;

    // Thêm constructor mặc định (không có tham số) này
    public Employee() {
        // Có thể để trống hoặc khởi tạo giá trị mặc định nếu cần
    }

    public Employee(String id, String name, Boolean gender, double salary) {
        this.id = id;
        this.name = name;
        this.gender = gender;
        this.salary = salary;
    }

    // Getters
    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Boolean getGender() {
        return gender;
    }

    public double getSalary() {
        return salary;
    }

    // Setters
    public void setId(String id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setGender(Boolean gender) {
        this.gender = gender;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }
}