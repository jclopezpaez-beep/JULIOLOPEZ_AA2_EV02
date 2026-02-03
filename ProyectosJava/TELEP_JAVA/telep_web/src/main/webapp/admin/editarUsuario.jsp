<%@ page import="com.telep.dao.UsuarioDAO" %>
<%@ page import="com.telep.model.Usuario" %>

<jsp:include page="/includes/header.jsp" />

<%
    int id = Integer.parseInt(request.getParameter("id"));

    UsuarioDAO dao = new UsuarioDAO();
    Usuario u = null;

    for (Usuario usr : dao.listarTodos()) {
        if (usr.getId() == id) {
            u = usr;
            break;
        }
    }
%>

<div class="container mt-4">
<div class="telep-card">

<h3 class="telep-title">Editar Usuario</h3>

<form method="post" action="<%=request.getContextPath()%>/admin/actualizar-usuario">

<input type="hidden" name="id" value="<%=u.getId()%>">

<label>Nombre</label>
<input class="form-control mb-2" name="nombre" value="<%=u.getNombreCompleto()%>">

<label>Correo</label>
<input class="form-control mb-2" name="correo" value="<%=u.getCorreo()%>">

<label>Rol</label>
<select name="rol" class="form-select mb-3">
    <option value="1" <%=u.getRolId()==1?"selected":""%>>Administrador</option>
    <option value="2" <%=u.getRolId()==2?"selected":""%>>Analista</option>
</select>

<button class="btn btn-dark">Guardar Cambios</button>

<a href="usuarios.jsp" class="btn btn-secondary">Cancelar</a>

</form>

</div>
</div>

<jsp:include page="/includes/footer.jsp" />