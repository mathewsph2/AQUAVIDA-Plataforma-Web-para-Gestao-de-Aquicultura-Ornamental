package br.com.matheus.controller.actions.cliente;

import br.com.matheus.controller.actions.ActionsCommander;
import br.com.matheus.dao.ClienteDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

public class CallViewCliente implements ActionsCommander {
    @Override
    public void execute(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setAttribute("clientes", new ClienteDAO().buscarTodos());
        req.getRequestDispatcher("/WEB-INF/views/clientes/listarClientes.jsp").forward(req, resp);
    }
}