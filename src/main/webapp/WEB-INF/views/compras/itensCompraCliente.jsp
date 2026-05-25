<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="br.com.matheus.dao.ItemVendaDAO" %>
<%@ page import="br.com.matheus.dao.VendaDAO" %>
<%@ page import="br.com.matheus.model.Cliente" %>
<%@ page import="br.com.matheus.model.Venda" %>
<%@ page import="br.com.matheus.model.ItemVenda" %>
<%@ page import="java.util.List" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>

<%@ include file="/templates/header.jsp" %>

<%
    Cliente clienteLogado = (Cliente) session.getAttribute("cliente");
    int vendaId = Integer.parseInt(request.getParameter("vendaId"));
    Venda venda = new VendaDAO().buscarId(vendaId);

    // Segurança: garante que a venda pertence ao cliente logado
    if (venda == null || venda.getCliente().getId() != clienteLogado.getId()) {
        response.sendRedirect("listarCompraCliente.jsp");
        return;
    }

    List<ItemVenda> itens = new ItemVendaDAO().buscarPorVenda(vendaId);
    request.setAttribute("venda", venda);
    request.setAttribute("itens", itens);
%>

<main class="main">
  <section id="service-details" class="service-details section">
    <div class="container">
      <div class="row gy-5">

        <!-- Menu Lateral Cliente -->
        <div class="col-lg-4" data-aos="fade-up" data-aos-delay="100">
          <%@ include file="/templates/MenuLateralCliente.jsp" %>
        </div>

        <!-- Detalhes da compra -->
        <div class="col-lg-8 ps-lg-5" data-aos="fade-up" data-aos-delay="200">
          <h3>Detalhes do Pedido #${venda.id}</h3>
          <p class="text-muted">
            Data:
            <strong>
              <fmt:formatDate value="${venda.dataVenda}"
                              pattern="dd/MM/yyyy HH:mm"/>
            </strong>
            &nbsp;|&nbsp;
            Pagamento: <strong>${venda.formaPagto}</strong>
          </p>

          <c:if test="${not empty venda.observacoes}">
            <p class="text-muted">Observações: ${venda.observacoes}</p>
          </c:if>

          <hr>

          <table class="table table-striped table-hover">
            <thead class="table-dark">
              <tr>
                <th>Peixe</th>
                <th>Espécie</th>
                <th>Quantidade</th>
                <th>Vlr Unit.</th>
                <th>Subtotal</th>
              </tr>
            </thead>
            <tbody>
              <c:forEach var="i" items="${itens}">
                <tr>
                  <td>${i.peixe.nome}</td>
                  <td>${i.peixe.especie}</td>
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
                  <td colspan="5" class="text-center text-muted">
                    Nenhum item encontrado.
                  </td>
                </tr>
              </c:if>
            </tbody>
            <c:if test="${not empty itens}">
              <tfoot>
                <tr class="table-dark">
                  <td colspan="4" class="text-end fw-bold">Total:</td>
                  <td class="fw-bold">
                    <fmt:formatNumber value="${venda.valorTotal}"
                                      type="currency" currencySymbol="R$"/>
                  </td>
                </tr>
              </tfoot>
            </c:if>
          </table>

          <a href="listarCompraCliente.jsp" class="btn btn-secondary mt-3">
            <i class="bi bi-arrow-left"></i> Voltar às minhas compras
          </a>

        </div>
      </div>
    </div>
  </section>
</main>

<%@ include file="/templates/footer.jsp" %>