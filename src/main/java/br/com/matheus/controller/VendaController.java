package br.com.matheus.controller;

import br.com.matheus.controller.actions.ActionsCommander;
import br.com.matheus.controller.actions.venda.*;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.HashMap;

@WebServlet({"/vendas", "/vendas/new", "/vendas/save",
             "/vendas/itens", "/vendas/itens/save",
             "/vendas/itens/tanques"})
public class VendaController extends HttpServlet {

    static HashMap<String, ActionsCommander> comandos = new HashMap<>();

    static {
        comandos.put("/vendas",                new CallViewVenda());
        comandos.put("/vendas/new",            new CallViewNewVenda());
        comandos.put("/vendas/save",           new CallSaveVenda());
        comandos.put("/vendas/itens",          new CallViewItensVenda());
        comandos.put("/vendas/itens/save",     new CallSaveItemVenda());
        comandos.put("/vendas/itens/tanques",  new CallBuscarTanquesPorPeixe());
    }

    protected void doRequest(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String url = req.getRequestURI();
        ActionsCommander acao = comandos.get(url);
        if (acao != null) {
            acao.execute(req, resp);
        } else {
            resp.sendRedirect("/vendas");
        }
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException { doRequest(req, resp); }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException { doRequest(req, resp); }
}