package br.com.matheus.controller.actions.cliente;

import br.com.matheus.controller.actions.ActionsCommander;
import br.com.matheus.dao.ClienteDAO;
import br.com.matheus.model.Cliente;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

public class CallViewEditCliente implements ActionsCommander {
    @Override
    public void execute(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        int id = Integer.parseInt(req.getParameter("id"));
        Cliente cliente = new ClienteDAO().buscarId(id);
        req.setAttribute("cliente", cliente);
        req.getRequestDispatcher("/WEB-INF/views/clientes/cadastrarCliente.jsp").forward(req, resp);
    }
}