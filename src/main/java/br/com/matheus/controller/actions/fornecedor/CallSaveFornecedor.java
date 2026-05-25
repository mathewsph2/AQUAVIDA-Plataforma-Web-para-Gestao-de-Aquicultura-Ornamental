package br.com.matheus.controller.actions.fornecedor;

import br.com.matheus.controller.actions.ActionsCommander;
import br.com.matheus.dao.FornecedorDAO;
import br.com.matheus.model.Fornecedor;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

public class CallSaveFornecedor implements ActionsCommander {
    @Override
    public void execute(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String idParam = req.getParameter("id");
        FornecedorDAO dao = new FornecedorDAO();
        Fornecedor fornecedor;

        if (idParam != null && !idParam.isBlank()) {
            fornecedor = dao.buscarId(Integer.parseInt(idParam));
        } else {
            fornecedor = new Fornecedor();
        }

        fornecedor.setNome(req.getParameter("nome"));
        fornecedor.setCnpjCpf(req.getParameter("cnpjCpf"));
        fornecedor.setEmail(req.getParameter("email"));
        fornecedor.setTelefone(req.getParameter("telefone"));
        fornecedor.setEndereco(req.getParameter("endereco"));

        if (idParam != null && !idParam.isBlank()) {
            dao.alterar(fornecedor);
        } else {
            dao.inserir(fornecedor);
        }

        resp.sendRedirect("/fornecedores");
    }
}