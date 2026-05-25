package br.com.matheus.controller.actions.compra;

import br.com.matheus.controller.actions.ActionsCommander;
import br.com.matheus.dao.CompraDAO;
import br.com.matheus.dao.ItemCompraDAO;
import br.com.matheus.dao.PeixeDAO;
import br.com.matheus.dao.TanqueDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

public class CallViewItensCompra implements ActionsCommander {
    @Override
    public void execute(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        int compraId = Integer.parseInt(req.getParameter("compraId"));

        req.setAttribute("compra",     new CompraDAO().buscarId(compraId));
        req.setAttribute("itens",      new ItemCompraDAO().buscarPorCompra(compraId));
        req.setAttribute("peixes",     new PeixeDAO().buscarTodos());
        req.setAttribute("tanques",    new TanqueDAO().buscarTodos());

        // "ver" indica modo somente leitura — vem da listagem
        // ausente indica modo edição — vem do redirect do save
        String modo = req.getParameter("ver");
        req.setAttribute("somenteLeitura", modo != null);

        req.getRequestDispatcher("/WEB-INF/views/compras/itensCompra.jsp").forward(req, resp);
    }
}