package br.com.matheus.controller.actions.parametroagua;

import br.com.matheus.controller.actions.ActionsCommander;
import br.com.matheus.dao.ParametroAguaDAO;
import br.com.matheus.dao.TanqueDAO;
import br.com.matheus.model.ParametroAgua;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

public class CallViewEditParametro implements ActionsCommander {
    @Override
    public void execute(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        int id = Integer.parseInt(req.getParameter("id"));
        ParametroAgua parametro = new ParametroAguaDAO().buscarId(id);

        req.setAttribute("parametro", parametro);
        req.setAttribute("tanques", new TanqueDAO().buscarTodos()); // para o <select>
        req.getRequestDispatcher("/WEB-INF/views/parametros/cadastroParametros.jsp").forward(req, resp);
    }
}