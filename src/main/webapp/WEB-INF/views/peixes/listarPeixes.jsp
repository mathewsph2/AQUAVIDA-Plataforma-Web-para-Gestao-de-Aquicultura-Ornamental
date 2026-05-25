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
          <h3>Lista de Peixes Cadastrados</h3>

          <form action="/peixes/search" method="get" class="d-flex gap-2 mt-3 mb-4">
            <input type="text" class="form-control" name="cpSearchNome"
                   placeholder="Buscar por nome..."
                   value="${param.cpSearchNome}">
            <button type="submit" class="btn btn-outline-primary">Buscar</button>
            <a href="/peixes" class="btn btn-outline-secondary">Limpar</a>
          </form>

          <table class="table table-striped table-hover">
            <thead class="table-dark">
              <tr>
                <th>ID</th>
                <th>Nome</th>
                <th>Espécie</th>
                <th>Porte</th>
                <th>Comportamento</th>
                <c:if test="${sessionScope.user.perfil != 'FUNCIONARIO'}">
                  <th>Ações</th>
                </c:if>
              </tr>
            </thead>
            <tbody>
              <c:forEach var="p" items="${peixes}">
                <tr>
                  <td>${p.id}</td>
                  <td>${p.nome}</td>
                  <td>${p.especie}</td>
                  <td>${p.porte}</td>
                  <td>${p.comportamento}</td>

                  <%-- ADMIN: editar + excluir --%>
                  <c:if test="${sessionScope.user.perfil == 'ADMIN'}">
                    <td>
                      <a href="/peixes/edit?id=${p.id}"
                         class="btn btn-sm btn-warning">Editar</a>
                      <a href="/peixes/delete?id=${p.id}"
                         class="btn btn-sm btn-danger"
                         onclick="return confirm('Excluir este peixe?')">Excluir</a>
                    </td>
                  </c:if>

                  <%-- OPERADOR: só editar --%>
                  <c:if test="${sessionScope.user.perfil == 'OPERADOR'}">
                    <td>
                      <a href="/peixes/edit?id=${p.id}"
                         class="btn btn-sm btn-warning">Editar</a>
                    </td>
                  </c:if>

                </tr>
              </c:forEach>
              <c:if test="${empty peixes}">
                <tr>
                  <td colspan="6" class="text-center text-muted">
                    Nenhum peixe encontrado.
                  </td>
                </tr>
              </c:if>
            </tbody>
          </table>

          <%-- Botão cadastrar: só ADMIN --%>
          <c:if test="${sessionScope.user.perfil == 'ADMIN'}">
            <a href="/peixes/new" class="btn btn-primary mt-3">
              Cadastrar Novo Peixe
            </a>
          </c:if>

        </div>
      </div>
    </div>
  </section>
</main>

<%@ include file="/templates/footer.jsp" %>