package br.com.matheus.controller.actions.parametroagua;

import br.com.matheus.controller.actions.ActionsCommander;
import br.com.matheus.dao.TanqueDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

public class CallViewNewParametro implements ActionsCommander {
    @Override
    public void execute(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        // Carrega tanques para o <select> do formulário
        req.setAttribute("tanques", new TanqueDAO().buscarTodos());
        req.getRequestDispatcher("/WEB-INF/views/parametros/cadastroParametros.jsp").forward(req, resp);
    }
}