package br.com.matheus.dao;

import br.com.matheus.model.Peixe;
import jakarta.persistence.EntityManager;
import java.util.ArrayList;
import java.util.List;

public class PeixeDAO extends IDAOGenerics<Peixe, Integer> {

    @Override
    public Peixe inserir(Peixe obj) {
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
    public Peixe alterar(Peixe obj) {
        EntityManager em = getEm();
        try {
            em.getTransaction().begin();
            Peixe atualizado = em.merge(obj);
            em.getTransaction().commit();
            return atualizado;
        } finally {
            em.close();
        }
    }

    @Override
    public Peixe apagar(Integer id) {
        EntityManager em = getEm();
        try {
            em.getTransaction().begin();
            Peixe obj = em.find(Peixe.class, id);
            if (obj != null) em.remove(obj);
            em.getTransaction().commit();
            return obj;
        } finally {
            em.close();
        }
    }

    @Override
    public ArrayList<Peixe> buscarTodos() {
        EntityManager em = getEm();
        try {
            List<Peixe> lista = em
                .createQuery("SELECT p FROM Peixe p ORDER BY p.especie", Peixe.class)
                .getResultList();
            return new ArrayList<>(lista);
        } finally {
            em.close();
        }
    }

    @Override
    public Peixe buscarId(Integer id) {
        EntityManager em = getEm();
        try {
            return em.find(Peixe.class, id);
        } finally {
            em.close();
        }
    }


    // Adicionado para buscar pelo nome 
    public ArrayList<Peixe> buscarPorNome(String nome) {
    String jpql = "FROM Peixe WHERE lower(nome) LIKE lower(:nome) ORDER BY nome";
    List<Peixe> lista = getEm()
        .createQuery(jpql, Peixe.class)
        .setParameter("nome", "%" + nome + "%")
        .getResultList();
    return new ArrayList<>(lista);
}


}
