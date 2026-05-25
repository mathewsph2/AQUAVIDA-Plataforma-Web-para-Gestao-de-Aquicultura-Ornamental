package br.com.matheus.controller;

import br.com.matheus.controller.actions.ActionsCommander;
import br.com.matheus.controller.actions.usuario.*;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.HashMap;

@WebServlet({"/usuarios", "/usuarios/new", "/usuarios/save",
             "/usuarios/edit", "/usuarios/delete", "/usuarios/search"})
public class UsuarioController extends HttpServlet {

    static HashMap<String, ActionsCommander> comandos = new HashMap<>();

    static {
        comandos.put("/usuarios",        new CallViewUsuario());
        comandos.put("/usuarios/new",    new CallViewNewUsuario());
        comandos.put("/usuarios/save",   new CallSaveUsuario());
        comandos.put("/usuarios/edit",   new CallViewEditUsuario());
        comandos.put("/usuarios/delete", new CallDeleteUsuario());
        comandos.put("/usuarios/search", new CallSearchUsuario());
    }

    protected void doRequest(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String url = req.getRequestURI();
        ActionsCommander acao = comandos.get(url);
        if (acao != null) {
            acao.execute(req, resp);
        } else {
            resp.sendRedirect("/usuarios");
        }
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException { doRequest(req, resp); }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException { doRequest(req, resp); }
}