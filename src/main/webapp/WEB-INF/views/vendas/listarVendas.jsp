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
          <h3>Histórico de Vendas</h3>

          <table class="table table-striped table-hover mt-4">
            <thead class="table-dark">
              <tr>
                <th>#</th>
                <th>Data</th>
                <th>Cliente</th>
                <th>Pagamento</th>
                <th>Total</th>
                <th>Itens</th>
              </tr>
            </thead>
            <tbody>
              <c:forEach var="v" items="${vendas}">
                <tr>
                  <td>${v.id}</td>
                  <td>
                    <fmt:formatDate value="${v.dataVenda}" pattern="dd/MM/yyyy HH:mm"/>
                  </td>
                  <td>${v.cliente.nome}</td>
                  <td>${v.formaPagto}</td>
                  <td>
                    <fmt:formatNumber value="${v.valorTotal}"
                                      type="currency" currencySymbol="R$"/>
                  </td>
                  <td>
                    <a href="/vendas/itens?vendaId=${v.id}&ver=1"
                       class="btn btn-sm btn-outline-primary">Ver itens</a>
                  </td>
                </tr>
              </c:forEach>
              <c:if test="${empty vendas}">
                <tr>
                  <td colspan="6" class="text-center text-muted">
                    Nenhuma venda registrada.
                  </td>
                </tr>
              </c:if>
            </tbody>
          </table>

          <a href="/vendas/new" class="btn btn-primary mt-3">Nova Venda</a>
        </div>

      </div>
    </div>
  </section>
</main>

<%@ include file="/templates/footer.jsp" %>