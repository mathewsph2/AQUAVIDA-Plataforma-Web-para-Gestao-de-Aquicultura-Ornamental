<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page isErrorPage="true" %>
<%@ include file="/templates/header.jsp" %>

<main class="main">
  <section class="service-details section">
    <div class="container">
      <div class="row justify-content-center text-center py-5">
        <div class="col-lg-6">
          <h1 style="font-size: 6rem; font-weight: 700; color: var(--accent-color);">404</h1>
          <h3>Página não encontrada</h3>
          <p class="text-muted mt-3">
            A página que você tentou acessar não existe ou não está disponível.
          </p>
          <a href="javascript:history.back()" class="btn btn-secondary me-2">
            <i class="bi bi-arrow-left"></i> Voltar
          </a>
          
          
        </div>
      </div>
    </div>
  </section>
</main>

<%@ include file="/templates/footer.jsp" %>