package br.com.matheus.controller;

import br.com.matheus.controller.actions.ActionsCommander;
import br.com.matheus.controller.actions.cliente.*;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.HashMap;

@WebServlet({"/clientes", "/clientes/new", "/clientes/save",
             "/clientes/edit", "/clientes/delete", "/clientes/search"})
public class ClienteController extends HttpServlet {

    static HashMap<String, ActionsCommander> comandos = new HashMap<>();

    static {
        comandos.put("/clientes",        new CallViewCliente());
        comandos.put("/clientes/new",    new CallViewNewCliente());
        comandos.put("/clientes/save",   new CallSaveCliente());
        comandos.put("/clientes/edit",   new CallViewEditCliente());
        comandos.put("/clientes/delete", new CallDeleteCliente());
        comandos.put("/clientes/search", new CallSearchCliente());
    }

    protected void doRequest(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String url = req.getRequestURI();
        ActionsCommander acao = comandos.get(url);
        if (acao != null) {
            acao.execute(req, resp);
        } else {
            resp.sendRedirect("/clientes");
        }
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException { doRequest(req, resp); }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException { doRequest(req, resp); }
}