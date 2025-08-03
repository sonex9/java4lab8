package com.java4.dao;

import com.java4.entity.Report;
import com.java4.util.XJpa;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import java.util.List;

public class ShareDAOImpl implements ShareDAO {

    @Override
    public List<Report> getShareReport() {
        String jpql = "SELECT new com.java4.entity.Report(o.video.title, count(o), min(o.shareDate), max(o.shareDate)) " +
                "FROM Share o GROUP BY o.video.title";
        EntityManager em = XJpa.getEntityManager();
        try {
            TypedQuery<Report> query = em.createQuery(jpql, Report.class);
            return query.getResultList();
        } finally {
            em.close();
        }
    }
}