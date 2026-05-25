package br.com.matheus.controller.actions.peixe;

import br.com.matheus.controller.actions.ActionsCommander;
import br.com.matheus.dao.PeixeDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;



public class CallSearchPeixe implements ActionsCommander {

    @Override
    public void execute(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String nome = req.getParameter("cpSearchNome");

        // Se vier vazio, lista tudo; senão filtra por nome
        if (nome == null || nome.isBlank()) {
            req.setAttribute("peixes", new PeixeDAO().buscarTodos());
        } else {
            req.setAttribute("peixes", new PeixeDAO().buscarPorNome(nome));
        }

        req.getRequestDispatcher("/WEB-INF/views/peixes/listarPeixes.jsp").forward(req, resp);
    }
}