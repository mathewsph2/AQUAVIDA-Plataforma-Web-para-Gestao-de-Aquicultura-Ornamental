package br.com.matheus.controller.actions.reproducao;

import br.com.matheus.controller.actions.ActionsCommander;
import br.com.matheus.dao.TanqueDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

public class CallViewNewReproducao implements ActionsCommander {
    @Override
    public void execute(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setAttribute("tanques", new TanqueDAO().buscarTodos());
        req.getRequestDispatcher("/WEB-INF/views/reproducoes/selecionarTanqueReproducao.jsp").forward(req, resp);
    }
}