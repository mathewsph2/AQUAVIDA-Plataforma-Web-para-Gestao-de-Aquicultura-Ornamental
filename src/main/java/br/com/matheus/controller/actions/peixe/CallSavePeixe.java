package br.com.matheus.controller.actions.peixe;

import br.com.matheus.controller.actions.ActionsCommander;
import br.com.matheus.dao.PeixeDAO;
import br.com.matheus.model.Peixe;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;



public class CallSavePeixe implements ActionsCommander {

    @Override
    public void execute(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String idParam = req.getParameter("id");
        PeixeDAO dao = new PeixeDAO();
        Peixe peixe;

        if (idParam != null && !idParam.isBlank()) {
            // EDIÇÃO: busca do banco para preservar as coleções (itensVenda, etc.)
            peixe = dao.buscarId(Integer.parseInt(idParam));
        } else {
            // INSERÇÃO: objeto novo
            peixe = new Peixe();
        }

        // Atualiza só os campos do formulário
        peixe.setNome(req.getParameter("nome"));
        peixe.setEspecie(req.getParameter("especie"));
        peixe.setPorte(req.getParameter("porte"));
        peixe.setComportamento(req.getParameter("comportamento"));

        if (idParam != null && !idParam.isBlank()) {
            dao.alterar(peixe);
        } else {
            dao.inserir(peixe);
        }

        resp.sendRedirect("/peixes");
    }
}