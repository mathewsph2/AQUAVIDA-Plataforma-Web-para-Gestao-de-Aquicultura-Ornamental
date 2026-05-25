package br.com.matheus.controller.actions.parametroagua;

import br.com.matheus.controller.actions.ActionsCommander;
import br.com.matheus.dao.ParametroAguaDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

public class CallViewParametro implements ActionsCommander {
    @Override
    public void execute(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setAttribute("parametros", new ParametroAguaDAO().buscarTodos());
        req.getRequestDispatcher("/WEB-INF/views/parametros/listarParametros.jsp").forward(req, resp);
    }
}