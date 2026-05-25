package br.com.matheus.controller;

import br.com.matheus.controller.actions.ActionsCommander;
import br.com.matheus.controller.actions.tanque.*;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.HashMap;

@WebServlet({"/tanques", "/tanques/new", "/tanques/save",
             "/tanques/edit", "/tanques/delete", "/tanques/search"})
public class TanqueController extends HttpServlet {

    static HashMap<String, ActionsCommander> comandos = new HashMap<>();

    static {
        comandos.put("/tanques",         new CallViewTanque());
        comandos.put("/tanques/new",     new CallViewNewTanque());
        comandos.put("/tanques/save",    new CallSaveTanque());
        comandos.put("/tanques/edit",    new CallViewEditTanque());
        comandos.put("/tanques/delete",  new CallDeleteTanque());
        comandos.put("/tanques/search",  new CallSearchTanque());
    }

    protected void doRequest(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String url = req.getRequestURI();
        ActionsCommander acao = comandos.get(url);
        if (acao != null) {
            acao.execute(req, resp);
        } else {
            resp.sendRedirect("/tanques");
        }
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException { doRequest(req, resp); }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException { doRequest(req, resp); }
}