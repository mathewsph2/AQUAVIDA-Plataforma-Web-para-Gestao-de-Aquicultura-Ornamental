package br.com.matheus.controller.actions.venda;

import br.com.matheus.controller.actions.ActionsCommander;
import br.com.matheus.dao.VendaDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

public class CallViewVenda implements ActionsCommander {
    @Override
    public void execute(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setAttribute("vendas", new VendaDAO().buscarTodos());
        req.getRequestDispatcher("/WEB-INF/views/vendas/listarVendas.jsp").forward(req, resp);
    }
}