package com.telep.servlet;

import com.telep.dao.UsuarioDAO;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/admin/cambiar-estado-usuario")
public class CambiarEstadoUsuarioServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();

        try {
            int id = Integer.parseInt(request.getParameter("id"));
            String estado = request.getParameter("estado");

            UsuarioDAO dao = new UsuarioDAO();
            dao.cambiarEstado(id, estado);

            // MENSAJE TOAST
            if ("activo".equals(estado)) {
                session.setAttribute("msg", "Usuario activado correctamente");
                session.setAttribute("msgType", "success");
            } else {
                session.setAttribute("msg", "Usuario desactivado correctamente");
                session.setAttribute("msgType", "warning");
            }

        } catch (Exception e) {
            e.printStackTrace();
            session.setAttribute("msg", "Error al cambiar estado");
            session.setAttribute("msgType", "danger");
        }

        response.sendRedirect(request.getContextPath() + "/admin/usuarios.jsp");
    }
}