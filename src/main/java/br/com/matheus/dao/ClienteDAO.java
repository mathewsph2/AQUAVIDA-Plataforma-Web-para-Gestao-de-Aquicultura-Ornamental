package br.com.matheus.dao;

import br.com.matheus.model.Cliente;
import br.com.matheus.model.DTO.UserLoginDTO;
import br.com.matheus.util.PasswordUtils;
import jakarta.persistence.EntityManager;

import java.util.ArrayList;
import java.util.List;

public class ClienteDAO extends IDAOGenerics<Cliente, Integer> {

    @Override
    public Cliente inserir(Cliente obj) {
        EntityManager em = getEm();
        try {
            em.getTransaction().begin();
            obj.setSenha(PasswordUtils.hashPassword(obj.getSenha()));
            em.persist(obj);
            em.getTransaction().commit();
            return obj;
        } finally {
            em.close();
        }
    }

    @Override
    public Cliente alterar(Cliente obj) {
        EntityManager em = getEm();
        try {
            em.getTransaction().begin();
            // Só re-hash se a senha foi alterada (não é hash já existente)
            if (!obj.getSenha().startsWith("$2")) {
                obj.setSenha(PasswordUtils.hashPassword(obj.getSenha()));
            }
            Cliente atualizado = em.merge(obj);
            em.getTransaction().commit();
            return atualizado;
        } finally {
            em.close();
        }
    }

    @Override
    public Cliente apagar(Integer id) {
        EntityManager em = getEm();
        try {
            em.getTransaction().begin();
            Cliente obj = em.find(Cliente.class, id);
            if (obj != null) em.remove(obj);
            em.getTransaction().commit();
            return obj;
        } finally {
            em.close();
        }
    }

    @Override
    public ArrayList<Cliente> buscarTodos() {
        EntityManager em = getEm();
        try {
            List<Cliente> lista = em
                .createQuery("SELECT c FROM Cliente c ORDER BY c.nome", Cliente.class)
                .getResultList();
            return new ArrayList<>(lista);
        } finally {
            em.close();
        }
    }

    @Override
    public Cliente buscarId(Integer id) {
        EntityManager em = getEm();
        try {
            return em.find(Cliente.class, id);
        } finally {
            em.close();
        }
    }

    public Cliente buscarPorEmail(String email) {
        EntityManager em = getEm();
        try {
            return em
                .createQuery("SELECT c FROM Cliente c WHERE c.email = :email", Cliente.class)
                .setParameter("email", email)
                .getResultStream()
                .findFirst()
                .orElse(null);
        } finally {
            em.close();
        }
    }

    public ArrayList<Cliente> buscarPorNome(String nome) {
        EntityManager em = getEm();
        try {
            List<Cliente> lista = em
                .createQuery("SELECT c FROM Cliente c WHERE lower(c.nome) LIKE lower(:nome) ORDER BY c.nome", Cliente.class)
                .setParameter("nome", "%" + nome + "%")
                .getResultList();
            return new ArrayList<>(lista);
        } finally {
            em.close();
        }
    }

    public Cliente verificaLogin(UserLoginDTO dto) {
        Cliente cliente = buscarPorEmail(dto.getEmail());
        if (cliente != null && PasswordUtils.verifyPassword(dto.getSenha(), cliente.getSenha())) {
            return cliente;
        }
        return null;
    }
}