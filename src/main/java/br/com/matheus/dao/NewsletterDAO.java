package br.com.matheus.dao;

import br.com.matheus.model.Newsletter;
import jakarta.persistence.EntityManager;

import java.util.ArrayList;
import java.util.List;

public class NewsletterDAO extends IDAOGenerics<Newsletter, String> {

    @Override
    public Newsletter inserir(Newsletter obj) {
        EntityManager em = getEm();
        try {
            em.getTransaction().begin();
            em.persist(obj);
            em.getTransaction().commit();
            return obj;
        } catch (Exception e) {
            // Email duplicado — PK violation — ignora silenciosamente
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            return null;
        } finally {
            em.close();
        }
    }

    @Override
    public Newsletter alterar(Newsletter obj) {
        EntityManager em = getEm();
        try {
            em.getTransaction().begin();
            Newsletter atualizado = em.merge(obj);
            em.getTransaction().commit();
            return atualizado;
        } finally {
            em.close();
        }
    }

    @Override
    public Newsletter apagar(String email) {
        EntityManager em = getEm();
        try {
            em.getTransaction().begin();
            Newsletter obj = em.find(Newsletter.class, email);
            if (obj != null) em.remove(obj);
            em.getTransaction().commit();
            return obj;
        } finally {
            em.close();
        }
    }

    @Override
    public ArrayList<Newsletter> buscarTodos() {
        EntityManager em = getEm();
        try {
            List<Newsletter> lista = em
                .createQuery(
                    "SELECT n FROM Newsletter n ORDER BY n.dataHoraCadastro DESC",
                    Newsletter.class)
                .getResultList();
            return new ArrayList<>(lista);
        } finally {
            em.close();
        }
    }

    @Override
    public Newsletter buscarId(String email) {
        EntityManager em = getEm();
        try {
            return em.find(Newsletter.class, email);
        } finally {
            em.close();
        }
    }

    public boolean emailJaCadastrado(String email) {
        return buscarId(email) != null;
    }
}