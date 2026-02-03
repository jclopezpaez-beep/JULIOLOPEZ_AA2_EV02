package com.telep.servlet;

import com.telep.dao.UsuarioDAO;
import com.telep.model.Usuario;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    private UsuarioDAO usuarioDAO;

    @Override
    public void init() {
        // SE ANLIAZA EL DAO UNA SOLA VEZ CUANDO EL SERVLET CARGA
        usuarioDAO = new UsuarioDAO();
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // CAPTURA DATOS DEL FORMULARIO
        String usuario = request.getParameter("usuario");
        String password = request.getParameter("password");

        // VALIDA CREDENCIALES EN LAS BD
        Usuario u = usuarioDAO.login(usuario, password);

        if (u != null) {
            // LOGIN CORRECTO - CIERRA SESION
            HttpSession session = request.getSession();

            // GUARDA EL OBJETO - USUARIO COMPLETO
            session.setAttribute("usuarioLogueado", u);

            // GUARDA EL ROLL POR SEPARADO
            session.setAttribute("rolId", u.getRolId());

            // ACTIVA EL ROLL
            session.setAttribute("rolActivo", u.getRolId());

            // REDIRIGIE AL DASBOARD
            response.sendRedirect(request.getContextPath() + "/dashboard.jsp");

        } else {
            // LOGIN FALLIDO - VUELVO CON ERROR
            response.sendRedirect(request.getContextPath() + "/login.jsp?error=1");
        }
    }
}