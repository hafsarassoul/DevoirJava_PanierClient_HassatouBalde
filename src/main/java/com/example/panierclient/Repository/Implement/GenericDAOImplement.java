package com.example.panierclient.Repository.Implement;

import com.example.panierclient.Config.JPAFactory;
import com.example.panierclient.Repository.GenericDAO;

import javax.persistence.EntityManager;
import java.util.List;

public class GenericDAOImplement<T> implements GenericDAO<T> {
    private Class<T> type;

    public GenericDAOImplement(Class<T> type) {
        this.type = type;
    }

    @Override
    public void save(Object entite) {
        EntityManager em = JPAFactory.getManager();
        em.getTransaction().begin();
        em.persist(entite);
        em.getTransaction().commit();
        em.close();
    }

    @Override
    public void update(Object entite) {
        EntityManager em = JPAFactory.getManager();
        em.getTransaction().begin();
        em.merge(entite);
        em.getTransaction().commit();
        em.close();

    }

    @Override
    public void delete(Object entite) {
        EntityManager em = JPAFactory.getManager();
        em.getTransaction().begin();
        em.remove(em.merge(entite));
        em.getTransaction().commit();
        em.close();

    }

    @Override
    public List getAll() {
        EntityManager em = JPAFactory.getManager();
        em.getTransaction().begin();
        List<T> datas = em.createQuery("from"+type.getSimpleName(),type).getResultList();
        return List.of();
    }
}
