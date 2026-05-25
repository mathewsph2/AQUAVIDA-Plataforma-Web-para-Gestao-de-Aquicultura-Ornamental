package br.com.matheus.controller.actions.compra;

import br.com.matheus.controller.actions.ActionsCommander;
import br.com.matheus.dao.CompraDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

public class CallViewCompra implements ActionsCommander {
    @Override
    public void execute(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setAttribute("compras", new CompraDAO().buscarTodos());
        req.getRequestDispatcher("/WEB-INF/views/compras/listarCompras.jsp").forward(req, resp);
    }
}