package br.com.matheus.dao;

import br.com.matheus.model.ItemVenda;
import br.com.matheus.model.Tanque;
import jakarta.persistence.EntityManager;

import java.util.ArrayList;
import java.util.List;

public class ItemVendaDAO extends IDAOGenerics<ItemVenda, Integer> {

    @Override
    public ItemVenda inserir(ItemVenda obj) {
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
    public ItemVenda alterar(ItemVenda obj) {
        EntityManager em = getEm();
        try {
            em.getTransaction().begin();
            ItemVenda atualizado = em.merge(obj);
            em.getTransaction().commit();
            return atualizado;
        } finally {
            em.close();
        }
    }

    @Override
    public ItemVenda apagar(Integer id) {
        EntityManager em = getEm();
        try {
            em.getTransaction().begin();
            ItemVenda obj = em.find(ItemVenda.class, id);
            if (obj != null) em.remove(obj);
            em.getTransaction().commit();
            return obj;
        } finally {
            em.close();
        }
    }

    @Override
    public ArrayList<ItemVenda> buscarTodos() {
        EntityManager em = getEm();
        try {
            List<ItemVenda> lista = em
                .createQuery("SELECT i FROM ItemVenda i", ItemVenda.class)
                .getResultList();
            return new ArrayList<>(lista);
        } finally {
            em.close();
        }
    }

    @Override
    public ItemVenda buscarId(Integer id) {
        EntityManager em = getEm();
        try {
            return em.find(ItemVenda.class, id);
        } finally {
            em.close();
        }
    }

    public ArrayList<ItemVenda> buscarPorVenda(Integer vendaId) {
        EntityManager em = getEm();
        try {
            List<ItemVenda> lista = em
                .createQuery("SELECT i FROM ItemVenda i WHERE i.venda.id = :vid", ItemVenda.class)
                .setParameter("vid", vendaId)
                .getResultList();
            return new ArrayList<>(lista);
        } finally {
            em.close();
        }
    }

    // Opção B: busca tanques distintos onde aquele peixe foi alocado via ItemCompra
    public ArrayList<Tanque> buscarTanquesPorPeixe(Integer peixeId) {
        EntityManager em = getEm();
        try {
            List<Tanque> lista = em
                .createQuery(
                    "SELECT DISTINCT ic.tanque FROM ItemCompra ic " +
                    "WHERE ic.peixe.id = :peixeId " +
                    "AND ic.tanque.ocupacao > 0 " +
                    "ORDER BY ic.tanque.nome",
                    Tanque.class)
                .setParameter("peixeId", peixeId)
                .getResultList();
            return new ArrayList<>(lista);
        } finally {
            em.close();
        }
    }
}