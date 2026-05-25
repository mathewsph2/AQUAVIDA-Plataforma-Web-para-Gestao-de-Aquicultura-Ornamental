package br.com.matheus.controller.actions.usuario;

import br.com.matheus.controller.actions.ActionsCommander;
import br.com.matheus.dao.UsuarioDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

public class CallSearchUsuario implements ActionsCommander {
    @Override
    public void execute(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String nome = req.getParameter("cpSearchNome");
        UsuarioDAO dao = new UsuarioDAO();
        if (nome == null || nome.isBlank()) {
            req.setAttribute("usuarios", dao.buscarTodos());
        } else {
            req.setAttribute("usuarios", dao.buscarPorNome(nome));
        }
        req.getRequestDispatcher("/WEB-INF/views/usuarios/listarUsuarios.jsp").forward(req, resp);
    }
}