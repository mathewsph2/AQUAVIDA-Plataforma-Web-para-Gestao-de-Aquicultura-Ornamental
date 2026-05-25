package br.com.matheus.controller.actions.compra;

import br.com.matheus.controller.actions.ActionsCommander;
import br.com.matheus.dao.FornecedorDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

public class CallViewNewCompra implements ActionsCommander {
    @Override
    public void execute(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setAttribute("fornecedores", new FornecedorDAO().buscarTodos());
        req.getRequestDispatcher("/WEB-INF/views/compras/cadastroCompra.jsp").forward(req, resp);
    }
}