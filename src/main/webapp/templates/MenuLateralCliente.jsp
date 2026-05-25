<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>





<%
    Object usuario = session.getAttribute("user");
    Object cliente = session.getAttribute("cliente");

    if (usuario == null && cliente == null) {
        // Ninguém logado → volta para login
        response.sendRedirect("login.jsp");
        return;
    }

    if (cliente == null && usuario != null) {
        // Usuário logado tentando acessar área de cliente → manda para dashboard_admin
        response.sendRedirect("dashboard_admin.jsp");
        return;
    }

    // Se chegou aqui, é porque cliente != null → pode acessar normalmente
%>












              <div class="service-box">
                      <h4>Área do Cliente</h4>
                      <div class="services-list">
                        <!-- <a href="#" class="active"><i class="bi bi-arrow-right-circle"></i><span>Web Design</span></a> -->
                        
                         <a href="dashboard_cliente.jsp"><i class="bi bi-arrow-right-circle"></i><span>Início</span></a>
                        
                        <a href="listarCompraCliente.jsp"><i class="bi bi-arrow-right-circle"></i><span>Minhas Compras</span></a>
                        
                        
                       
                      </div>
                    </div><!-- End Services List -->

                   