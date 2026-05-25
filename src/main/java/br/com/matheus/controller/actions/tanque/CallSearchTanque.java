package br.com.matheus.controller.actions.tanque;

import br.com.matheus.controller.actions.ActionsCommander;
import br.com.matheus.dao.TanqueDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

public class CallSearchTanque implements ActionsCommander {
    @Override
    public void execute(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String nome = req.getParameter("cpSearchNome");
        if (nome == null || nome.isBlank()) {
            req.setAttribute("tanques", new TanqueDAO().buscarTodos());
        } else {
            req.setAttribute("tanques", new TanqueDAO().buscarPorNome(nome));
        }
        req.getRequestDispatcher("/WEB-INF/views/tanques/listarTanques.jsp").forward(req, resp);
    }
}