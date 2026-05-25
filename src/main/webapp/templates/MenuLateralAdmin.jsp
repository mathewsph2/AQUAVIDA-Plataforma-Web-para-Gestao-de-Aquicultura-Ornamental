<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<%
    Object usuario = session.getAttribute("user");
    Object cliente = session.getAttribute("cliente");

    if (usuario == null && cliente == null) {
        response.sendRedirect("login.jsp");
        return;
    }

    if (usuario == null && cliente != null) {
        response.sendRedirect("dashboard_cliente.jsp");
        return;
    }
%>

<div class="service-box">
  <h4>Área do Administrador</h4>
  <div class="accordion" id="adminMenu">

    <!-- Dashboard — todos os perfis -->
    <div class="accordion-item">
      <h2 class="accordion-header" id="headingDashboard">
        <button class="accordion-button collapsed" type="button" data-bs-toggle="collapse"
          data-bs-target="#collapseDashboard">
          <i class="bi bi-speedometer2"></i>&nbsp;Dashboard
        </button>
      </h2>
      <div id="collapseDashboard" class="accordion-collapse collapse" data-bs-parent="#adminMenu">
        <div class="accordion-body">
          <a href="/dashboard">Visão Geral</a><br>
          <%-- Newsletter: só ADMIN --%>
          <c:if test="${sessionScope.user.perfil == 'ADMIN'}">
            <a href="/newsletter">Inscritos Newsletter</a>
          </c:if>
        </div>
      </div>
    </div>

    <!-- Usuários — todos os perfis veem, mas cadastrar só ADMIN -->
    <div class="accordion-item">
      <h2 class="accordion-header" id="headingUsuarios">
        <button class="accordion-button collapsed" type="button" data-bs-toggle="collapse"
          data-bs-target="#collapseUsuarios">
          <i class="bi bi-person-gear"></i>&nbsp;Gerenciar Usuários
        </button>
      </h2>
      <div id="collapseUsuarios" class="accordion-collapse collapse" data-bs-parent="#adminMenu">
        <div class="accordion-body">
          <c:if test="${sessionScope.user.perfil == 'ADMIN'}">
            <a href="/usuarios/new">Cadastrar Usuário</a><br>
          </c:if>
          <a href="/usuarios">Listar Usuários</a>
        </div>
      </div>
    </div>

    <!-- Clientes -->
    <div class="accordion-item">
      <h2 class="accordion-header" id="headingClientes">
        <button class="accordion-button collapsed" type="button" data-bs-toggle="collapse"
          data-bs-target="#collapseClientes">
          <i class="bi bi-people"></i>&nbsp;Gerenciar Clientes
        </button>
      </h2>
      <div id="collapseClientes" class="accordion-collapse collapse" data-bs-parent="#adminMenu">
        <div class="accordion-body">
          <c:if test="${sessionScope.user.perfil == 'ADMIN'}">
            <a href="/clientes/new">Cadastrar Cliente</a><br>
          </c:if>
          <a href="/clientes">Listar Clientes</a>
        </div>
      </div>
    </div>

    <!-- Peixes -->
    <div class="accordion-item">
      <h2 class="accordion-header" id="headingPeixes">
        <button class="accordion-button collapsed" type="button" data-bs-toggle="collapse"
          data-bs-target="#collapsePeixes">
          <i class="bi bi-water"></i>&nbsp;Gerenciar Peixes
        </button>
      </h2>
      <div id="collapsePeixes" class="accordion-collapse collapse" data-bs-parent="#adminMenu">
        <div class="accordion-body">
          <c:if test="${sessionScope.user.perfil == 'ADMIN'}">
            <a href="/peixes/new">Cadastrar Peixe</a><br>
          </c:if>
          <a href="/peixes">Listar Peixes</a>
        </div>
      </div>
    </div>

    <!-- Tanques -->
    <div class="accordion-item">
      <h2 class="accordion-header" id="headingTanques">
        <button class="accordion-button collapsed" type="button" data-bs-toggle="collapse"
          data-bs-target="#collapseTanques">
          <i class="bi bi-grid-1x2"></i>&nbsp;Gerenciar Tanques
        </button>
      </h2>
      <div id="collapseTanques" class="accordion-collapse collapse" data-bs-parent="#adminMenu">
        <div class="accordion-body">
          <c:if test="${sessionScope.user.perfil == 'ADMIN'}">
            <a href="/tanques/new">Cadastrar Tanque</a><br>
          </c:if>
          <a href="/tanques">Listar Tanques</a><br>
          <c:if test="${sessionScope.user.perfil == 'ADMIN'}">
            <a href="/parametros/new">Registrar Parâmetros</a><br>
          </c:if>
          <a href="/parametros">Listar Parâmetros</a>
        </div>
      </div>
    </div>

    <!-- Reproduções -->
    <div class="accordion-item">
      <h2 class="accordion-header" id="headingReproducao">
        <button class="accordion-button collapsed" type="button" data-bs-toggle="collapse"
          data-bs-target="#collapseReproducao">
          <i class="bi bi-diagram-2"></i>&nbsp;Gerenciar Reproduções
        </button>
      </h2>
      <div id="collapseReproducao" class="accordion-collapse collapse" data-bs-parent="#adminMenu">
        <div class="accordion-body">
          <c:if test="${sessionScope.user.perfil == 'ADMIN'}">
            <a href="/reproducoes/new">Registrar Reprodução</a><br>
          </c:if>
          <a href="/reproducoes">Histórico de Reproduções</a>
        </div>
      </div>
    </div>

    <!-- Fornecedores -->
    <div class="accordion-item">
      <h2 class="accordion-header" id="headingFornecedor">
        <button class="accordion-button collapsed" type="button" data-bs-toggle="collapse"
          data-bs-target="#collapseFornecedor">
          <i class="bi bi-truck"></i>&nbsp;Gerenciar Fornecedores
        </button>
      </h2>
      <div id="collapseFornecedor" class="accordion-collapse collapse" data-bs-parent="#adminMenu">
        <div class="accordion-body">
          <c:if test="${sessionScope.user.perfil == 'ADMIN'}">
            <a href="/fornecedores/new">Cadastrar Fornecedor</a><br>
          </c:if>
          <a href="/fornecedores">Listar Fornecedores</a>
        </div>
      </div>
    </div>

    <!-- Compras — ADMIN e OPERADOR cadastram, FUNCIONARIO só visualiza -->
    <div class="accordion-item">
      <h2 class="accordion-header" id="headingCompras">
        <button class="accordion-button collapsed" type="button" data-bs-toggle="collapse"
          data-bs-target="#collapseCompras">
          <i class="bi bi-cart-plus"></i>&nbsp;Gerenciar Compras
        </button>
      </h2>
      <div id="collapseCompras" class="accordion-collapse collapse" data-bs-parent="#adminMenu">
        <div class="accordion-body">
          <c:if test="${sessionScope.user.perfil == 'ADMIN'}">
            <a href="/compras/new">Nova Entrada de Peixes</a><br>
          </c:if>
          <a href="/compras">Histórico de Entradas</a>
        </div>
      </div>
    </div>

    <!-- Vendas — ADMIN e OPERADOR criam, FUNCIONARIO só visualiza -->
    <div class="accordion-item">
      <h2 class="accordion-header" id="headingVendas">
        <button class="accordion-button collapsed" type="button" data-bs-toggle="collapse"
          data-bs-target="#collapseVendas">
          <i class="bi bi-receipt"></i>&nbsp;Gerenciar Vendas
        </button>
      </h2>
      <div id="collapseVendas" class="accordion-collapse collapse" data-bs-parent="#adminMenu">
        <div class="accordion-body">
          <c:if test="${sessionScope.user.perfil == 'ADMIN'}">
            <a href="/vendas/new">Nova Venda</a><br>
          </c:if>
          <a href="/vendas">Histórico de Vendas</a>
        </div>
      </div>
    </div>

  </div>
</div>