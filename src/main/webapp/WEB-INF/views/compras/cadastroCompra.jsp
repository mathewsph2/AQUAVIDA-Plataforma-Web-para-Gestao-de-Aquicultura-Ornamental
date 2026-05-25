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
          <h3>Nova Entrada de Peixes</h3>
          <p class="text-muted">Etapa 1 de 2 — Dados da compra</p>

          <form action="/compras/save" method="post" class="mt-4">

            <div class="mb-3">
              <label for="fornecedorId" class="form-label">Fornecedor</label>
              <select class="form-select" id="fornecedorId" name="fornecedorId" required>
                <option value="">Selecione um fornecedor...</option>
                <c:forEach var="f" items="${fornecedores}">
                  <option value="${f.id}">${f.nome} — ${f.cnpjCpf}</option>
                </c:forEach>
              </select>
            </div>

            <div class="mb-3">
              <label for="formaPagto" class="form-label">Forma de Pagamento</label>
              <select class="form-select" id="formaPagto" name="formaPagto" required>
                <option value="">Selecione...</option>
                <option value="Dinheiro">Dinheiro</option>
                <option value="Pix">Pix</option>
                <option value="Boleto">Boleto</option>
                <option value="Cartão de Crédito">Cartão de Crédito</option>
                <option value="Cartão de Débito">Cartão de Débito</option>
                <option value="Transferência">Transferência</option>
              </select>
            </div>

            <div class="mb-3">
              <label for="observacoes" class="form-label">Observações</label>
              <textarea class="form-control" id="observacoes" name="observacoes" rows="3"></textarea>
            </div>

            <button type="submit" class="btn btn-primary">Avançar para Itens →</button>
            <a href="/compras" class="btn btn-secondary">Cancelar</a>

          </form>
        </div>

      </div>
    </div>
  </section>
</main>

<%@ include file="/templates/footer.jsp" %>