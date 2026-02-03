package com.telep.servlet;

import com.telep.model.Usuario;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/activar-modo-analista")
public class ActivarModoAnalistaServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null) {
            response.sendRedirect(request.getContextPath() + "/login.jsp");
            return;
        }

        Usuario usuario = (Usuario) session.getAttribute("usuarioLogueado");

        if (usuario == null) {
            response.sendRedirect(request.getContextPath() + "/login.jsp");
            return;
        }

        // Solo el ADMIN puede activar este modo
        if (usuario.getRolId() == 1) {
            session.setAttribute("modoAnalista", true);
        }

        response.sendRedirect(request.getContextPath() + "/dashboard.jsp");
    }
}