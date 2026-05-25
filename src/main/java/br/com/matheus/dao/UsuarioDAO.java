package br.com.matheus.dao;

import br.com.matheus.model.Usuario;
import br.com.matheus.model.DTO.UserLoginDTO;
import br.com.matheus.util.PasswordUtils;
import jakarta.persistence.EntityManager;

import java.util.ArrayList;
import java.util.List;

public class UsuarioDAO extends IDAOGenerics<Usuario, Integer> {

    @Override
    public Usuario inserir(Usuario obj) {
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
    public Usuario alterar(Usuario obj) {
        EntityManager em = getEm();
        try {
            em.getTransaction().begin();
            // Só re-hash se não for um hash bcrypt já existente
            if (!obj.getSenha().startsWith("$2")) {
                obj.setSenha(PasswordUtils.hashPassword(obj.getSenha()));
            }
            Usuario atualizado = em.merge(obj);
            em.getTransaction().commit();
            return atualizado;
        } finally {
            em.close();
        }
    }

    @Override
    public Usuario apagar(Integer id) {
        EntityManager em = getEm();
        try {
            em.getTransaction().begin();
            Usuario obj = em.find(Usuario.class, id);
            if (obj != null) em.remove(obj);
            em.getTransaction().commit();
            return obj;
        } finally {
            em.close();
        }
    }

    @Override
    public ArrayList<Usuario> buscarTodos() {
        EntityManager em = getEm();
        try {
            List<Usuario> lista = em
                .createQuery("SELECT u FROM Usuario u ORDER BY u.nome", Usuario.class)
                .getResultList();
            return new ArrayList<>(lista);
        } finally {
            em.close();
        }
    }

    @Override
    public Usuario buscarId(Integer id) {
        EntityManager em = getEm();
        try {
            return em.find(Usuario.class, id);
        } finally {
            em.close();
        }
    }

    public Usuario buscarPorEmail(String email) {
        EntityManager em = getEm();
        try {
            return em
                .createQuery("SELECT u FROM Usuario u WHERE u.email = :email", Usuario.class)
                .setParameter("email", email)
                .getResultStream()
                .findFirst()
                .orElse(null);
        } finally {
            em.close();
        }
    }

    public ArrayList<Usuario> buscarPorNome(String nome) {
        EntityManager em = getEm();
        try {
            List<Usuario> lista = em
                .createQuery("SELECT u FROM Usuario u WHERE lower(u.nome) LIKE lower(:nome) ORDER BY u.nome", Usuario.class)
                .setParameter("nome", "%" + nome + "%")
                .getResultList();
            return new ArrayList<>(lista);
        } finally {
            em.close();
        }
    }

    public Usuario verificaLogin(UserLoginDTO dto) {
        Usuario usuario = buscarPorEmail(dto.getEmail());
        if (usuario != null && PasswordUtils.verifyPassword(dto.getSenha(), usuario.getSenha())) {
            return usuario;
        }
        return null;
    }
}