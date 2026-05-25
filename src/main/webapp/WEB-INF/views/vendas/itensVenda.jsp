<%@ include file="/templates/header.jsp" %>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>

<main class="main">
  <section id="service-details" class="service-details section">
    <div class="container">
      <div class="row gy-5">

        <div class="col-lg-4" data-aos="fade-up" data-aos-delay="100">
          <%@ include file="/templates/MenuLateralAdmin.jsp" %>
        </div>

        <div class="col-lg-8 ps-lg-5" data-aos="fade-up" data-aos-delay="200">

          <h3>
            <c:choose>
              <c:when test="${somenteLeitura}">Detalhes da Venda #${venda.id}</c:when>
              <c:otherwise>Itens da Venda #${venda.id}</c:otherwise>
            </c:choose>
          </h3>

          <p class="text-muted">
            Cliente: <strong>${venda.cliente.nome}</strong>
            &nbsp;|&nbsp;
            Pagamento: <strong>${venda.formaPagto}</strong>
            &nbsp;|&nbsp;
            Data: <strong>
              <fmt:formatDate value="${venda.dataVenda}" pattern="dd/MM/yyyy HH:mm"/>
            </strong>
          </p>

          <c:if test="${not empty venda.observacoes}">
            <p class="text-muted">Observações: ${venda.observacoes}</p>
          </c:if>

          <hr>

          <%-- Formulário — só no modo edição --%>
          <c:if test="${not somenteLeitura}">
            <div class="card mb-4">
              <div class="card-header fw-bold">Adicionar Item</div>
              <div class="card-body">
                <form action="/vendas/itens/save" method="post">
                  <input type="hidden" name="vendaId" value="${venda.id}" />

                  <div class="row">
                    <div class="col-md-6 mb-3">
                      <label for="peixeId" class="form-label">Peixe</label>
                      <select class="form-select" id="peixeId" name="peixeId"
                              required onchange="carregarTanques(this.value)">
                        <option value="">Selecione...</option>
                        <c:forEach var="p" items="${peixes}">
                          <option value="${p.id}">${p.nome} — ${p.especie}</option>
                        </c:forEach>
                      </select>
                    </div>
                    <div class="col-md-6 mb-3">
                      <label for="tanqueId" class="form-label">Tanque de Origem</label>
                      <select class="form-select" id="tanqueId" name="tanqueId" required>
                        <option value="">Selecione o peixe primeiro...</option>
                      </select>
                    </div>
                  </div>

                  <div class="row">
                    <div class="col-md-4 mb-3">
                      <label for="quantidade" class="form-label">Quantidade</label>
                      <input type="number" class="form-control" id="quantidade"
                             name="quantidade" min="1" required>
                    </div>
                    <div class="col-md-4 mb-3">
                      <label for="valorUnitario" class="form-label">Valor Unitário (R$)</label>
                      <input type="number" step="0.01" class="form-control"
                             id="valorUnitario" name="valorUnitario" min="0" required>
                    </div>
                    <div class="col-md-4 mb-3 d-flex align-items-end">
                      <button type="submit" class="btn btn-primary w-100">
                        <i class="bi bi-plus-circle"></i> Adicionar
                      </button>
                    </div>
                  </div>

                </form>
              </div>
            </div>
          </c:if>

          <%-- Tabela de itens — sempre visível --%>
          <h5>Itens da venda</h5>
          <table class="table table-striped table-hover">
            <thead class="table-dark">
              <tr>
                <th>Peixe</th>
                <th>Espécie</th>
                <th>Tanque</th>
                <th>Qtd</th>
                <th>Vlr Unit.</th>
                <th>Subtotal</th>
              </tr>
            </thead>
            <tbody>
              <c:forEach var="i" items="${itens}">
                <tr>
                  <td>${i.peixe.nome}</td>
                  <td>${i.peixe.especie}</td>
                  <td>${i.tanque.nome}</td>
                  <td>${i.quantidade}</td>
                  <td>
                    <fmt:formatNumber value="${i.valorUnitario}"
                                      type="currency" currencySymbol="R$"/>
                  </td>
                  <td>
                    <fmt:formatNumber value="${i.subtotal}"
                                      type="currency" currencySymbol="R$"/>
                  </td>
                </tr>
              </c:forEach>
              <c:if test="${empty itens}">
                <tr>
                  <td colspan="6" class="text-center text-muted">
                    Nenhum item adicionado ainda.
                  </td>
                </tr>
              </c:if>
            </tbody>
            <c:if test="${not empty itens}">
              <tfoot>
                <tr class="table-dark">
                  <td colspan="5" class="text-end fw-bold">Total da Venda:</td>
                  <td class="fw-bold">
                    <fmt:formatNumber value="${venda.valorTotal}"
                                      type="currency" currencySymbol="R$"/>
                  </td>
                </tr>
              </tfoot>
            </c:if>
          </table>

          <div class="mt-3 d-flex gap-2">
            <c:choose>
              <c:when test="${somenteLeitura}">
                <a href="/vendas" class="btn btn-secondary">
                  <i class="bi bi-arrow-left"></i> Voltar ao Histórico
                </a>
              </c:when>
              <c:otherwise>
                <a href="/vendas" class="btn btn-success">
                  <i class="bi bi-check-circle"></i> Finalizar Venda
                </a>
              </c:otherwise>
            </c:choose>
          </div>

        </div>
      </div>
    </div>
  </section>
</main>

<%-- Script: carrega tanques dinamicamente ao selecionar o peixe --%>
<script>
function carregarTanques(peixeId) {
  const selectTanque = document.getElementById('tanqueId');
  selectTanque.innerHTML = '<option value="">Carregando...</option>';

  if (!peixeId) {
    selectTanque.innerHTML = '<option value="">Selecione o peixe primeiro...</option>';
    return;
  }

  fetch('/vendas/itens/tanques?peixeId=' + peixeId)
    .then(res => res.json())
    .then(tanques => {
      selectTanque.innerHTML = '<option value="">Selecione o tanque...</option>';
      if (tanques.length === 0) {
        selectTanque.innerHTML = '<option value="">Nenhum tanque disponível</option>';
        return;
      }
      tanques.forEach(t => {
        const opt = document.createElement('option');
        opt.value = t.id;
        opt.textContent = t.nome + ' (' + t.ocupacao + ' disponíveis)';
        selectTanque.appendChild(opt);
      });
    })
    .catch(() => {
      selectTanque.innerHTML = '<option value="">Erro ao carregar tanques</option>';
    });
}
</script>

<%@ include file="/templates/footer.jsp" %>