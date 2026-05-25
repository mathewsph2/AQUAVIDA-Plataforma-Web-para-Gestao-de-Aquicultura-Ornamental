package br.com.matheus.controller.actions.peixe;

import br.com.matheus.controller.actions.ActionsCommander;
import br.com.matheus.dao.PeixeDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

public class CallDeletePeixe implements ActionsCommander {

    @Override
    public void execute(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        int id = Integer.parseInt(req.getParameter("id"));
        new PeixeDAO().apagar(id);

        resp.sendRedirect("/peixes");
    }
}