package com.telep.servlet;

import com.telep.dao.UsuarioDAO;
import com.telep.model.Usuario;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/admin/usuarios")
public class UsuarioAdminServlet extends HttpServlet {

    private UsuarioDAO usuarioDAO = new UsuarioDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // VALIDAR SESION
        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("rolId") == null) {
            response.sendRedirect(request.getContextPath() + "/login.jsp");
            return;
        }

        int rolId = (int) session.getAttribute("rolId");

        // SOLO ADMIN
        if (rolId != 1) {
            response.sendRedirect(request.getContextPath() + "/dashboard.jsp");
            return;
        }

        // LISTAR USUARIOS
        List<Usuario> usuarios = usuarioDAO.listarTodos();
        request.setAttribute("usuarios", usuarios);

        // ENVIAR A LA VISTA
        request.getRequestDispatcher("/admin/usuarios.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // ACCION (activar / desactivar)
        String accion = request.getParameter("accion");
        int id = Integer.parseInt(request.getParameter("id"));

        if ("activar".equals(accion)) {
            usuarioDAO.cambiarEstado(id, "activo");
        } else if ("desactivar".equals(accion)) {
            usuarioDAO.cambiarEstado(id, "inactivo");
        }

        response.sendRedirect(request.getContextPath() + "/admin/usuarios");
    }
}