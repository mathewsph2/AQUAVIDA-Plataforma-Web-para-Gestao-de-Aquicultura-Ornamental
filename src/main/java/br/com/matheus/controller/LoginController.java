package br.com.matheus.controller;

import br.com.matheus.dao.UsuarioDAO;
import br.com.matheus.dao.ClienteDAO;
import br.com.matheus.model.Usuario;
import br.com.matheus.model.Cliente;
import br.com.matheus.model.DTO.UserLoginDTO;
import br.com.matheus.util.PasswordUtils;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/login")
public class LoginController extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        UserLoginDTO dto = new UserLoginDTO(
            req.getParameter("email"),
            req.getParameter("senha")
        );

        UsuarioDAO uDao = new UsuarioDAO();
        ClienteDAO cDao = new ClienteDAO();

        Usuario usuarioLogado = uDao.buscarPorEmail(dto.getEmail());
        Cliente clienteLogado = cDao.buscarPorEmail(dto.getEmail());

        if (usuarioLogado != null && PasswordUtils.verifyPassword(dto.getSenha(), usuarioLogado.getSenha())) {
            req.getSession().setAttribute("user", usuarioLogado);
            resp.sendRedirect("/dashboard"); // 👉 Usuário vai para área administrativa
        } else if (clienteLogado != null && PasswordUtils.verifyPassword(dto.getSenha(), clienteLogado.getSenha())) {
            req.getSession().setAttribute("cliente", clienteLogado);
            resp.sendRedirect("dashboard_cliente.jsp"); // 👉 Cliente vai para área de cliente
        } else {
            req.setAttribute("error", "Email ou senha inválidos");
            req.getRequestDispatcher("login.jsp").forward(req, resp);
        }
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Object user = req.getSession().getAttribute("user");
        Object cliente = req.getSession().getAttribute("cliente");

        if (user == null && cliente == null) {
            req.getRequestDispatcher("login.jsp").forward(req, resp);
        } else if (user != null) {
            req.getRequestDispatcher("/dashboard").forward(req, resp);
        } else {
            req.getRequestDispatcher("dashboard_cliente.jsp").forward(req, resp);
        }
    }
}
