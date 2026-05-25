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
            <c:when test="${not empty usuario}">
              <h3>Editar Usuário</h3>
            </c:when>
            <c:otherwise>
              <h3>Cadastrar Usuário</h3>
            </c:otherwise>
          </c:choose>

          <form action="/usuarios/save" method="post" class="mt-4">

            <c:if test="${not empty usuario}">
              <input type="hidden" name="id" value="${usuario.id}" />
            </c:if>

            <div class="mb-3">
              <label for="nome" class="form-label">Nome</label>
              <input type="text" class="form-control" id="nome" name="nome"
                     value="${usuario.nome}" required>
            </div>

            <div class="mb-3">
              <label for="email" class="form-label">Email</label>
              <input type="email" class="form-control" id="email" name="email"
                     value="${usuario.email}" required>
            </div>

            <div class="mb-3">
              <label for="senha" class="form-label">Senha</label>
              <input type="password" class="form-control" id="senha" name="senha"
                     <c:if test="${empty usuario}">required</c:if>>
              <c:if test="${not empty usuario}">
                <div class="form-text">Deixe em branco para manter a senha atual.</div>
              </c:if>
            </div>

            <div class="mb-3">
              <label for="perfil" class="form-label">Perfil</label>
              <select class="form-select" id="perfil" name="perfil" required>
                <option value="ADMIN"
                  ${usuario.perfil == 'ADMIN' ? 'selected' : ''}>Admin</option>
                <option value="FUNCIONARIO"
                  ${usuario.perfil == 'FUNCIONARIO' ? 'selected' : ''}>Funcionário</option>
                <option value="OPERADOR"
                  ${usuario.perfil == 'OPERADOR' ? 'selected' : ''}>Operador</option>
              </select>
            </div>

            <c:choose>
              <c:when test="${not empty usuario}">
                <button type="submit" class="btn btn-warning">Salvar Alterações</button>
              </c:when>
              <c:otherwise>
                <button type="submit" class="btn btn-primary">Cadastrar</button>
              </c:otherwise>
            </c:choose>
            <a href="/usuarios" class="btn btn-secondary">Cancelar</a>

          </form>
        </div>

      </div>
    </div>
  </section>
</main>

<%@ include file="/templates/footer.jsp" %>