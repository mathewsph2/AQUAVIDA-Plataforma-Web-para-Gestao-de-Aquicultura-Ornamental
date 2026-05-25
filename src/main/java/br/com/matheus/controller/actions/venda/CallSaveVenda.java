package br.com.matheus.controller.actions.venda;

import br.com.matheus.controller.actions.ActionsCommander;
import br.com.matheus.dao.ClienteDAO;
import br.com.matheus.dao.VendaDAO;
import br.com.matheus.model.Usuario;
import br.com.matheus.model.Venda;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.Timestamp;
import java.time.LocalDateTime;

public class CallSaveVenda implements ActionsCommander {
    @Override
    public void execute(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        Usuario usuario = (Usuario) req.getSession().getAttribute("user");

        Venda venda = new Venda();
        venda.setUsuarioId(usuario.getId());
        venda.setDataVenda(Timestamp.valueOf(LocalDateTime.now()));
        venda.setCliente(new ClienteDAO().buscarId(
                Integer.parseInt(req.getParameter("clienteId"))));
        venda.setFormaPagto(req.getParameter("formaPagto"));
        venda.setObservacoes(req.getParameter("observacoes"));
        venda.setValorTotal(0);

        Venda salva = new VendaDAO().inserir(venda);

        resp.sendRedirect("/vendas/itens?vendaId=" + salva.getId());
    }
}