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
          <h3>Reprodução — ${tanque.nome}</h3>
          <p class="text-muted">
            Ocupação atual:
            <strong>${tanque.ocupacao}/${tanque.capacidade}</strong>
            &nbsp;|&nbsp; Tipo: ${tanque.tipo}
          </p>

          <form action="/reproducoes/save" method="post" class="mt-4">
            <input type="hidden" name="tanqueId" value="${tanque.id}" />

            <p class="text-muted">
              Informe quantos filhotes sobreviveram por peixe.
              Deixe em zero para os que não se reproduziram.
            </p>

            <table class="table table-bordered">
              <thead class="table-dark">
                <tr>
                  <th>Peixe</th>
                  <th>Espécie</th>
                  <th>Qtd no tanque</th>
                  <th>Filhotes sobreviventes</th>
                </tr>
              </thead>
              <tbody>
                <c:forEach var="entry" items="${peixes}">
                  <input type="hidden" name="peixeId" value="${entry.key.id}" />
                  <tr>
                    <td>${entry.key.nome}</td>
                    <td>${entry.key.especie}</td>
                    <td>${entry.value}</td>
                    <td>
                      <input type="number"
                             class="form-control form-control-sm"
                             name="filhotes_${entry.key.id}"
                             min="0" value="0">
                    </td>
                  </tr>
                </c:forEach>
                <c:if test="${empty peixes}">
                  <tr>
                    <td colspan="4" class="text-center text-muted">
                      Nenhum peixe registrado neste tanque.
                    </td>
                  </tr>
                </c:if>
              </tbody>
            </table>

            <div class="mb-3">
              <label for="observacoes" class="form-label">Observações</label>
              <textarea class="form-control" id="observacoes"
                        name="observacoes" rows="2"></textarea>
            </div>

            <c:if test="${not empty peixes}">
              <button type="submit" class="btn btn-primary">
                Confirmar Reprodução
              </button>
            </c:if>
            <a href="/reproducoes/new" class="btn btn-secondary">Voltar</a>

          </form>
        </div>

      </div>
    </div>
  </section>
</main>

<%@ include file="/templates/footer.jsp" %>