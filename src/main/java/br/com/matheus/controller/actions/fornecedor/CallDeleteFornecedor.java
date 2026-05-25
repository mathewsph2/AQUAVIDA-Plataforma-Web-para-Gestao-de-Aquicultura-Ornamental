package br.com.matheus.controller.actions.fornecedor;

import br.com.matheus.controller.actions.ActionsCommander;
import br.com.matheus.dao.FornecedorDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

public class CallDeleteFornecedor implements ActionsCommander {
    @Override
    public void execute(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        int id = Integer.parseInt(req.getParameter("id"));
        new FornecedorDAO().apagar(id);
        resp.sendRedirect("/fornecedores");
    }
}