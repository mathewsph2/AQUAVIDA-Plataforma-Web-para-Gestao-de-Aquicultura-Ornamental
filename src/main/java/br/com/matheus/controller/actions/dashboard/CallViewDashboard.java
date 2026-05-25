package br.com.matheus.controller.actions.dashboard;

import br.com.matheus.controller.actions.ActionsCommander;
import br.com.matheus.dao.*;
import br.com.matheus.model.*;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class CallViewDashboard implements ActionsCommander {

    @Override
    public void execute(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        ArrayList<Peixe>      peixes       = new PeixeDAO().buscarTodos();
        ArrayList<Tanque>     tanques      = new TanqueDAO().buscarTodos();
        ArrayList<Cliente>    clientes     = new ClienteDAO().buscarTodos();
        ArrayList<Venda>      vendas       = new VendaDAO().buscarTodos();
        ArrayList<Compra>     compras      = new CompraDAO().buscarTodos();
        ArrayList<Reproducao> reproducoes  = new ReproducaoDAO().buscarTodos();
        ArrayList<ParametroAgua> parametros = new ParametroAguaDAO().buscarTodos();

        List<Tanque> tanquesCriticos = tanques.stream()
            .filter(t -> t.getCapacidade() > 0 &&
                    (double) t.getOcupacao() / t.getCapacidade() >= 0.8)
            .collect(Collectors.toList());

        List<Tanque> tanquesAtencao = tanques.stream()
            .filter(t -> t.getCapacidade() > 0 &&
                    (double) t.getOcupacao() / t.getCapacidade() >= 0.6 &&
                    (double) t.getOcupacao() / t.getCapacidade() < 0.8)
            .collect(Collectors.toList());

        ParametroAgua ultimoParametro = parametros.isEmpty() ? null : parametros.get(0);

        List<ParametroAgua> parametrosAlerta = parametros.stream()
            .filter(ParametroAgua::estaForaDoIdeal)
            .limit(5)
            .collect(Collectors.toList());

        List<Venda> ultimasVendas = vendas.stream()
            .limit(5)
            .collect(Collectors.toList());

        List<Compra> ultimasCompras = compras.stream()
            .limit(5)
            .collect(Collectors.toList());

        List<Reproducao> ultimasReproducoes = reproducoes.stream()
            .limit(5)
            .collect(Collectors.toList());

        int totalPeixesEmTanques = tanques.stream()
            .mapToInt(Tanque::getOcupacao)
            .sum();

        LocalDate hoje = LocalDate.now();
        double totalVendasMes = vendas.stream()
            .filter(v -> {
                if (v.getDataVenda() == null) return false;
                LocalDate data = v.getDataVenda().toLocalDateTime().toLocalDate();
                return data.getMonth() == hoje.getMonth()
                    && data.getYear() == hoje.getYear();
            })
            .mapToDouble(Venda::getValorTotal)
            .sum();

        // Percentuais de ocupação por tanque (calculado no Java para evitar
        // problemas com JSTL que não tem Math.round nativo)
        Map<Integer, Integer> percentuais = new HashMap<>();
        for (Tanque t : tanques) {
            if (t.getCapacidade() > 0) {
                int pct = (int) Math.round(t.getOcupacao() * 100.0 / t.getCapacidade());
                percentuais.put(t.getId(), pct);
            }
        }

        req.setAttribute("totalPeixes",         peixes.size());
        req.setAttribute("totalTanques",         tanques.size());
        req.setAttribute("totalClientes",        clientes.size());
        req.setAttribute("totalVendasMes",       totalVendasMes);
        req.setAttribute("totalPeixesEmTanques", totalPeixesEmTanques);
        req.setAttribute("tanques",              tanques);
        req.setAttribute("tanquesCriticos",      tanquesCriticos);
        req.setAttribute("tanquesAtencao",       tanquesAtencao);
        req.setAttribute("ultimoParametro",      ultimoParametro);
        req.setAttribute("parametrosAlerta",     parametrosAlerta);
        req.setAttribute("ultimasVendas",        ultimasVendas);
        req.setAttribute("ultimasCompras",       ultimasCompras);
        req.setAttribute("ultimasReproducoes",   ultimasReproducoes);
        req.setAttribute("percentuais",          percentuais);

        req.getRequestDispatcher("/WEB-INF/views/dashboards/dashboard.jsp").forward(req, resp);
    }
}