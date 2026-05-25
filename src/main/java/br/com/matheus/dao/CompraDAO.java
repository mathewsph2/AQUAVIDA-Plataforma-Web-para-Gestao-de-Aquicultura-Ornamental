package br.com.matheus.dao;

import br.com.matheus.model.Compra;
import jakarta.persistence.EntityManager;
import java.util.ArrayList;
import java.util.List;

public class CompraDAO extends IDAOGenerics<Compra, Integer> {

    @Override
    public Compra inserir(Compra obj) {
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
    public Compra alterar(Compra obj) {
        EntityManager em = getEm();
        try {
            em.getTransaction().begin();
            Compra atualizado = em.merge(obj);
            em.getTransaction().commit();
            return atualizado;
        } finally {
            em.close();
        }
    }

    @Override
    public Compra apagar(Integer id) {
        // Compras não são excluídas — método mantido por contrato da interface
        throw new UnsupportedOperationException("Exclusão de compras não permitida.");
    }

    @Override
    public ArrayList<Compra> buscarTodos() {
        EntityManager em = getEm();
        try {
            List<Compra> lista = em
                .createQuery("SELECT c FROM Compra c ORDER BY c.dataCompra DESC", Compra.class)
                .getResultList();
            return new ArrayList<>(lista);
        } finally {
            em.close();
        }
    }

    @Override
    public Compra buscarId(Integer id) {
        EntityManager em = getEm();
        try {
            return em.find(Compra.class, id);
        } finally {
            em.close();
        }
    }

    public ArrayList<Compra> buscarPorFornecedor(Integer fornecedorId) {
        EntityManager em = getEm();
        try {
            List<Compra> lista = em
                .createQuery("SELECT c FROM Compra c WHERE c.fornecedor.id = :fid ORDER BY c.dataCompra DESC", Compra.class)
                .setParameter("fid", fornecedorId)
                .getResultList();
            return new ArrayList<>(lista);
        } finally {
            em.close();
        }
    }
}