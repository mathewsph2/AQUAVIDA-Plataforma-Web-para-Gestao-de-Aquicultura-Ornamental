package br.com.matheus.controller.actions.tanque;

import br.com.matheus.controller.actions.ActionsCommander;
import br.com.matheus.dao.TanqueDAO;
import br.com.matheus.model.Tanque;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

public class CallViewEditTanque implements ActionsCommander {
    @Override
    public void execute(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        int id = Integer.parseInt(req.getParameter("id"));
        Tanque tanque = new TanqueDAO().buscarId(id);
        req.setAttribute("tanque", tanque);
        req.getRequestDispatcher("/WEB-INF/views/tanques/cadastroDeTanques.jsp").forward(req, resp);
    }
}