package com.telep.servlet;

import com.telep.dao.UsuarioDAO;
import com.telep.model.Usuario;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/admin/actualizar-usuario")
public class ActualizarUsuarioServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse response)
            throws IOException {

        HttpSession session = req.getSession();

        try {

            Usuario u = new Usuario();

            u.setId(Integer.parseInt(req.getParameter("id")));
            u.setNombreCompleto(req.getParameter("nombre"));
            u.setCorreo(req.getParameter("correo"));
            u.setRolId(Integer.parseInt(req.getParameter("rol")));

            UsuarioDAO dao = new UsuarioDAO();

            if (dao.actualizar(u)) {

                session.setAttribute("msg", "Usuario actualizado correctamente");
                session.setAttribute("msgType", "success");

            } else {

                session.setAttribute("msg", "No se pudo actualizar el usuario");
                session.setAttribute("msgType", "danger");
            }

        } catch (Exception e) {
            e.printStackTrace();

            session.setAttribute("msg", "Error al actualizar usuario");
            session.setAttribute("msgType", "danger");
        }

        response.sendRedirect(req.getContextPath()+"/admin/usuarios.jsp");
    }
}