package br.com.matheus.controller.actions.cliente;

import br.com.matheus.controller.actions.ActionsCommander;
import br.com.matheus.dao.ClienteDAO;
import br.com.matheus.model.Cliente;
import br.com.matheus.model.TipoCliente;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

public class CallSaveCliente implements ActionsCommander {
    @Override
    public void execute(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String idParam = req.getParameter("id");
        ClienteDAO dao = new ClienteDAO();
        Cliente cliente;

        if (idParam != null && !idParam.isBlank()) {
            // Edição: busca do banco para preservar senha e vendas
            cliente = dao.buscarId(Integer.parseInt(idParam));
        } else {
            cliente = new Cliente();
        }

        cliente.setNome(req.getParameter("nome"));
        cliente.setEmail(req.getParameter("email"));
        cliente.setTipo(TipoCliente.valueOf(req.getParameter("tipo")));
        cliente.setCpfCnpj(req.getParameter("cpfCnpj"));
        cliente.setTelefone(req.getParameter("telefone"));
        cliente.setEndereco(req.getParameter("endereco"));

        // Senha: só atualiza se um novo valor foi informado
        String novaSenha = req.getParameter("senha");
        if (novaSenha != null && !novaSenha.isBlank()) {
            cliente.setSenha(novaSenha); // DAO faz o hash
        }

        if (idParam != null && !idParam.isBlank()) {
            dao.alterar(cliente);
        } else {
            dao.inserir(cliente);
        }

        resp.sendRedirect("/clientes");
    }
}