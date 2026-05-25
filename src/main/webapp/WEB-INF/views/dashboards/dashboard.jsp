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
          <h3>Dashboard</h3>

          <%-- KPIs gerais --%>
          <div class="row g-3 mb-4">
            <div class="col-6 col-md-3">
              <div class="p-3 rounded-3 bg-light text-center">
                <div class="text-muted small">Espécies</div>
                <div class="fs-4 fw-500">${totalPeixes}</div>
              </div>
            </div>
            <div class="col-6 col-md-3">
              <div class="p-3 rounded-3 bg-light text-center">
                <div class="text-muted small">Tanques</div>
                <div class="fs-4 fw-500">${totalTanques}</div>
              </div>
            </div>
            <div class="col-6 col-md-3">
              <div class="p-3 rounded-3 bg-light text-center">
                <div class="text-muted small">Clientes</div>
                <div class="fs-4 fw-500">${totalClientes}</div>
              </div>
            </div>
            <div class="col-6 col-md-3">
              <div class="p-3 rounded-3 bg-light text-center">
                <div class="text-muted small">Vendas do mês</div>
                <div class="fs-4 fw-500">
                  <fmt:formatNumber value="${totalVendasMes}"
                                    type="currency" currencySymbol="R$"/>
                </div>
              </div>
            </div>
          </div>

          <%-- Alertas --%>
          <c:if test="${not empty tanquesCriticos or not empty parametrosAlerta}">
            <h5 class="mt-4 mb-3">
              <i class="bi bi-exclamation-triangle-fill text-danger"></i>
              Alertas
            </h5>
            <div class="mb-4">
              <c:forEach var="t" items="${tanquesCriticos}">
                <div class="alert alert-danger py-2 mb-2">
                  <i class="bi bi-box-seam"></i>
                  Tanque <strong>${t.nome}</strong> está em
                  <strong>${t.ocupacao}/${t.capacidade}</strong> peixes
                  — capacidade crítica
                  (${Math.round(t.ocupacao * 100.0 / t.capacidade)}%)
                </div>
              </c:forEach>
              <c:forEach var="t" items="${tanquesAtencao}">
                <div class="alert alert-warning py-2 mb-2">
                  <i class="bi bi-box-seam"></i>
                  Tanque <strong>${t.nome}</strong> em atenção:
                  ${t.ocupacao}/${t.capacidade} peixes
                </div>
              </c:forEach>
              <c:forEach var="p" items="${parametrosAlerta}">
                <div class="alert alert-warning py-2 mb-2">
                  <i class="bi bi-droplet-fill"></i>
                  Parâmetros fora do ideal no tanque
                  <strong>${p.tanque.nome}</strong>
                  — temp: ${p.temperatura}°C | pH: ${p.ph}
                  | amônia: ${p.amonia} | nitrito: ${p.nitrito}
                </div>
              </c:forEach>
            </div>
          </c:if>

          <%-- Lotação dos tanques --%>
          <h5 class="mt-4 mb-3">Lotação dos tanques</h5>
          <div class="card mb-4">
            <div class="card-body">
              <c:forEach var="t" items="${tanques}">
                <c:if test="${t.capacidade > 0}">
                  <c:set var="pct"
                         value="${Math.round(t.ocupacao * 100.0 / t.capacidade)}"/>
                  <div class="mb-3">
                    <div class="d-flex justify-content-between mb-1">
                      <span class="small fw-500">${t.nome}</span>
                      <span class="small text-muted">
                        ${t.ocupacao}/${t.capacidade}
                        <c:choose>
                          <c:when test="${pct >= 80}">
                            <span class="badge bg-danger">${pct}%</span>
                          </c:when>
                          <c:when test="${pct >= 60}">
                            <span class="badge bg-warning text-dark">${pct}%</span>
                          </c:when>
                          <c:otherwise>
                            <span class="badge bg-success">${pct}%</span>
                          </c:otherwise>
                        </c:choose>
                      </span>
                    </div>
                    <div class="progress" style="height:8px">
                      <c:choose>
                        <c:when test="${pct >= 80}">
                          <div class="progress-bar bg-danger"
                               style="width:${pct}%"></div>
                        </c:when>
                        <c:when test="${pct >= 60}">
                          <div class="progress-bar bg-warning"
                               style="width:${pct}%"></div>
                        </c:when>
                        <c:otherwise>
                          <div class="progress-bar bg-success"
                               style="width:${pct}%"></div>
                        </c:otherwise>
                      </c:choose>
                    </div>
                  </div>
                </c:if>
              </c:forEach>
              <c:if test="${empty tanques}">
                <p class="text-muted text-center mb-0">Nenhum tanque cadastrado.</p>
              </c:if>
            </div>
          </div>

          <%-- Último parâmetro registrado --%>
          <h5 class="mt-4 mb-3">Último parâmetro registrado</h5>
          <div class="card mb-4">
            <div class="card-body">
              <c:choose>
                <c:when test="${not empty ultimoParametro}">
                  <p class="text-muted small mb-3">
                    Tanque: <strong>${ultimoParametro.tanque.nome}</strong>
                    &nbsp;|&nbsp;
                    <fmt:formatDate value="${ultimoParametro.dataHora}"
                                    pattern="dd/MM/yyyy HH:mm"/>
                  </p>
                  <div class="row g-2">
                    <div class="col-6 col-md-4">
                      <div class="p-2 rounded bg-light text-center">
                        <div class="text-muted small">Temperatura</div>
                        <div class="fw-500">${ultimoParametro.temperatura}°C</div>
                        <c:choose>
                          <c:when test="${ultimoParametro.temperatura < 20 or ultimoParametro.temperatura > 28}">
                            <span class="badge bg-danger">fora</span>
                          </c:when>
                          <c:otherwise>
                            <span class="badge bg-success">ok</span>
                          </c:otherwise>
                        </c:choose>
                      </div>
                    </div>
                    <div class="col-6 col-md-4">
                      <div class="p-2 rounded bg-light text-center">
                        <div class="text-muted small">pH</div>
                        <div class="fw-500">${ultimoParametro.ph}</div>
                        <c:choose>
                          <c:when test="${ultimoParametro.ph < 6.5 or ultimoParametro.ph > 7.5}">
                            <span class="badge bg-danger">fora</span>
                          </c:when>
                          <c:otherwise>
                            <span class="badge bg-success">ok</span>
                          </c:otherwise>
                        </c:choose>
                      </div>
                    </div>
                    <div class="col-6 col-md-4">
                      <div class="p-2 rounded bg-light text-center">
                        <div class="text-muted small">Amônia</div>
                        <div class="fw-500">${ultimoParametro.amonia} mg/L</div>
                        <c:choose>
                          <c:when test="${ultimoParametro.amonia > 0.5}">
                            <span class="badge bg-danger">fora</span>
                          </c:when>
                          <c:otherwise>
                            <span class="badge bg-success">ok</span>
                          </c:otherwise>
                        </c:choose>
                      </div>
                    </div>
                    <div class="col-6 col-md-4">
                      <div class="p-2 rounded bg-light text-center">
                        <div class="text-muted small">Nitrito</div>
                        <div class="fw-500">${ultimoParametro.nitrito} mg/L</div>
                        <c:choose>
                          <c:when test="${ultimoParametro.nitrito > 0.3}">
                            <span class="badge bg-danger">fora</span>
                          </c:when>
                          <c:otherwise>
                            <span class="badge bg-success">ok</span>
                          </c:otherwise>
                        </c:choose>
                      </div>
                    </div>
                    <div class="col-6 col-md-4">
                      <div class="p-2 rounded bg-light text-center">
                        <div class="text-muted small">Oxigênio</div>
                        <div class="fw-500">${ultimoParametro.oxigenio} mg/L</div>
                      </div>
                    </div>
                  </div>
                </c:when>
                <c:otherwise>
                  <p class="text-muted text-center mb-0">
                    Nenhum parâmetro registrado ainda.
                  </p>
                </c:otherwise>
              </c:choose>
            </div>
          </div>

          <%-- Reproduções recentes --%>
          <h5 class="mt-4 mb-3">Reproduções recentes</h5>
          <div class="card mb-4">
            <div class="card-body p-0">
              <table class="table table-sm mb-0">
                <thead class="table-dark">
                  <tr>
                    <th>Data</th>
                    <th>Tanque</th>
                    <th>Peixe</th>
                    <th>Filhotes</th>
                  </tr>
                </thead>
                <tbody>
                  <c:forEach var="r" items="${ultimasReproducoes}">
                    <tr>
                      <td>
                        <fmt:formatDate value="${r.dataReproducao}"
                                        pattern="dd/MM HH:mm"/>
                      </td>
                      <td>${r.tanque.nome}</td>
                      <td>${r.peixe.nome}</td>
                      <td>
                        <span class="badge bg-success">
                          +${r.quantidadeSobreviventes}
                        </span>
                      </td>
                    </tr>
                  </c:forEach>
                  <c:if test="${empty ultimasReproducoes}">
                    <tr>
                      <td colspan="4" class="text-center text-muted">
                        Nenhuma reprodução registrada.
                      </td>
                    </tr>
                  </c:if>
                </tbody>
              </table>
            </div>
          </div>

          <%-- Últimas vendas e compras lado a lado --%>
          <div class="row g-3 mb-4">

            <div class="col-md-6">
              <h5 class="mb-3">Últimas vendas</h5>
              <div class="card">
                <div class="card-body p-0">
                  <table class="table table-sm mb-0">
                    <thead class="table-dark">
                      <tr>
                        <th>Cliente</th>
                        <th>Total</th>
                        <th>Data</th>
                      </tr>
                    </thead>
                    <tbody>
                      <c:forEach var="v" items="${ultimasVendas}">
                        <tr>
                          <td>${v.cliente.nome}</td>
                          <td>
                            <fmt:formatNumber value="${v.valorTotal}"
                                              type="currency"
                                              currencySymbol="R$"/>
                          </td>
                          <td>
                            <fmt:formatDate value="${v.dataVenda}"
                                            pattern="dd/MM"/>
                          </td>
                        </tr>
                      </c:forEach>
                      <c:if test="${empty ultimasVendas}">
                        <tr>
                          <td colspan="3" class="text-center text-muted">
                            Sem vendas.
                          </td>
                        </tr>
                      </c:if>
                    </tbody>
                  </table>
                </div>
              </div>
            </div>

            <div class="col-md-6">
              <h5 class="mb-3">Últimas compras</h5>
              <div class="card">
                <div class="card-body p-0">
                  <table class="table table-sm mb-0">
                    <thead class="table-dark">
                      <tr>
                        <th>Fornecedor</th>
                        <th>Total</th>
                        <th>Data</th>
                      </tr>
                    </thead>
                    <tbody>
                      <c:forEach var="c" items="${ultimasCompras}">
                        <tr>
                          <td>${c.fornecedor.nome}</td>
                          <td>
                            <fmt:formatNumber value="${c.valorTotal}"
                                              type="currency"
                                              currencySymbol="R$"/>
                          </td>
                          <td>
                            <fmt:formatDate value="${c.dataCompra}"
                                            pattern="dd/MM"/>
                          </td>
                        </tr>
                      </c:forEach>
                      <c:if test="${empty ultimasCompras}">
                        <tr>
                          <td colspan="3" class="text-center text-muted">
                            Sem compras.
                          </td>
                        </tr>
                      </c:if>
                    </tbody>
                  </table>
                </div>
              </div>
            </div>

          </div>

        </div>
      </div>
    </div>
  </section>
</main>

<%@ include file="/templates/footer.jsp" %>