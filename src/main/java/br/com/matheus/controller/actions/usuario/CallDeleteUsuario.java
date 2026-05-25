package br.com.matheus.controller.actions.usuario;

import br.com.matheus.controller.actions.ActionsCommander;
import br.com.matheus.dao.UsuarioDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

public class CallDeleteUsuario implements ActionsCommander {
    @Override
    public void execute(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        int id = Integer.parseInt(req.getParameter("id"));
        new UsuarioDAO().apagar(id);
        resp.sendRedirect("/usuarios");
    }
}