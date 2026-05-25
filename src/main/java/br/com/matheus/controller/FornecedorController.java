package br.com.matheus.controller;

import br.com.matheus.controller.actions.ActionsCommander;
import br.com.matheus.controller.actions.fornecedor.*;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.HashMap;

@WebServlet({"/fornecedores", "/fornecedores/new", "/fornecedores/save",
             "/fornecedores/edit", "/fornecedores/delete", "/fornecedores/search"})
public class FornecedorController extends HttpServlet {

    static HashMap<String, ActionsCommander> comandos = new HashMap<>();

    static {
        comandos.put("/fornecedores",         new CallViewFornecedor());
        comandos.put("/fornecedores/new",     new CallViewNewFornecedor());
        comandos.put("/fornecedores/save",    new CallSaveFornecedor());
        comandos.put("/fornecedores/edit",    new CallViewEditFornecedor());
        comandos.put("/fornecedores/delete",  new CallDeleteFornecedor());
        comandos.put("/fornecedores/search",  new CallSearchFornecedor());
    }

    protected void doRequest(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String url = req.getRequestURI();
        ActionsCommander acao = comandos.get(url);
        if (acao != null) {
            acao.execute(req, resp);
        } else {
            resp.sendRedirect("/fornecedores");
        }
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException { doRequest(req, resp); }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException { doRequest(req, resp); }
}