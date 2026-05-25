package br.com.matheus.dao;

import br.com.matheus.model.ParametroAgua;
import jakarta.persistence.EntityManager;
import java.util.ArrayList;
import java.util.List;

public class ParametroAguaDAO extends IDAOGenerics<ParametroAgua, Integer> {

    @Override
    public ParametroAgua inserir(ParametroAgua obj) {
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
    public ParametroAgua alterar(ParametroAgua obj) {
        EntityManager em = getEm();
        try {
            em.getTransaction().begin();
            ParametroAgua atualizado = em.merge(obj);
            em.getTransaction().commit();
            return atualizado;
        } finally {
            em.close();
        }
    }

    @Override
    public ParametroAgua apagar(Integer id) {
        EntityManager em = getEm();
        try {
            em.getTransaction().begin();
            ParametroAgua obj = em.find(ParametroAgua.class, id);
            if (obj != null) em.remove(obj);
            em.getTransaction().commit();
            return obj;
        } finally {
            em.close();
        }
    }

    @Override
    public ArrayList<ParametroAgua> buscarTodos() {
        EntityManager em = getEm();
        try {
            List<ParametroAgua> lista = em
                .createQuery("SELECT p FROM ParametroAgua p ORDER BY p.dataHora DESC", ParametroAgua.class)
                .getResultList();
            return new ArrayList<>(lista);
        } finally {
            em.close();
        }
    }

    @Override
    public ParametroAgua buscarId(Integer id) {
        EntityManager em = getEm();
        try {
            return em.find(ParametroAgua.class, id);
        } finally {
            em.close();
        }
    }

    public ArrayList<ParametroAgua> buscarPorTanque(Integer tanqueId) {
        EntityManager em = getEm();
        try {
            List<ParametroAgua> lista = em
                .createQuery("SELECT p FROM ParametroAgua p WHERE p.tanque.id = :tanqueId ORDER BY p.dataHora DESC", ParametroAgua.class)
                .setParameter("tanqueId", tanqueId)
                .getResultList();
            return new ArrayList<>(lista);
        } finally {
            em.close();
        }
    }
}