<%@ include file="/templates/header.jsp" %>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<main class="main">
  <section id="service-details" class="service-details section">
    <div class="container">
      <div class="row gy-5">

        <div class="col-lg-4" data-aos="fade-up" data-aos-delay="100">
          <%@ include file="/templates/MenuLateralAdmin.jsp" %>
        </div>

        <div class="col-lg-8 ps-lg-5" data-aos="fade-up" data-aos-delay="200">
          <h3>Lista de Tanques Cadastrados</h3>

          <form action="/tanques/search" method="get" class="d-flex gap-2 mt-3 mb-4">
            <input type="text" class="form-control" name="cpSearchNome"
                   placeholder="Buscar por nome..." value="${param.cpSearchNome}">
            <button type="submit" class="btn btn-outline-primary">Buscar</button>
            <a href="/tanques" class="btn btn-outline-secondary">Limpar</a>
          </form>

          <table class="table table-striped table-hover">
            <thead class="table-dark">
              <tr>
                <th>ID</th>
                <th>Nome</th>
                <th>Capacidade</th>
                <th>Ocupação</th>
                <th>Volume (L)</th>
                <th>Tipo</th>
                <th>Localização</th>
                <th>Ativo</th>
                <c:if test="${sessionScope.user.perfil != 'FUNCIONARIO'}">
                  <th>Ações</th>
                </c:if>
              </tr>
            </thead>
            <tbody>
              <c:forEach var="t" items="${tanques}">
                <tr>
                  <td>${t.id}</td>
                  <td>${t.nome}</td>
                  <td>${t.capacidade}</td>
                  <td>${t.ocupacao}</td>
                  <td>${t.volume}</td>
                  <td>${t.tipo}</td>
                  <td>${t.localizacao}</td>
                  <td>${t.ativo ? 'Sim' : 'Não'}</td>

                  <%-- ADMIN: editar + excluir --%>
                  <c:if test="${sessionScope.user.perfil == 'ADMIN'}">
                    <td>
                      <a href="/tanques/edit?id=${t.id}"
                         class="btn btn-sm btn-warning">Editar</a>
                      <a href="/tanques/delete?id=${t.id}"
                         class="btn btn-sm btn-danger"
                         onclick="return confirm('Excluir este tanque?')">Excluir</a>
                    </td>
                  </c:if>

                  <%-- OPERADOR: só editar --%>
                  <c:if test="${sessionScope.user.perfil == 'OPERADOR'}">
                    <td>
                      <a href="/tanques/edit?id=${t.id}"
                         class="btn btn-sm btn-warning">Editar</a>
                    </td>
                  </c:if>

                </tr>
              </c:forEach>
              <c:if test="${empty tanques}">
                <tr>
                  <td colspan="9" class="text-center text-muted">
                    Nenhum tanque encontrado.
                  </td>
                </tr>
              </c:if>
            </tbody>
          </table>

          <%-- Botão cadastrar: só ADMIN --%>
          <c:if test="${sessionScope.user.perfil == 'ADMIN'}">
            <a href="/tanques/new" class="btn btn-primary mt-3">
              Cadastrar Novo Tanque
            </a>
          </c:if>

        </div>
      </div>
    </div>
  </section>
</main>

<%@ include file="/templates/footer.jsp" %>