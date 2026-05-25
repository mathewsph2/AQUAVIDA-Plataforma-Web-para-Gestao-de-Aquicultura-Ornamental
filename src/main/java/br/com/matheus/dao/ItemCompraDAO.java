package br.com.matheus.dao;

import br.com.matheus.model.ItemCompra;
import jakarta.persistence.EntityManager;
import java.util.ArrayList;
import java.util.List;

public class ItemCompraDAO extends IDAOGenerics<ItemCompra, Integer> {

    @Override
    public ItemCompra inserir(ItemCompra obj) {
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
    public ItemCompra alterar(ItemCompra obj) {
        EntityManager em = getEm();
        try {
            em.getTransaction().begin();
            ItemCompra atualizado = em.merge(obj);
            em.getTransaction().commit();
            return atualizado;
        } finally {
            em.close();
        }
    }

    @Override
    public ItemCompra apagar(Integer id) {
        EntityManager em = getEm();
        try {
            em.getTransaction().begin();
            ItemCompra obj = em.find(ItemCompra.class, id);
            if (obj != null) em.remove(obj);
            em.getTransaction().commit();
            return obj;
        } finally {
            em.close();
        }
    }

    @Override
    public ArrayList<ItemCompra> buscarTodos() {
        EntityManager em = getEm();
        try {
            List<ItemCompra> lista = em
                .createQuery("SELECT i FROM ItemCompra i", ItemCompra.class)
                .getResultList();
            return new ArrayList<>(lista);
        } finally {
            em.close();
        }
    }

    @Override
    public ItemCompra buscarId(Integer id) {
        EntityManager em = getEm();
        try {
            return em.find(ItemCompra.class, id);
        } finally {
            em.close();
        }
    }

    public ArrayList<ItemCompra> buscarPorCompra(Integer compraId) {
        EntityManager em = getEm();
        try {
            List<ItemCompra> lista = em
                .createQuery("SELECT i FROM ItemCompra i WHERE i.compra.id = :cid", ItemCompra.class)
                .setParameter("cid", compraId)
                .getResultList();
            return new ArrayList<>(lista);
        } finally {
            em.close();
        }
    }
}