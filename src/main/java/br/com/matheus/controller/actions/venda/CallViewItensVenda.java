package br.com.matheus.controller.actions.venda;

import br.com.matheus.controller.actions.ActionsCommander;
import br.com.matheus.dao.ItemVendaDAO;
import br.com.matheus.dao.PeixeDAO;
import br.com.matheus.dao.VendaDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

public class CallViewItensVenda implements ActionsCommander {
    @Override
    public void execute(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        int vendaId = Integer.parseInt(req.getParameter("vendaId"));

        req.setAttribute("venda",  new VendaDAO().buscarId(vendaId));
        req.setAttribute("itens",  new ItemVendaDAO().buscarPorVenda(vendaId));
        req.setAttribute("peixes", new PeixeDAO().buscarTodos());
        // tanques são carregados dinamicamente via /vendas/itens/tanques

        String ver = req.getParameter("ver");
        req.setAttribute("somenteLeitura", ver != null);

        req.getRequestDispatcher("/WEB-INF/views/vendas/itensVenda.jsp").forward(req, resp);
    }
}