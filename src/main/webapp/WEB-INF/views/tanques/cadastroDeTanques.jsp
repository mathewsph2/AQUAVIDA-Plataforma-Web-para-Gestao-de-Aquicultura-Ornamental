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
            <c:when test="${not empty tanque}">
              <h3>Editar Tanque</h3>
            </c:when>
            <c:otherwise>
              <h3>Cadastrar Novo Tanque</h3>
            </c:otherwise>
          </c:choose>

          <form action="/tanques/save" method="post" class="mt-4">

            <c:if test="${not empty tanque}">
              <input type="hidden" name="id" value="${tanque.id}" />
            </c:if>

            <div class="mb-3">
              <label for="nome" class="form-label">Nome do Tanque</label>
              <input type="text" class="form-control" id="nome" name="nome"
                     value="${tanque.nome}" required>
            </div>

            <div class="mb-3">
              <label for="capacidade" class="form-label">Capacidade (número de peixes)</label>
              <input type="number" class="form-control" id="capacidade" name="capacidade"
                     min="1" value="${tanque.capacidade}" required>
            </div>

            <div class="mb-3">
              <label for="volume" class="form-label">Volume (litros)</label>
              <input type="number" step="0.01" class="form-control" id="volume" name="volume"
                     value="${tanque.volume}" required>
            </div>

            <div class="mb-3">
              <label for="tipo" class="form-label">Tipo</label>
              <input type="text" class="form-control" id="tipo" name="tipo"
                     placeholder="Ex: Água doce, Água salgada" value="${tanque.tipo}">
            </div>

            <div class="mb-3">
              <label for="localizacao" class="form-label">Localização</label>
              <input type="text" class="form-control" id="localizacao" name="localizacao"
                     value="${tanque.localizacao}">
            </div>

            <div class="mb-3">
              <label for="descricao" class="form-label">Descrição</label>
              <textarea class="form-control" id="descricao" name="descricao"
                        rows="3">${tanque.descricao}</textarea>
            </div>

            <div class="form-check mb-3">
              <input class="form-check-input" type="checkbox" id="ativo" name="ativo"
                     ${empty tanque || tanque.ativo ? 'checked' : ''}>
              <label class="form-check-label" for="ativo">Ativo</label>
            </div>

            <c:choose>
              <c:when test="${not empty tanque}">
                <button type="submit" class="btn btn-warning">Salvar Alterações</button>
              </c:when>
              <c:otherwise>
                <button type="submit" class="btn btn-primary">Cadastrar Tanque</button>
              </c:otherwise>
            </c:choose>
            <a href="/tanques" class="btn btn-secondary">Cancelar</a>

          </form>
        </div>

      </div>
    </div>
  </section>
</main>

<%@ include file="/templates/footer.jsp" %>