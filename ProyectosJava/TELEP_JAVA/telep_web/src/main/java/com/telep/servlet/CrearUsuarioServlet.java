package com.telep.servlet;

import com.telep.dao.UsuarioDAO;
import com.telep.model.Usuario;
import com.telep.util.PasswordUtil;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/admin/crear-usuario")
public class CrearUsuarioServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();

        try {
            String usuario = request.getParameter("usuario");
            String nombre = request.getParameter("nombre");
            String correo = request.getParameter("correo");
            String password = request.getParameter("password");
            int rolId = Integer.parseInt(request.getParameter("rol"));

            Usuario u = new Usuario();
            u.setUsuario(usuario);
            u.setNombreCompleto(nombre);
            u.setCorreo(correo);

            // HASH DE CONTRASEÑA
            String hash = PasswordUtil.hashPassword(password);
            u.setPasswordHash(hash);

            u.setRolId(rolId);
            u.setEstado("activo");

            UsuarioDAO dao = new UsuarioDAO();

            if (dao.insertar(u)) {
                //MENSAJE DE TOAST
                session.setAttribute("msg", "Usuario Creado Correctamente");
                session.setAttribute("msgType", "success");
            }else {
                session.setAttribute("msg","No Se Pudo Crear el Usurio");
                session.setAttribute("msgType","danger");
            }
            
        } catch (Exception e) {
            e.printStackTrace();
                session.setAttribute("msg","Error Inespereado al Crear el Usuario");
                session.setAttribute("msgType", "danger");
        }

        response.sendRedirect(request.getContextPath() + "/admin/usuarios.jsp");
    }
}
