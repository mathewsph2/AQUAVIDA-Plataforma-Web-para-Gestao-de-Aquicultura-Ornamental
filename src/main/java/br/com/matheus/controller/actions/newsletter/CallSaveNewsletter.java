package br.com.matheus.controller.actions.newsletter;

import br.com.matheus.controller.actions.ActionsCommander;
import br.com.matheus.dao.NewsletterDAO;
import br.com.matheus.model.Newsletter;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.Timestamp;
import java.time.LocalDateTime;



public class CallSaveNewsletter implements ActionsCommander {

    @Override
    public void execute(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String email = req.getParameter("email");

        if (email == null || email.isBlank()) {
            resp.sendRedirect("/");
            return;
        }

        NewsletterDAO dao = new NewsletterDAO();

        if (dao.emailJaCadastrado(email)) {
            resp.sendRedirect("/?newsletter=duplicado");
        } else {
            Newsletter newsletter = new Newsletter();
            newsletter.setEmail(email.trim().toLowerCase());
            newsletter.setDataHoraCadastro(Timestamp.valueOf(LocalDateTime.now()));
            dao.inserir(newsletter);
            resp.sendRedirect("/?newsletter=ok");
        }
    }
}