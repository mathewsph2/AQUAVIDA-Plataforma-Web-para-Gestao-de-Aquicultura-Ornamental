package br.com.matheus.controller.actions.fornecedor;

import br.com.matheus.controller.actions.ActionsCommander;
import br.com.matheus.dao.FornecedorDAO;
import br.com.matheus.model.Fornecedor;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

public class CallViewEditFornecedor implements ActionsCommander {
    @Override
    public void execute(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        int id = Integer.parseInt(req.getParameter("id"));
        Fornecedor fornecedor = new FornecedorDAO().buscarId(id);
        req.setAttribute("fornecedor", fornecedor);
        req.getRequestDispatcher("/WEB-INF/views/fornecedores/cadastrarFornecedor.jsp").forward(req, resp);
    }
}