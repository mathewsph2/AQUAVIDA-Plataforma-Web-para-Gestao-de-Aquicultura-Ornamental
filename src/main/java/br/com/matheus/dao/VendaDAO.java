package br.com.matheus.dao;

import br.com.matheus.model.Venda;
import jakarta.persistence.EntityManager;

import java.util.ArrayList;
import java.util.List;

public class VendaDAO extends IDAOGenerics<Venda, Integer> {

    @Override
    public Venda inserir(Venda obj) {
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
    public Venda alterar(Venda obj) {
        EntityManager em = getEm();
        try {
            em.getTransaction().begin();
            Venda atualizado = em.merge(obj);
            em.getTransaction().commit();
            return atualizado;
        } finally {
            em.close();
        }
    }

    @Override
    public Venda apagar(Integer id) {
        // Vendas não são excluídas — mesmo padrão do CompraDAO
        throw new UnsupportedOperationException("Exclusão de vendas não permitida.");
    }

    @Override
    public ArrayList<Venda> buscarTodos() {
        EntityManager em = getEm();
        try {
            List<Venda> lista = em
                .createQuery("SELECT v FROM Venda v ORDER BY v.dataVenda DESC", Venda.class)
                .getResultList();
            return new ArrayList<>(lista);
        } finally {
            em.close();
        }
    }

    @Override
    public Venda buscarId(Integer id) {
        EntityManager em = getEm();
        try {
            return em.find(Venda.class, id);
        } finally {
            em.close();
        }
    }

    public ArrayList<Venda> buscarPorCliente(Integer clienteId) {
        EntityManager em = getEm();
        try {
            List<Venda> lista = em
                .createQuery("SELECT v FROM Venda v WHERE v.cliente.id = :cid ORDER BY v.dataVenda DESC", Venda.class)
                .setParameter("cid", clienteId)
                .getResultList();
            return new ArrayList<>(lista);
        } finally {
            em.close();
        }
    }
}