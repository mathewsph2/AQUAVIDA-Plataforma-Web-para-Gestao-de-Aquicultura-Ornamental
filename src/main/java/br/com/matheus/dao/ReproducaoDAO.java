package br.com.matheus.dao;

import br.com.matheus.model.Reproducao;
import jakarta.persistence.EntityManager;

import java.util.ArrayList;
import java.util.List;

public class ReproducaoDAO extends IDAOGenerics<Reproducao, Integer> {

    @Override
    public Reproducao inserir(Reproducao obj) {
        EntityManager em = getEm();
        try {
            em.getTransaction().begin();
            em.persist(obj);
            em.getTransaction().commit();
            return obj;
        } finally {
            em.close();
        }
    }

    @Override
    public Reproducao alterar(Reproducao obj) {
        EntityManager em = getEm();
        try {
            em.getTransaction().begin();
            Reproducao atualizado = em.merge(obj);
            em.getTransaction().commit();
            return atualizado;
        } finally {
            em.close();
        }
    }

    @Override
    public Reproducao apagar(Integer id) {
        EntityManager em = getEm();
        try {
            em.getTransaction().begin();
            Reproducao obj = em.find(Reproducao.class, id);
            if (obj != null) em.remove(obj);
            em.getTransaction().commit();
            return obj;
        } finally {
            em.close();
        }
    }

    @Override
    public ArrayList<Reproducao> buscarTodos() {
        EntityManager em = getEm();
        try {
            List<Reproducao> lista = em
                .createQuery(
                    "SELECT r FROM Reproducao r ORDER BY r.dataReproducao DESC",
                    Reproducao.class)
                .getResultList();
            return new ArrayList<>(lista);
        } finally {
            em.close();
        }
    }

    @Override
    public Reproducao buscarId(Integer id) {
        EntityManager em = getEm();
        try {
            return em.find(Reproducao.class, id);
        } finally {
            em.close();
        }
    }

    public ArrayList<Reproducao> buscarPorTanque(Integer tanqueId) {
        EntityManager em = getEm();
        try {
            List<Reproducao> lista = em
                .createQuery(
                    "SELECT r FROM Reproducao r WHERE r.tanque.id = :tid " +
                    "ORDER BY r.dataReproducao DESC", Reproducao.class)
                .setParameter("tid", tanqueId)
                .getResultList();
            return new ArrayList<>(lista);
        } finally {
            em.close();
        }
    }
}