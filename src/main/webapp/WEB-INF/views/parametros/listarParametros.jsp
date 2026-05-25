<%@ include file="/templates/header.jsp" %>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>

<main class="main">
  <section id="service-details" class="service-details section">
    <div class="container">
      <div class="row gy-5">

        <div class="col-lg-4" data-aos="fade-up" data-aos-delay="100">
          <%@ include file="/templates/MenuLateralAdmin.jsp" %>
        </div>

        <div class="col-lg-8 ps-lg-5" data-aos="fade-up" data-aos-delay="200">
          <h3>Parâmetros da Água</h3>

          <table class="table table-striped table-hover mt-4">
            <thead class="table-dark">
              <tr>
                <th>Data/Hora</th>
                <th>Tanque</th>
                <th>Temp (°C)</th>
                <th>pH</th>
                <th>Amônia</th>
                <th>Nitrito</th>
                <th>Oxigênio</th>
                <th>Status</th>
                <c:if test="${sessionScope.user.perfil != 'FUNCIONARIO'}">
                  <th>Ações</th>
                </c:if>
              </tr>
            </thead>
            <tbody>
              <c:forEach var="p" items="${parametros}">
                <tr>
                  <td>
                    <fmt:formatDate value="${p.dataHora}" pattern="dd/MM/yyyy HH:mm"/>
                  </td>
                  <td>${p.tanque.nome}</td>
                  <td>${p.temperatura}</td>
                  <td>${p.ph}</td>
                  <td>${p.amonia}</td>
                  <td>${p.nitrito}</td>
                  <td>${p.oxigenio}</td>
                  <td>
                    <c:choose>
                      <c:when test="${p.estaForaDoIdeal()}">
                        <span class="badge bg-danger">Atenção</span>
                      </c:when>
                      <c:otherwise>
                        <span class="badge bg-success">Normal</span>
                      </c:otherwise>
                    </c:choose>
                  </td>

                  <%-- ADMIN: editar + excluir --%>
                  <c:if test="${sessionScope.user.perfil == 'ADMIN'}">
                    <td>
                      <a href="/parametros/edit?id=${p.id}"
                         class="btn btn-sm btn-warning">Editar</a>
                      <a href="/parametros/delete?id=${p.id}"
                         class="btn btn-sm btn-danger"
                         onclick="return confirm('Excluir este registro?')">Excluir</a>
                    </td>
                  </c:if>

                  <%-- OPERADOR: só editar --%>
                  <c:if test="${sessionScope.user.perfil == 'OPERADOR'}">
                    <td>
                      <a href="/parametros/edit?id=${p.id}"
                         class="btn btn-sm btn-warning">Editar</a>
                    </td>
                  </c:if>

                </tr>
              </c:forEach>
              <c:if test="${empty parametros}">
                <tr>
                  <td colspan="9" class="text-center text-muted">
                    Nenhum registro encontrado.
                  </td>
                </tr>
              </c:if>
            </tbody>
          </table>

          <%-- Botão registrar: só ADMIN --%>
          <c:if test="${sessionScope.user.perfil == 'ADMIN'}">
            <a href="/parametros/new" class="btn btn-primary mt-3">
              Registrar Parâmetros
            </a>
          </c:if>

        </div>
      </div>
    </div>
  </section>
</main>

<%@ include file="/templates/footer.jsp" %>