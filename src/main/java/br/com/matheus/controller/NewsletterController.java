package br.com.matheus.controller;

import br.com.matheus.controller.actions.ActionsCommander;
import br.com.matheus.controller.actions.newsletter.*;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.HashMap;

@WebServlet({"/newsletter", "/newsletter/save", "/newsletter/delete"})
public class NewsletterController extends HttpServlet {

    static HashMap<String, ActionsCommander> comandos = new HashMap<>();

    static {
        comandos.put("/newsletter",        new CallViewNewsletter());
        comandos.put("/newsletter/save",   new CallSaveNewsletter());
        comandos.put("/newsletter/delete", new CallDeleteNewsletter());
    }

    protected void doRequest(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String url = req.getRequestURI();
        ActionsCommander acao = comandos.get(url);
        if (acao != null) {
            acao.execute(req, resp);
        } else {
            resp.sendRedirect("/newsletter");
        }
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException { doRequest(req, resp); }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException { doRequest(req, resp); }
}