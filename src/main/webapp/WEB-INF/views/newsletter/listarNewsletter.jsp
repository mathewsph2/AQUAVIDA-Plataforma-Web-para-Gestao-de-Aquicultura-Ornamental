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
          <h3>Inscritos na Newsletter</h3>

          <table class="table table-striped table-hover mt-4">
            <thead class="table-dark">
              <tr>
                <th>E-mail</th>
                <th>Data de Cadastro</th>
                <th>Ações</th>
              </tr>
            </thead>
            <tbody>
              <c:forEach var="n" items="${inscritos}">
                <tr>
                  <td>${n.email}</td>
                  <td>
                    <fmt:formatDate value="${n.dataHoraCadastro}"
                                    pattern="dd/MM/yyyy HH:mm"/>
                  </td>
                  <td>
                    <a href="/newsletter/delete?email=${n.email}"
                       class="btn btn-sm btn-danger"
                       onclick="return confirm('Remover ${n.email} da newsletter?')">
                      Remover
                    </a>
                  </td>
                </tr>
              </c:forEach>
              <c:if test="${empty inscritos}">
                <tr>
                  <td colspan="3" class="text-center text-muted">
                    Nenhum inscrito encontrado.
                  </td>
                </tr>
              </c:if>
            </tbody>
          </table>

          <p class="text-muted small mt-2">
            Total de inscritos: <strong>${inscritos.size()}</strong>
          </p>
        </div>

      </div>
    </div>
  </section>
</main>

<%@ include file="/templates/footer.jsp" %>