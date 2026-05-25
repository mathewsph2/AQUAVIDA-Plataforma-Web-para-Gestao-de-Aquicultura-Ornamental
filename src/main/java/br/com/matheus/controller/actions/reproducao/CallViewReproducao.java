package br.com.matheus.controller.actions.reproducao;

import br.com.matheus.controller.actions.ActionsCommander;
import br.com.matheus.dao.ReproducaoDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

public class CallViewReproducao implements ActionsCommander {
    @Override
    public void execute(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setAttribute("reproducoes", new ReproducaoDAO().buscarTodos());
        req.getRequestDispatcher("/WEB-INF/views/reproducoes/listarReproducoes.jsp").forward(req, resp);
    }
}