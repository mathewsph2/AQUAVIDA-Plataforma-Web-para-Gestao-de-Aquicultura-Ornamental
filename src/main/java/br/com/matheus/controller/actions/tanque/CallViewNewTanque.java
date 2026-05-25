package br.com.matheus.controller.actions.tanque;

import br.com.matheus.controller.actions.ActionsCommander;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

public class CallViewNewTanque implements ActionsCommander {
    @Override
    public void execute(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        // Sem atributo no request → JSP entra no modo "Cadastrar"
        req.getRequestDispatcher("/WEB-INF/views/tanques/cadastroDeTanques.jsp").forward(req, resp);
    }
}