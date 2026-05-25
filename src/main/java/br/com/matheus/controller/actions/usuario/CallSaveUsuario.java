package br.com.matheus.controller.actions.usuario;

import br.com.matheus.controller.actions.ActionsCommander;
import br.com.matheus.dao.UsuarioDAO;
import br.com.matheus.model.Perfil;
import br.com.matheus.model.Usuario;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

public class CallSaveUsuario implements ActionsCommander {
    @Override
    public void execute(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String idParam = req.getParameter("id");
        UsuarioDAO dao = new UsuarioDAO();
        Usuario usuario;

        if (idParam != null && !idParam.isBlank()) {
            // Edição: busca do banco para preservar a senha hash existente
            usuario = dao.buscarId(Integer.parseInt(idParam));
        } else {
            usuario = new Usuario();
        }

        usuario.setNome(req.getParameter("nome"));
        usuario.setEmail(req.getParameter("email"));
        usuario.setPerfil(Perfil.valueOf(req.getParameter("perfil")));

        // Senha: só atualiza se um novo valor foi informado
        String novaSenha = req.getParameter("senha");
        if (novaSenha != null && !novaSenha.isBlank()) {
            usuario.setSenha(novaSenha); // DAO faz o hash
        }

        if (idParam != null && !idParam.isBlank()) {
            dao.alterar(usuario);
        } else {
            dao.inserir(usuario);
        }

        resp.sendRedirect("/usuarios");
    }
}