package com.java4.dao;

import com.java4.entity.Log;
import com.java4.util.XJpa;
import jakarta.persistence.EntityManager;

public class LogDAOImpl implements LogDAO {
    @Override
    public void create(Log log) {
        EntityManager em = XJpa.getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(log);
            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw new RuntimeException("Error creating log", e);
        } finally {
            em.close();
        }
    }
}