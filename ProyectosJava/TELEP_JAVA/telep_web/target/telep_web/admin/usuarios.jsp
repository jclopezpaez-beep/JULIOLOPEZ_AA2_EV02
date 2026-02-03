<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="com.telep.dao.UsuarioDAO" %>
<%@ page import="com.telep.model.Usuario" %>

<jsp:include page="/includes/header.jsp" />

<div class="container mt-4">
    <div class="telep-card">

        <h2 class="telep-title">Gestión de Usuarios</h2>

        <p>
            Bienvenido administrador:
            <strong><%= ((Usuario) session.getAttribute("usuarioLogueado")).getUsuario() %></strong>
        </p>

        <hr>

        <input type="text" id="buscarUsuario"
               class="form-control mb-3"
               placeholder="🔍 Buscar usuario...">

        <h4 class="mb-3">Crear Nuevo Usuario</h4>

        <form method="post" action="<%=request.getContextPath()%>/admin/crear-usuario">
            <div class="row g-2">
                <div class="col-md-3">
                    <input type="text" name="usuario" class="form-control" placeholder="Usuario de red" required>
                </div>
                <div class="col-md-3">
                    <input type="text" name="nombre" class="form-control" placeholder="Nombre completo" required>
                </div>
                <div class="col-md-3">
                    <input type="email" name="correo" class="form-control" placeholder="Correo">
                </div>
                <div class="col-md-2">
                    <input type="password" name="password" class="form-control" placeholder="Contraseña" required>
                </div>
                <div class="col-md-2">
                    <select name="rol" class="form-select">
                        <option value="2">Analista</option>
                        <option value="1">Administrador</option>
                    </select>
                </div>
                <div class="col-md-2">
                    <button class="btn btn-dark w-100">Crear Usuario</button>
                </div>
            </div>
        </form>

        <hr>

        <%
            UsuarioDAO dao = new UsuarioDAO();
            List<Usuario> usuarios = dao.listarTodos();
        %>

        <div class="table-responsive">
            <table class="table table-striped table-bordered align-middle">
                <thead class="table-dark text-center">
                    <tr>
                        <th>ID</th>
                        <th>Usuario</th>
                        <th>Rol</th>
                        <th>Estado</th>
                        <th>Acciones</th>
                    </tr>
                </thead>
                <tbody>

                <% for (Usuario u : usuarios) { %>
                    <tr>
                        <td class="text-center"><%= u.getId() %></td>
                        <td><%= u.getUsuario() %></td>
                        <td class="text-center">
                            <%= (u.getRolId() == 1 ? "Administrador" : "Analista") %>
                        </td>
                        <td class="text-center">
                            <span class="badge <%= u.getEstado().equals("activo") ? "bg-success" : "bg-secondary" %>">
                                <%= u.getEstado() %>
                            </span>
                        </td>
                        <td class="text-center d-flex justify-content-center gap-1">

                            <% if ("activo".equals(u.getEstado())) { %>
                                <a class="btn btn-sm btn-warning"
                                   href="<%=request.getContextPath()%>/admin/cambiar-estado-usuario?id=<%=u.getId()%>&estado=inactivo">
                                    Desactivar
                                </a>
                            <% } else { %>
                                <a class="btn btn-sm btn-success"
                                   href="<%=request.getContextPath()%>/admin/cambiar-estado-usuario?id=<%=u.getId()%>&estado=activo">
                                    Activar
                                </a>
                            <% } %>

                            <a class="btn btn-sm btn-primary"
                               href="<%=request.getContextPath()%>/admin/editarUsuario.jsp?id=<%=u.getId()%>">
                                Editar
                            </a>

                            <!-- BOTÓN ELIMINAR -->
                            <button class="btn btn-sm btn-danger"
                                    data-bs-toggle="modal"
                                    data-bs-target="#modalEliminar"
                                    data-id="<%=u.getId()%>">
                                Eliminar
                            </button>

                        </td>
                    </tr>
                <% } %>

                </tbody>
            </table>
        </div>

        <a href="<%= request.getContextPath() %>/dashboard.jsp"
           class="btn btn-secondary mt-3">
            ← Volver al Dashboard
        </a>

    </div>
</div>

<!-- MODAL CONFIRMAR ELIMINACIÓN -->
<div class="modal fade" id="modalEliminar" tabindex="-1">
  <div class="modal-dialog modal-dialog-centered">
    <div class="modal-content">

      <div class="modal-header bg-danger text-white">
        <h5 class="modal-title">Confirmar eliminación</h5>
        <button type="button" class="btn-close btn-close-white" data-bs-dismiss="modal"></button>
      </div>

      <form method="get" action="<%=request.getContextPath()%>/admin/eliminar-usuario">
        <div class="modal-body">
          <p>¿Estás seguro de que deseas eliminar este usuario?</p>
          <input type="hidden" name="id" id="usuarioEliminarId">
        </div>

        <div class="modal-footer">
          <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">
            Cancelar
          </button>
          <button type="submit" class="btn btn-danger">
            Sí, eliminar
          </button>
        </div>
      </form>

    </div>
  </div>
</div>

<script>
document.getElementById("buscarUsuario").addEventListener("keyup", function () {
    let filtro = this.value.toLowerCase();
    document.querySelectorAll("table tbody tr").forEach(fila => {
        fila.style.display = fila.textContent.toLowerCase().includes(filtro) ? "" : "none";
    });
});

const modalEliminar = document.getElementById('modalEliminar');
modalEliminar.addEventListener('show.bs.modal', function (event) {
    const boton = event.relatedTarget;
    document.getElementById('usuarioEliminarId').value =
        boton.getAttribute('data-id');
});
</script>

<jsp:include page="/includes/footer.jsp" />