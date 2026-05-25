package br.com.matheus.controller;

import br.com.matheus.controller.actions.ActionsCommander;
import br.com.matheus.controller.actions.reproducao.*;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.HashMap;

@WebServlet({"/reproducoes", "/reproducoes/new",
             "/reproducoes/save", "/reproducoes/selecionar"})
public class ReproducaoController extends HttpServlet {

    static HashMap<String, ActionsCommander> comandos = new HashMap<>();

    static {
        comandos.put("/reproducoes",            new CallViewReproducao());
        comandos.put("/reproducoes/new",        new CallViewNewReproducao());
        comandos.put("/reproducoes/selecionar", new CallSelecionarTanque());
        comandos.put("/reproducoes/save",       new CallSaveReproducao());
    }

    protected void doRequest(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String url = req.getRequestURI();
        ActionsCommander acao = comandos.get(url);
        if (acao != null) {
            acao.execute(req, resp);
        } else {
            resp.sendRedirect("/reproducoes");
        }
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException { doRequest(req, resp); }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException { doRequest(req, resp); }
}