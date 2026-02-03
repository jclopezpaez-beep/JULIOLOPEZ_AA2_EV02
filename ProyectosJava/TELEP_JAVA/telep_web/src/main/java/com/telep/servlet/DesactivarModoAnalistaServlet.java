package com.telep.servlet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/desactivarModoAnalista")
public class DesactivarModoAnalistaServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {    
        //OBTENER SESION SIN CREAR UNA NUEVA        
        HttpSession session = request.getSession(false);

        // SI HAY UNA SESION VUELVE AL LOGIN
        if (session == null) {
            response.sendRedirect(request.getContextPath() + "/login.jsp");
            return;
        }

        //  DESACTIVAR MODO ANALISTA
        session.removeAttribute("modoAnalista");

        // Volver ADMIN
        response.sendRedirect(request.getContextPath() + "/dashboard.jsp");
    }
}