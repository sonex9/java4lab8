package com.java4.util;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class XJpa {
    private static EntityManagerFactory factory;

    static {
        // Khởi tạo EntityManagerFactory khi lớp được nạp
        factory = Persistence.createEntityManagerFactory("PolyOE");
    }

    // Phương thức tĩnh để cung cấp EntityManager
    public static EntityManager getEntityManager() {
        return factory.createEntityManager();
    }
}