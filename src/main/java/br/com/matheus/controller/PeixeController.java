package br.com.matheus.controller;

import br.com.matheus.controller.actions.ActionsCommander;
import br.com.matheus.controller.actions.peixe.*;
import br.com.matheus.model.Perfil;
import br.com.matheus.model.Usuario;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.HashMap;
import java.util.Set;

@WebServlet({"/peixes", "/peixes/new", "/peixes/save",
             "/peixes/edit", "/peixes/delete", "/peixes/search"})
public class PeixeController extends HttpServlet {

    static HashMap<String, ActionsCommander> comandos = new HashMap<>();

    // Rotas que exigem ADMIN
    static final Set<String> apenasAdmin = Set.of(
        "/peixes/delete",
        "/peixes/new"
    );

    // Rotas que exigem no mínimo OPERADOR (ADMIN ou OPERADOR)
    static final Set<String> adminOuOperador = Set.of(
        "/peixes/save",
        "/peixes/edit"
    );

    static {
        comandos.put("/peixes",        new CallViewPeixe());
        comandos.put("/peixes/new",    new CallViewNewPeixe());
        comandos.put("/peixes/save",   new CallSavePeixe());
        comandos.put("/peixes/edit",   new CallViewEditPeixe());
        comandos.put("/peixes/delete", new CallDeletePeixe());
        comandos.put("/peixes/search", new CallSearchPeixe());
    }

    protected void doRequest(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        Usuario usuario = (Usuario) req.getSession().getAttribute("user");

       

        String url = req.getRequestURI();
        Perfil perfil = usuario.getPerfil();

        // Só ADMIN
        if (apenasAdmin.contains(url) && perfil != Perfil.ADMIN) {
            resp.sendRedirect("/peixes");
            return;
        }

        // ADMIN ou OPERADOR
        if (adminOuOperador.contains(url) && perfil == Perfil.FUNCIONARIO) {
            resp.sendRedirect("/peixes");
            return;
        }

        ActionsCommander acao = comandos.get(url);
        if (acao != null) {
            acao.execute(req, resp);
        } else {
            resp.sendRedirect("/peixes");
        }
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException { doRequest(req, resp); }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException { doRequest(req, resp); }
}