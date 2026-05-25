package br.com.matheus.controller.actions.cliente;

import br.com.matheus.controller.actions.ActionsCommander;
import br.com.matheus.dao.ClienteDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

public class CallSearchCliente implements ActionsCommander {
    @Override
    public void execute(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String nome = req.getParameter("cpSearchNome");
        ClienteDAO dao = new ClienteDAO();
        if (nome == null || nome.isBlank()) {
            req.setAttribute("clientes", dao.buscarTodos());
        } else {
            req.setAttribute("clientes", dao.buscarPorNome(nome));
        }
        req.getRequestDispatcher("/WEB-INF/views/clientes/listarClientes.jsp").forward(req, resp);
    }
}