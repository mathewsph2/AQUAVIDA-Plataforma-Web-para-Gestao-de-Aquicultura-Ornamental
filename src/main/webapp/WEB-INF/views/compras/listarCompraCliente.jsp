<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="br.com.matheus.dao.VendaDAO" %>
<%@ page import="br.com.matheus.model.Cliente" %>
<%@ page import="br.com.matheus.model.Venda" %>
<%@ page import="java.util.List" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>

<%@ include file="/templates/header.jsp" %>

<%
    Cliente clienteLogado = (Cliente) session.getAttribute("cliente");
    List<Venda> vendas = new VendaDAO().buscarPorCliente(clienteLogado.getId());
    request.setAttribute("vendas", vendas);
%>

<main class="main">
  <section id="service-details" class="service-details section">
    <div class="container">
      <div class="row gy-5">

        <!-- Menu Lateral Cliente -->
        <div class="col-lg-4" data-aos="fade-up" data-aos-delay="100">
          <%@ include file="/templates/MenuLateralCliente.jsp" %>
        </div>

        <!-- Listagem de Compras -->
        <div class="col-lg-8 ps-lg-5" data-aos="fade-up" data-aos-delay="200">
          <h3>Minhas Compras</h3>
          <p class="text-muted">
            Olá, <strong><%= clienteLogado.getNome() %></strong>!
            Aqui estão seus pedidos.
          </p>

          <table class="table table-striped table-hover mt-4">
            <thead class="table-dark">
              <tr>
                <th>#</th>
                <th>Data</th>
                <th>Pagamento</th>
                <th>Total</th>
                <th>Detalhes</th>
              </tr>
            </thead>
            <tbody>
              <c:forEach var="v" items="${vendas}">
                <tr>
                  <td>${v.id}</td>
                  <td>
                    <fmt:formatDate value="${v.dataVenda}"
                                    pattern="dd/MM/yyyy HH:mm"/>
                  </td>
                  <td>${v.formaPagto}</td>
                  <td>
                    <fmt:formatNumber value="${v.valorTotal}"
                                      type="currency" currencySymbol="R$"/>
                  </td>
                  <td>
                    <a href="itensCompraCliente.jsp?vendaId=${v.id}"
                       class="btn btn-sm btn-outline-primary">
                      Ver itens
                    </a>
                  </td>
                </tr>
              </c:forEach>
              <c:if test="${empty vendas}">
                <tr>
                  <td colspan="5" class="text-center text-muted">
                    Você ainda não possui compras registradas.
                  </td>
                </tr>
              </c:if>
            </tbody>
          </table>
        </div>

      </div>
    </div>
  </section>
</main>

<%@ include file="/templates/footer.jsp" %>