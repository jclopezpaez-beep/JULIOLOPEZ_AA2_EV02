package com.telep.servlet;

import com.telep.dao.UsuarioDAO;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/admin/eliminar-usuario")
public class EliminarUsuarioServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

            System.out.println(">>> entro a eliminar usuario <<<");   

        HttpSession session = request.getSession();

        try {
            int id = Integer.parseInt(request.getParameter("id"));

            UsuarioDAO dao = new UsuarioDAO();
            dao.eliminar(id);

            // TOAST
            session.setAttribute("msg", "Usuario eliminado correctamente");
            session.setAttribute("msgType", "danger");

        } catch (Exception e) {
            e.printStackTrace();

            session.setAttribute("msg", "Error al eliminar usuario");
            session.setAttribute("msgType", "danger");
        }

        response.sendRedirect(request.getContextPath() + "/admin/usuarios.jsp");
    }
}