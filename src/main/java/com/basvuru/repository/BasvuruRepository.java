package com.basvuru.repository;

import com.basvuru.entity.Basvuru;

import javax.persistence.*;
import java.util.List;

public class BasvuruRepository {

    private EntityManagerFactory emf;

    public BasvuruRepository() {
        emf = Persistence.createEntityManagerFactory("basvuruPU");
    }

    private EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public void save(Basvuru basvuru) {
        EntityManager em = getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.persist(basvuru);
            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            e.printStackTrace();
        } finally {
            em.close();
        }
    }

    public List<Basvuru> findAll() {
        EntityManager em = getEntityManager();
        try {
            return em.createQuery("SELECT b FROM Basvuru b", Basvuru.class).getResultList();
        } finally {
            em.close();
        }
    }

    public Basvuru findById(Long id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Basvuru.class, id);
        } finally {
            em.close();
        }
    }

    public void update(Basvuru basvuru) {
        EntityManager em = getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.merge(basvuru);
            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            e.printStackTrace();
        } finally {
            em.close();
        }
    }

    public void delete(Long id) {
        EntityManager em = getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            Basvuru b = em.find(Basvuru.class, id);
            if (b != null) em.remove(b);
            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            e.printStackTrace();
        } finally {
            em.close();
        }
    }

    public void close() {
        if (emf != null) emf.close();
    }
}

