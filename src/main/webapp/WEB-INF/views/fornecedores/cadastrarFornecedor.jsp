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
            <c:when test="${not empty fornecedor}">
              <h3>Editar Fornecedor</h3>
            </c:when>
            <c:otherwise>
              <h3>Cadastrar Fornecedor</h3>
            </c:otherwise>
          </c:choose>

          <form action="/fornecedores/save" method="post" class="mt-4">

            <c:if test="${not empty fornecedor}">
              <input type="hidden" name="id" value="${fornecedor.id}" />
            </c:if>

            <div class="mb-3">
              <label for="nome" class="form-label">Nome</label>
              <input type="text" class="form-control" id="nome" name="nome"
                     value="${fornecedor.nome}" required>
            </div>

            <div class="mb-3">
              <label for="cnpjCpf" class="form-label">CNPJ/CPF</label>
              <input type="text" class="form-control" id="cnpjCpf" name="cnpjCpf"
                     value="${fornecedor.cnpjCpf}">
            </div>

            <div class="mb-3">
              <label for="email" class="form-label">Email</label>
              <input type="email" class="form-control" id="email" name="email"
                     value="${fornecedor.email}">
            </div>

            <div class="mb-3">
              <label for="telefone" class="form-label">Telefone</label>
              <input type="text" class="form-control" id="telefone" name="telefone"
                     value="${fornecedor.telefone}">
            </div>

            <div class="mb-3">
              <label for="endereco" class="form-label">Endereço</label>
              <input type="text" class="form-control" id="endereco" name="endereco"
                     value="${fornecedor.endereco}">
            </div>

            <c:choose>
              <c:when test="${not empty fornecedor}">
                <button type="submit" class="btn btn-warning">Salvar Alterações</button>
              </c:when>
              <c:otherwise>
                <button type="submit" class="btn btn-primary">Cadastrar</button>
              </c:otherwise>
            </c:choose>
            <a href="/fornecedores" class="btn btn-secondary">Cancelar</a>

          </form>
        </div>

      </div>
    </div>
  </section>
</main>

<%@ include file="/templates/footer.jsp" %>