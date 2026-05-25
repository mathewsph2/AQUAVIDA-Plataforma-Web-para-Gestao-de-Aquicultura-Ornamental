package br.com.matheus.controller.actions.peixe;

import br.com.matheus.controller.actions.ActionsCommander;
import br.com.matheus.dao.PeixeDAO;
import br.com.matheus.model.Peixe;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

public class CallViewEditPeixe implements ActionsCommander {

    @Override
    public void execute(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        int id = Integer.parseInt(req.getParameter("id"));
        Peixe peixe = new PeixeDAO().buscarId(id);

        req.setAttribute("peixe", peixe);
        req.getRequestDispatcher("/WEB-INF/views/peixes/cadastrarPeixe.jsp").forward(req, resp);
    }
}