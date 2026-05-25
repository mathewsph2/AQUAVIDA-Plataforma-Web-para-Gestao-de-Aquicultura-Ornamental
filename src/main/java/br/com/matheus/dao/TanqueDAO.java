package br.com.matheus.dao;

import br.com.matheus.model.Tanque;
import jakarta.persistence.EntityManager;
import java.util.ArrayList;
import java.util.List;

public class TanqueDAO extends IDAOGenerics<Tanque, Integer> {

    @Override
    public Tanque inserir(Tanque obj) {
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
    public Tanque alterar(Tanque obj) {
        EntityManager em = getEm();
        try {
            em.getTransaction().begin();
            Tanque atualizado = em.merge(obj);
            em.getTransaction().commit();
            return atualizado;
        } finally {
            em.close();
        }
    }

    @Override
    public Tanque apagar(Integer id) {
        EntityManager em = getEm();
        try {
            em.getTransaction().begin();
            Tanque obj = em.find(Tanque.class, id);
            if (obj != null) em.remove(obj);
            em.getTransaction().commit();
            return obj;
        } finally {
            em.close();
        }
    }

    @Override
    public ArrayList<Tanque> buscarTodos() {
        EntityManager em = getEm();
        try {
            List<Tanque> lista = em
                .createQuery("SELECT t FROM Tanque t ORDER BY t.nome", Tanque.class)
                .getResultList();
            return new ArrayList<>(lista);
        } finally {
            em.close();
        }
    }

    @Override
    public Tanque buscarId(Integer id) {
        EntityManager em = getEm();
        try {
            return em.find(Tanque.class, id);
        } finally {
            em.close();
        }
    }

    public ArrayList<Tanque> buscarPorNome(String nome) {
        EntityManager em = getEm();
        try {
            List<Tanque> lista = em
                .createQuery("SELECT t FROM Tanque t WHERE lower(t.nome) LIKE lower(:nome) ORDER BY t.nome", Tanque.class)
                .setParameter("nome", "%" + nome + "%")
                .getResultList();
            return new ArrayList<>(lista);
        } finally {
            em.close();
        }
    }
}