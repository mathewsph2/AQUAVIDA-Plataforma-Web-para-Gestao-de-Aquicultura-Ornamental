package br.com.matheus.controller.actions.reproducao;

import br.com.matheus.controller.actions.ActionsCommander;
import br.com.matheus.dao.PeixeDAO;
import br.com.matheus.dao.ReproducaoDAO;
import br.com.matheus.dao.TanqueDAO;
import br.com.matheus.model.Reproducao;
import br.com.matheus.model.Tanque;
import br.com.matheus.model.Usuario;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.Timestamp;
import java.time.LocalDateTime;

public class CallSaveReproducao implements ActionsCommander {
    @Override
    public void execute(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        Usuario usuario   = (Usuario) req.getSession().getAttribute("user");
        int tanqueId      = Integer.parseInt(req.getParameter("tanqueId"));
        String obs        = req.getParameter("observacoes");
        String[] peixeIds = req.getParameterValues("peixeId");

        TanqueDAO tanqueDAO   = new TanqueDAO();
        ReproducaoDAO repDAO  = new ReproducaoDAO();
        PeixeDAO peixeDAO     = new PeixeDAO();
        Tanque tanque         = tanqueDAO.buscarId(tanqueId);
        Timestamp agora       = Timestamp.valueOf(LocalDateTime.now());
        int totalSobreviventes = 0;

        if (peixeIds != null) {
            for (String pid : peixeIds) {
                String param = req.getParameter("filhotes_" + pid);
                int filhotes = (param != null && !param.isBlank())
                        ? Integer.parseInt(param) : 0;

                if (filhotes <= 0) continue;

                Reproducao rep = new Reproducao();
                rep.setUsuarioId(usuario.getId());
                rep.setDataReproducao(agora);
                rep.setDataInicio(agora);
                rep.setDataNascimento(agora);
                rep.setTanque(tanque);
                rep.setPeixe(peixeDAO.buscarId(Integer.parseInt(pid)));
                rep.setEspecieId(null); // nullable após ALTER TABLE
                rep.setQtdFilhotes(filhotes);
                rep.setQuantidadeFilhotes(filhotes);
                rep.setQuantidadeSobreviventes(filhotes);
                rep.setStatus(true);
                rep.setObservacoes(obs);

                repDAO.inserir(rep);
                totalSobreviventes += filhotes;
            }
        }

        if (totalSobreviventes > 0) {
            tanque.setOcupacao(tanque.getOcupacao() + totalSobreviventes);
            tanqueDAO.alterar(tanque);
        }

        resp.sendRedirect("/reproducoes");
    }
}