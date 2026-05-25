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
          <h3>Registrar Reprodução</h3>
          <p class="text-muted">Selecione o tanque para ver os peixes disponíveis</p>

          <form action="/reproducoes/selecionar" method="get" class="mt-4">
            <div class="mb-3">
              <label for="tanqueId" class="form-label">Tanque</label>
              <select class="form-select" id="tanqueId" name="tanqueId" required>
                <option value="">Selecione...</option>
                <c:forEach var="t" items="${tanques}">
                  <option value="${t.id}">
                    ${t.nome} — ${t.ocupacao}/${t.capacidade} peixes
                    (${t.tipo})
                  </option>
                </c:forEach>
              </select>
            </div>

            <button type="submit" class="btn btn-primary">
              Ver peixes do tanque →
            </button>
            <a href="/reproducoes" class="btn btn-secondary">Cancelar</a>
          </form>
        </div>

      </div>
    </div>
  </section>
</main>

<%@ include file="/templates/footer.jsp" %>