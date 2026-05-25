package br.com.matheus.controller.actions.compra;

import br.com.matheus.controller.actions.ActionsCommander;
import br.com.matheus.dao.CompraDAO;
import br.com.matheus.dao.FornecedorDAO;
import br.com.matheus.model.Compra;
import br.com.matheus.model.Usuario;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.Timestamp;
import java.time.LocalDateTime;

public class CallSaveCompra implements ActionsCommander {
    @Override
    public void execute(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        Usuario usuario = (Usuario) req.getSession().getAttribute("user");

        Compra compra = new Compra();
        compra.setUsuarioId(usuario.getId());
        compra.setDataCompra(Timestamp.valueOf(LocalDateTime.now()));
        compra.setFornecedor(new FornecedorDAO().buscarId(
                Integer.parseInt(req.getParameter("fornecedorId"))));
        compra.setFormaPagto(req.getParameter("formaPagto"));
        compra.setObservacoes(req.getParameter("observacoes"));
        compra.setValorTotal(0); // atualizado conforme itens forem adicionados

        Compra salva = new CompraDAO().inserir(compra);

        // Redireciona para a etapa 2 com o id da compra criada
        resp.sendRedirect("/compras/itens?compraId=" + salva.getId());
    }
}