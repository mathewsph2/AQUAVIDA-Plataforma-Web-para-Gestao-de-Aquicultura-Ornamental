package br.com.matheus.controller.actions.reproducao;

import br.com.matheus.controller.actions.ActionsCommander;
import br.com.matheus.dao.PeixesPorTanqueDAO;
import br.com.matheus.dao.TanqueDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

public class CallSelecionarTanque implements ActionsCommander {
    @Override
    public void execute(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        int tanqueId = Integer.parseInt(req.getParameter("tanqueId"));

        req.setAttribute("tanque", new TanqueDAO().buscarId(tanqueId));
        req.setAttribute("peixes",
            new PeixesPorTanqueDAO().buscarPeixesComQuantidade(tanqueId));

        req.getRequestDispatcher("/WEB-INF/views/reproducoes/cadastroReproducao.jsp").forward(req, resp);
    }
}