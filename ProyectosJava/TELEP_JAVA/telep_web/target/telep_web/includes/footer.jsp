<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

<hr>

<footer class="text-center mt-4 mb-3">
    <small>© 2026 TELEP - Sistema Interno</small>
</footer>

<!-- ================= TOAST CONTAINER ================= -->
<div class="toast-container position-fixed top-0 end-0 p-3">

<%
    String msg = (String) session.getAttribute("msg");
    String type = (String) session.getAttribute("msgType");

    if (msg != null) {
        if (type == null) type = "success";
%>

    <div id="liveToast"
         class="toast align-items-center text-bg-<%=type%> border-0"
         role="alert">

        <div class="d-flex">
            <div class="toast-body">
                <%=msg%>
            </div>
            <button type="button"
                    class="btn-close btn-close-white me-2 m-auto"
                    data-bs-dismiss="toast">
            </button>
        </div>
    </div>

<%
        session.removeAttribute("msg");
        session.removeAttribute("msgType");
    }
%>

</div>

<!-- Bootstrap JS (DEBE ir antes del script del toast) -->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>

<% if (msg != null) { %>
<script>
    const toast = new bootstrap.Toast(document.getElementById('liveToast'));
    toast.show();
</script>
<% } %>