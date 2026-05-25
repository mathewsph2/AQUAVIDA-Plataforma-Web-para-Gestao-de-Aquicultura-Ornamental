package br.com.matheus.controller.actions.parametroagua;

import br.com.matheus.controller.actions.ActionsCommander;
import br.com.matheus.dao.ParametroAguaDAO;
import br.com.matheus.dao.TanqueDAO;
import br.com.matheus.model.ParametroAgua;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.Timestamp;
import java.time.LocalDateTime;

public class CallSaveParametro implements ActionsCommander {
    @Override
    public void execute(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String idParam = req.getParameter("id");
        ParametroAguaDAO dao = new ParametroAguaDAO();
        ParametroAgua parametro;

        if (idParam != null && !idParam.isBlank()) {
            parametro = dao.buscarId(Integer.parseInt(idParam));
        } else {
            parametro = new ParametroAgua();
            parametro.setDataHora(Timestamp.valueOf(LocalDateTime.now()));
        }

        // Vincula o tanque selecionado
        int tanqueId = Integer.parseInt(req.getParameter("tanqueId"));
        parametro.setTanque(new TanqueDAO().buscarId(tanqueId));

        parametro.setTemperatura(Double.parseDouble(req.getParameter("temperatura")));
        parametro.setPh(Double.parseDouble(req.getParameter("ph")));
        parametro.setAmonia(Double.parseDouble(req.getParameter("amonia")));
        parametro.setOxigenio(Double.parseDouble(req.getParameter("oxigenio")));
        parametro.setNitrito(Double.parseDouble(req.getParameter("nitrito")));
        parametro.setObservacoes(req.getParameter("observacoes"));

        if (idParam != null && !idParam.isBlank()) {
            dao.alterar(parametro);
        } else {
            dao.inserir(parametro);
        }

        resp.sendRedirect("/parametros");
    }
}