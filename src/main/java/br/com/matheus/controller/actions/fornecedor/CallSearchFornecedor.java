package br.com.matheus.controller.actions.fornecedor;

import br.com.matheus.controller.actions.ActionsCommander;
import br.com.matheus.dao.FornecedorDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

public class CallSearchFornecedor implements ActionsCommander {
    @Override
    public void execute(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String nome = req.getParameter("cpSearchNome");
        FornecedorDAO dao = new FornecedorDAO();
        if (nome == null || nome.isBlank()) {
            req.setAttribute("fornecedores", dao.buscarTodos());
        } else {
            req.setAttribute("fornecedores", dao.buscarPorNome(nome));
        }
        req.getRequestDispatcher("/WEB-INF/views/fornecedores/listarFornecedores.jsp").forward(req, resp);
    }
}