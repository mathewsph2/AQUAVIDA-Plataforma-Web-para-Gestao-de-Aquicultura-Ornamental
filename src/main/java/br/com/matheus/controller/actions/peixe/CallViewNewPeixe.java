package br.com.matheus.controller.actions.peixe;

import br.com.matheus.controller.actions.ActionsCommander;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

public class CallViewNewPeixe implements ActionsCommander {

    @Override
    public void execute(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.getRequestDispatcher("/WEB-INF/views/peixes/cadastrarPeixe.jsp").forward(req, resp);
    }
}