package br.com.matheus.controller.actions.usuario;

import br.com.matheus.controller.actions.ActionsCommander;
import br.com.matheus.dao.UsuarioDAO;
import br.com.matheus.model.Usuario;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

public class CallViewEditUsuario implements ActionsCommander {
    @Override
    public void execute(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        int id = Integer.parseInt(req.getParameter("id"));
        Usuario usuario = new UsuarioDAO().buscarId(id);
        req.setAttribute("usuario", usuario);
        req.getRequestDispatcher("/WEB-INF/views/usuarios/cadastrarUsuario.jsp").forward(req, resp);
    }
}