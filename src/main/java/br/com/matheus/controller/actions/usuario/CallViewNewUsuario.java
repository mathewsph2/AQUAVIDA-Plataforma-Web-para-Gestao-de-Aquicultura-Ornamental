package br.com.matheus.controller.actions.usuario;

import br.com.matheus.controller.actions.ActionsCommander;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

public class CallViewNewUsuario implements ActionsCommander {
    @Override
    public void execute(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.getRequestDispatcher("/WEB-INF/views/usuarios/cadastrarUsuario.jsp").forward(req, resp);
    }
}