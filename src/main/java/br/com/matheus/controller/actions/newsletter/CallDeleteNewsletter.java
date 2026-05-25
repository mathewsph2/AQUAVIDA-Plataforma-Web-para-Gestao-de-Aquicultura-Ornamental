package br.com.matheus.controller.actions.newsletter;

import br.com.matheus.controller.actions.ActionsCommander;
import br.com.matheus.dao.NewsletterDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

public class CallDeleteNewsletter implements ActionsCommander {

    @Override
    public void execute(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String email = req.getParameter("email");
        new NewsletterDAO().apagar(email);
        resp.sendRedirect("/newsletter");
    }
}