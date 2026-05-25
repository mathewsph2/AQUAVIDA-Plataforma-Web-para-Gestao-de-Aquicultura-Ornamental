package br.com.matheus.dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import java.util.ArrayList;

public abstract class IDAOGenerics<C, K> {

    private static final EntityManagerFactory emf =
        Persistence.createEntityManagerFactory("AQUAVIDA_PU");

    protected EntityManager getEm() {
        return emf.createEntityManager();
    }

    public abstract C inserir(C obj);
    public abstract C alterar(C obj);
    public abstract C apagar(K id);
    public abstract ArrayList<C> buscarTodos();
    public abstract C buscarId(K id);
}
