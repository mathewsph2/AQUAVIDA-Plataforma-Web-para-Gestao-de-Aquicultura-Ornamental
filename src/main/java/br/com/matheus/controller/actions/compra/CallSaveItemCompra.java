package br.com.matheus.controller.actions.compra;

import br.com.matheus.controller.actions.ActionsCommander;
import br.com.matheus.dao.CompraDAO;
import br.com.matheus.dao.ItemCompraDAO;
import br.com.matheus.dao.PeixeDAO;
import br.com.matheus.dao.TanqueDAO;
import br.com.matheus.model.Compra;
import br.com.matheus.model.ItemCompra;
import br.com.matheus.model.Tanque;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

public class CallSaveItemCompra implements ActionsCommander {
    @Override
    public void execute(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        int compraId    = Integer.parseInt(req.getParameter("compraId"));
        int peixeId     = Integer.parseInt(req.getParameter("peixeId"));
        int tanqueId    = Integer.parseInt(req.getParameter("tanqueId"));
        int quantidade  = Integer.parseInt(req.getParameter("quantidade"));
        double valorUn  = Double.parseDouble(req.getParameter("valorUnitario"));

        TanqueDAO tanqueDAO = new TanqueDAO();
        Tanque tanque = tanqueDAO.buscarId(tanqueId);

        // Cria o item
        ItemCompra item = new ItemCompra();
        item.setCompra(new CompraDAO().buscarId(compraId));
        item.setPeixe(new PeixeDAO().buscarId(peixeId));
        item.setTanque(tanque);
        item.setQuantidade(quantidade);
        item.setValorUnitario(valorUn);
        item.setSubtotal(item.calcSubtotal());
        new ItemCompraDAO().inserir(item);

        // Atualiza ocupação do tanque
        tanque.setOcupacao(tanque.getOcupacao() + quantidade);
        tanqueDAO.alterar(tanque);

        // Atualiza valor total da compra
        CompraDAO compraDAO = new CompraDAO();
        Compra compra = compraDAO.buscarId(compraId);
        compra.setValorTotal(compra.getValorTotal() + item.getSubtotal());
        compraDAO.alterar(compra);

        // Volta para a tela de itens
        resp.sendRedirect("/compras/itens?compraId=" + compraId);
    }
}