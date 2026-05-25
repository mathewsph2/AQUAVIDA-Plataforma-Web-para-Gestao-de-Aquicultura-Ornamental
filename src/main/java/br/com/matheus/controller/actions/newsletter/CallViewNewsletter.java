package br.com.matheus.controller.actions.newsletter;

import br.com.matheus.controller.actions.ActionsCommander;
import br.com.matheus.dao.NewsletterDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

public class CallViewNewsletter implements ActionsCommander {

    @Override
    public void execute(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setAttribute("inscritos", new NewsletterDAO().buscarTodos());
        req.getRequestDispatcher("/WEB-INF/views/newsletter/listarNewsletter.jsp").forward(req, resp);
    }
}