package br.com.matheus.controller.actions.cliente;

import br.com.matheus.controller.actions.ActionsCommander;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

public class CallViewNewCliente implements ActionsCommander {
    @Override
    public void execute(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.getRequestDispatcher("/WEB-INF/views/clientes/cadastrarCliente.jsp").forward(req, resp);
    }
}