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

          <c:choose>
            <c:when test="${not empty parametro}">
              <h3>Editar Parâmetro</h3>
            </c:when>
            <c:otherwise>
              <h3>Registrar Parâmetros da Água</h3>
            </c:otherwise>
          </c:choose>

          <form action="/parametros/save" method="post" class="mt-4">

            <c:if test="${not empty parametro}">
              <input type="hidden" name="id" value="${parametro.id}" />
            </c:if>

            <%-- Vínculo com o Tanque --%>
            <div class="mb-3">
              <label for="tanqueId" class="form-label">Tanque</label>
              <select class="form-select" id="tanqueId" name="tanqueId" required>
                <option value="">Selecione um tanque...</option>
                <c:forEach var="t" items="${tanques}">
                  <option value="${t.id}"
                    ${parametro.tanque.id == t.id ? 'selected' : ''}>
                    ${t.nome} — ${t.tipo} (${t.localizacao})
                  </option>
                </c:forEach>
              </select>
            </div>

            <div class="row">
              <div class="col-md-6 mb-3">
                <label for="temperatura" class="form-label">Temperatura (°C)</label>
                <input type="number" step="0.1" class="form-control" id="temperatura"
                       name="temperatura" value="${parametro.temperatura}" required>
                <div class="form-text">Ideal: 20°C – 28°C</div>
              </div>
              <div class="col-md-6 mb-3">
                <label for="ph" class="form-label">pH</label>
                <input type="number" step="0.1" class="form-control" id="ph"
                       name="ph" value="${parametro.ph}" required>
                <div class="form-text">Ideal: 6,5 – 7,5</div>
              </div>
            </div>

            <div class="row">
              <div class="col-md-4 mb-3">
                <label for="amonia" class="form-label">Amônia (mg/L)</label>
                <input type="number" step="0.01" class="form-control" id="amonia"
                       name="amonia" value="${parametro.amonia}" required>
                <div class="form-text">Ideal: &lt; 0,5</div>
              </div>
              <div class="col-md-4 mb-3">
                <label for="nitrito" class="form-label">Nitrito (mg/L)</label>
                <input type="number" step="0.01" class="form-control" id="nitrito"
                       name="nitrito" value="${parametro.nitrito}" required>
                <div class="form-text">Ideal: &lt; 0,3</div>
              </div>
              <div class="col-md-4 mb-3">
                <label for="oxigenio" class="form-label">Oxigênio (mg/L)</label>
                <input type="number" step="0.01" class="form-control" id="oxigenio"
                       name="oxigenio" value="${parametro.oxigenio}" required>
              </div>
            </div>

            <div class="mb-3">
              <label for="observacoes" class="form-label">Observações</label>
              <textarea class="form-control" id="observacoes" name="observacoes"
                        rows="3">${parametro.observacoes}</textarea>
            </div>

            <c:choose>
              <c:when test="${not empty parametro}">
                <button type="submit" class="btn btn-warning">Salvar Alterações</button>
              </c:when>
              <c:otherwise>
                <button type="submit" class="btn btn-primary">Registrar</button>
              </c:otherwise>
            </c:choose>
            <a href="/parametros" class="btn btn-secondary">Cancelar</a>

          </form>
        </div>

      </div>
    </div>
  </section>
</main>

<%@ include file="/templates/footer.jsp" %>