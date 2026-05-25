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
          <h3>Histórico de Reproduções</h3>

          <table class="table table-striped table-hover mt-4">
            <thead class="table-dark">
              <tr>
                <th>Data</th>
                <th>Tanque</th>
                <th>Peixe</th>
                <th>Filhotes</th>
                <th>Sobreviventes</th>
                <th>Status</th>
                <th>Observações</th>
              </tr>
            </thead>
            <tbody>
              <c:forEach var="r" items="${reproducoes}">
                <tr>
                  <td>
                    <fmt:formatDate value="${r.dataReproducao}"
                                    pattern="dd/MM/yyyy HH:mm"/>
                  </td>
                  <td>${r.tanque.nome}</td>
                  <td>${r.peixe.nome} — ${r.peixe.especie}</td>
                  <td>${r.qtdFilhotes}</td>
                  <td>
                    <span class="badge bg-success">
                      +${r.quantidadeSobreviventes}
                    </span>
                  </td>
                  <td>
                    <c:choose>
                      <c:when test="${r.status}">
                        <span class="badge bg-success">Concluída</span>
                      </c:when>
                      <c:otherwise>
                        <span class="badge bg-warning text-dark">
                          Em andamento
                        </span>
                      </c:otherwise>
                    </c:choose>
                  </td>
                  <td>${r.observacoes}</td>
                </tr>
              </c:forEach>
              <c:if test="${empty reproducoes}">
                <tr>
                  <td colspan="7" class="text-center text-muted">
                    Nenhuma reprodução registrada.
                  </td>
                </tr>
              </c:if>
            </tbody>
          </table>

          <a href="/reproducoes/new" class="btn btn-primary mt-3">
            Registrar Reprodução
          </a>
        </div>

      </div>
    </div>
  </section>
</main>

<%@ include file="/templates/footer.jsp" %>