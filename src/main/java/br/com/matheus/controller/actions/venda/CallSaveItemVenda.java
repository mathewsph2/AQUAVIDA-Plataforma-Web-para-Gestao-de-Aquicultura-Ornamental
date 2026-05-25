package br.com.matheus.controller.actions.venda;

import br.com.matheus.controller.actions.ActionsCommander;
import br.com.matheus.dao.ItemVendaDAO;
import br.com.matheus.dao.TanqueDAO;
import br.com.matheus.dao.VendaDAO;
import br.com.matheus.dao.PeixeDAO;
import br.com.matheus.model.ItemVenda;
import br.com.matheus.model.Tanque;
import br.com.matheus.model.Venda;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

public class CallSaveItemVenda implements ActionsCommander {
    @Override
    public void execute(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        int vendaId   = Integer.parseInt(req.getParameter("vendaId"));
        int peixeId   = Integer.parseInt(req.getParameter("peixeId"));
        int tanqueId  = Integer.parseInt(req.getParameter("tanqueId"));
        int quantidade = Integer.parseInt(req.getParameter("quantidade"));
        double valorUn = Double.parseDouble(req.getParameter("valorUnitario"));

        TanqueDAO tanqueDAO = new TanqueDAO();
        Tanque tanque = tanqueDAO.buscarId(tanqueId);

        // Cria o item
        ItemVenda item = new ItemVenda();
        item.setVenda(new VendaDAO().buscarId(vendaId));
        item.setPeixe(new PeixeDAO().buscarId(peixeId));
        item.setTanque(tanque);
        item.setQuantidade(quantidade);
        item.setValorUnitario(valorUn);
        item.setSubtotal(item.calcSubtotal());
        new ItemVendaDAO().inserir(item);

        // Subtrai ocupação do tanque
        tanque.setOcupacao(tanque.getOcupacao() - quantidade);
        tanqueDAO.alterar(tanque);

        // Atualiza valor total da venda
        VendaDAO vendaDAO = new VendaDAO();
        Venda venda = vendaDAO.buscarId(vendaId);
        venda.setValorTotal(venda.getValorTotal() + item.getSubtotal());
        vendaDAO.alterar(venda);

        resp.sendRedirect("/vendas/itens?vendaId=" + vendaId);
    }
}