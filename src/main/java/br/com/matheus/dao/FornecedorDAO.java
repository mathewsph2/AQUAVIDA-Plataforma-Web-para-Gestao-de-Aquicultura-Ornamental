package br.com.matheus.dao;

import br.com.matheus.model.Fornecedor;
import jakarta.persistence.EntityManager;
import java.util.ArrayList;
import java.util.List;

public class FornecedorDAO extends IDAOGenerics<Fornecedor, Integer> {

    @Override
    public Fornecedor inserir(Fornecedor obj) {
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
    public Fornecedor alterar(Fornecedor obj) {
        EntityManager em = getEm();
        try {
            em.getTransaction().begin();
            Fornecedor atualizado = em.merge(obj);
            em.getTransaction().commit();
            return atualizado;
        } finally {
            em.close();
        }
    }

    @Override
    public Fornecedor apagar(Integer id) {
        EntityManager em = getEm();
        try {
            em.getTransaction().begin();
            Fornecedor obj = em.find(Fornecedor.class, id);
            if (obj != null) em.remove(obj);
            em.getTransaction().commit();
            return obj;
        } finally {
            em.close();
        }
    }

    @Override
    public ArrayList<Fornecedor> buscarTodos() {
        EntityManager em = getEm();
        try {
            List<Fornecedor> lista = em
                .createQuery("SELECT f FROM Fornecedor f ORDER BY f.nome", Fornecedor.class)
                .getResultList();
            return new ArrayList<>(lista);
        } finally {
            em.close();
        }
    }

    @Override
    public Fornecedor buscarId(Integer id) {
        EntityManager em = getEm();
        try {
            return em.find(Fornecedor.class, id);
        } finally {
            em.close();
        }
    }

    public Fornecedor buscarPorDocumento(String cnpjCpf) {
        EntityManager em = getEm();
        try {
            return em
                .createQuery("SELECT f FROM Fornecedor f WHERE f.cnpjCpf = :doc", Fornecedor.class)
                .setParameter("doc", cnpjCpf)
                .getResultStream()
                .findFirst()
                .orElse(null);
        } finally {
            em.close();
        }
    }

    public ArrayList<Fornecedor> buscarPorNome(String nome) {
        EntityManager em = getEm();
        try {
            List<Fornecedor> lista = em
                .createQuery("SELECT f FROM Fornecedor f WHERE lower(f.nome) LIKE lower(:nome) ORDER BY f.nome", Fornecedor.class)
                .setParameter("nome", "%" + nome + "%")
                .getResultList();
            return new ArrayList<>(lista);
        } finally {
            em.close();
        }
    }
}