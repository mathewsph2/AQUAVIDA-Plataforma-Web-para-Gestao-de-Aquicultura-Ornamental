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

          <%-- Cabeçalho da compra --%>
          <h3>
            <c:choose>
              <c:when test="${somenteLeitura}">
                Detalhes da Compra #${compra.id}
              </c:when>
              <c:otherwise>
                Itens da Compra #${compra.id}
              </c:otherwise>
            </c:choose>
          </h3>

          <p class="text-muted">
            Fornecedor: <strong>${compra.fornecedor.nome}</strong>
            &nbsp;|&nbsp;
            Pagamento: <strong>${compra.formaPagto}</strong>
            &nbsp;|&nbsp;
            Data: <strong>
              <fmt:formatDate value="${compra.dataCompra}" pattern="dd/MM/yyyy HH:mm"/>
            </strong>
          </p>

          <c:if test="${not empty compra.observacoes}">
            <p class="text-muted">Observações: ${compra.observacoes}</p>
          </c:if>

          <hr>

          <%-- Formulário para adicionar item — só aparece no modo edição --%>
          <c:if test="${not somenteLeitura}">
            <div class="card mb-4">
              <div class="card-header fw-bold">Adicionar Item</div>
              <div class="card-body">
                <form action="/compras/itens/save" method="post">
                  <input type="hidden" name="compraId" value="${compra.id}" />

                  <div class="row">
                    <div class="col-md-6 mb-3">
                      <label for="peixeId" class="form-label">Peixe</label>
                      <select class="form-select" id="peixeId" name="peixeId" required>
                        <option value="">Selecione...</option>
                        <c:forEach var="p" items="${peixes}">
                          <option value="${p.id}">${p.nome} — ${p.especie}</option>
                        </c:forEach>
                      </select>
                    </div>
                    <div class="col-md-6 mb-3">
                      <label for="tanqueId" class="form-label">Tanque de Destino</label>
                      <select class="form-select" id="tanqueId" name="tanqueId" required>
                        <option value="">Selecione...</option>
                        <c:forEach var="t" items="${tanques}">
                          <option value="${t.id}" ${t.estaLotado() ? 'disabled' : ''}>
                            ${t.nome} (${t.ocupacao}/${t.capacidade})
                            ${t.estaLotado() ? '— LOTADO' : ''}
                          </option>
                        </c:forEach>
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
          <h5>Itens da compra</h5>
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
                  <td colspan="5" class="text-end fw-bold">Total da Compra:</td>
                  <td class="fw-bold">
                    <fmt:formatNumber value="${compra.valorTotal}"
                                      type="currency" currencySymbol="R$"/>
                  </td>
                </tr>
              </tfoot>
            </c:if>
          </table>

          <%-- Ações — variam conforme o modo --%>
          <div class="mt-3 d-flex gap-2">
            <c:choose>
              <c:when test="${somenteLeitura}">
                <a href="/compras" class="btn btn-secondary">
                  <i class="bi bi-arrow-left"></i> Voltar ao Histórico
                </a>
              </c:when>
              <c:otherwise>
                <a href="/compras" class="btn btn-success">
                  <i class="bi bi-check-circle"></i> Finalizar Compra
                </a>
              </c:otherwise>
            </c:choose>
          </div>

        </div>
      </div>
    </div>
  </section>
</main>

<%@ include file="/templates/footer.jsp" %>