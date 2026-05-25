/* Retorna JSON para o select de tanques ser carregado dinamicamente via fetch no JSP 
quando o operador muda o peixe selecionado*/


package br.com.matheus.controller.actions.venda;

import br.com.matheus.controller.actions.ActionsCommander;
import br.com.matheus.dao.ItemVendaDAO;
import br.com.matheus.model.Tanque;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;

public class CallBuscarTanquesPorPeixe implements ActionsCommander {
    @Override
    public void execute(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        int peixeId = Integer.parseInt(req.getParameter("peixeId"));
        ArrayList<Tanque> tanques = new ItemVendaDAO().buscarTanquesPorPeixe(peixeId);

        resp.setContentType("application/json");
        resp.setCharacterEncoding("UTF-8");

        PrintWriter out = resp.getWriter();
        StringBuilder json = new StringBuilder("[");
        for (int i = 0; i < tanques.size(); i++) {
            Tanque t = tanques.get(i);
            json.append("{")
                .append("\"id\":").append(t.getId()).append(",")
                .append("\"nome\":\"").append(t.getNome()).append("\",")
                .append("\"ocupacao\":").append(t.getOcupacao()).append(",")
                .append("\"capacidade\":").append(t.getCapacidade())
                .append("}");
            if (i < tanques.size() - 1) json.append(",");
        }
        json.append("]");
        out.print(json);
        out.flush();
    }
}