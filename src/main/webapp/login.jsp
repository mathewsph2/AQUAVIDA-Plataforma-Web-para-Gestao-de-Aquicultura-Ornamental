<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<%@ include file="/templates/header.jsp" %>

<main class="main d-flex justify-content-center align-items-center vh-100">
  <div class="card shadow p-4" style="max-width: 400px; width: 100%;">
    <h2 class="text-center mb-4">Login | AquaVida</h2>

    <!-- Mensagem de erro -->
    <c:if test="${not empty error}">
      <div class="alert alert-danger text-center">${error}</div>
    </c:if>

    <!-- Formulário integrado ao LoginController -->
    <form action="login" method="post">
      <div class="mb-3">
        <label for="email" class="form-label">Email</label>
        <div class="input-group">
          <span class="input-group-text"><i class="bi bi-person"></i></span>
          <input type="email" class="form-control" id="email" name="email" placeholder="Digite seu email" required>
        </div>
      </div>

      <div class="mb-3">
        <label for="senha" class="form-label">Senha</label>
        <div class="input-group">
          <span class="input-group-text"><i class="bi bi-lock"></i></span>
          <input type="password" class="form-control" id="senha" name="senha" placeholder="Digite sua senha" required>
        </div>
      </div>

      <button type="submit" class="btn btn-primary w-100">Entrar</button>

      
    </form>
  </div>
</main>

<%@ include file="/templates/footer.jsp" %>
