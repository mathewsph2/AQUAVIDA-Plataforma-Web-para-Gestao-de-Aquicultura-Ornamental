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

          <%-- Título muda conforme contexto --%>
          <c:choose>
            <c:when test="${not empty peixe}">
              <h3>Editar Peixe</h3>
            </c:when>
            <c:otherwise>
              <h3>Cadastrar Novo Peixe</h3>
            </c:otherwise>
          </c:choose>

          <form action="/peixes/save" method="post" class="mt-4">

            <%-- Hidden id: só enviado na edição --%>
            <c:if test="${not empty peixe}">
              <input type="hidden" name="id" value="${peixe.id}" />
            </c:if>

            <div class="mb-3">
              <label for="nome" class="form-label">Nome do Peixe</label>
              <input type="text" class="form-control" id="nome" name="nome"
                     value="${peixe.nome}" required>
            </div>

            <div class="mb-3">
              <label for="especie" class="form-label">Espécie</label>
              <input type="text" class="form-control" id="especie" name="especie"
                     value="${peixe.especie}" required>
            </div>

            <div class="mb-3">
              <label for="porte" class="form-label">Porte</label>
              <select class="form-select" id="porte" name="porte" required>
                <option value="">Selecione...</option>
                <option value="Pequeno" ${peixe.porte == 'Pequeno' ? 'selected' : ''}>Pequeno</option>
                <option value="Médio"   ${peixe.porte == 'Médio'   ? 'selected' : ''}>Médio</option>
                <option value="Grande"  ${peixe.porte == 'Grande'  ? 'selected' : ''}>Grande</option>
              </select>
            </div>

            <div class="mb-3">
              <label for="comportamento" class="form-label">Comportamento</label>
              <textarea class="form-control" id="comportamento" name="comportamento"
                        rows="3">${peixe.comportamento}</textarea>
            </div>

            <c:choose>
              <c:when test="${not empty peixe}">
                <button type="submit" class="btn btn-warning">Salvar Alterações</button>
              </c:when>
              <c:otherwise>
                <button type="submit" class="btn btn-primary">Cadastrar Peixe</button>
              </c:otherwise>
            </c:choose>
            <a href="/peixes" class="btn btn-secondary">Cancelar</a>

          </form>
        </div>

      </div>
    </div>
  </section>
</main>

<%@ include file="/templates/footer.jsp" %>