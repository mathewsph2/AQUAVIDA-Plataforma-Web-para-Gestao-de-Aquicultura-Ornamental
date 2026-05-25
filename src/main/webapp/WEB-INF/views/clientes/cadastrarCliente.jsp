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
            <c:when test="${not empty cliente}">
              <h3>Editar Cliente</h3>
            </c:when>
            <c:otherwise>
              <h3>Cadastrar Cliente</h3>
            </c:otherwise>
          </c:choose>

          <form action="/clientes/save" method="post" class="mt-4">

            <c:if test="${not empty cliente}">
              <input type="hidden" name="id" value="${cliente.id}" />
            </c:if>

            <div class="mb-3">
              <label for="nome" class="form-label">Nome</label>
              <input type="text" class="form-control" id="nome" name="nome"
                     value="${cliente.nome}" required>
            </div>

            <div class="mb-3">
              <label for="email" class="form-label">Email</label>
              <input type="email" class="form-control" id="email" name="email"
                     value="${cliente.email}" required>
            </div>

            <div class="mb-3">
              <label for="senha" class="form-label">Senha</label>
              <input type="password" class="form-control" id="senha" name="senha"
                     <c:if test="${empty cliente}">required</c:if>>
              <c:if test="${not empty cliente}">
                <div class="form-text">Deixe em branco para manter a senha atual.</div>
              </c:if>
            </div>

            <div class="mb-3">
              <label for="tipo" class="form-label">Tipo de Cliente</label>
              <select class="form-select" id="tipo" name="tipo" required>
                <option value="DOMESTICO" ${cliente.tipo == 'DOMESTICO' ? 'selected' : ''}>
                  Doméstico
                </option>
                <option value="LOJISTA" ${cliente.tipo == 'LOJISTA' ? 'selected' : ''}>
                  Lojista
                </option>
              </select>
            </div>

            <div class="mb-3">
              <label for="cpfCnpj" class="form-label">CPF/CNPJ</label>
              <input type="text" class="form-control" id="cpfCnpj" name="cpfCnpj"
                     value="${cliente.cpfCnpj}">
            </div>

            <div class="mb-3">
              <label for="telefone" class="form-label">Telefone</label>
              <input type="text" class="form-control" id="telefone" name="telefone"
                     value="${cliente.telefone}">
            </div>

            <div class="mb-3">
              <label for="endereco" class="form-label">Endereço</label>
              <input type="text" class="form-control" id="endereco" name="endereco"
                     value="${cliente.endereco}">
            </div>

            <c:choose>
              <c:when test="${not empty cliente}">
                <button type="submit" class="btn btn-warning">Salvar Alterações</button>
              </c:when>
              <c:otherwise>
                <button type="submit" class="btn btn-primary">Cadastrar</button>
              </c:otherwise>
            </c:choose>
            <a href="/clientes" class="btn btn-secondary">Cancelar</a>

          </form>
        </div>

      </div>
    </div>
  </section>
</main>

<%@ include file="/templates/footer.jsp" %>