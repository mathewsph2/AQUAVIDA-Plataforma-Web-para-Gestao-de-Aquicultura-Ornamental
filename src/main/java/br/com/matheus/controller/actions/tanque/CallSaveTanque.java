package br.com.matheus.controller.actions.tanque;

import br.com.matheus.controller.actions.ActionsCommander;
import br.com.matheus.dao.TanqueDAO;
import br.com.matheus.model.Tanque;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

public class CallSaveTanque implements ActionsCommander {
    @Override
    public void execute(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String idParam = req.getParameter("id");
        TanqueDAO dao = new TanqueDAO();
        Tanque tanque;

        if (idParam != null && !idParam.isBlank()) {
            // Edição: busca do banco para preservar campos não editados
            tanque = dao.buscarId(Integer.parseInt(idParam));
        } else {
            tanque = new Tanque();
        }

        // Captura campos do formulário
        String capacidadeStr = req.getParameter("capacidade");
        String volumeStr     = req.getParameter("volume");

        tanque.setNome(req.getParameter("nome"));
        tanque.setCapacidade(capacidadeStr != null && !capacidadeStr.isBlank()
                ? Integer.parseInt(capacidadeStr) : 0);
        tanque.setVolume(volumeStr != null && !volumeStr.isBlank()
                ? Double.parseDouble(volumeStr) : 0.0);
        tanque.setTipo(req.getParameter("tipo"));
        tanque.setLocalizacao(req.getParameter("localizacao"));
        tanque.setDescricao(req.getParameter("descricao"));
        tanque.setAtivo(req.getParameter("ativo") != null);

        if (idParam != null && !idParam.isBlank()) {
            dao.alterar(tanque);
        } else {
            dao.inserir(tanque);
        }

        resp.sendRedirect("/tanques");
    }
}