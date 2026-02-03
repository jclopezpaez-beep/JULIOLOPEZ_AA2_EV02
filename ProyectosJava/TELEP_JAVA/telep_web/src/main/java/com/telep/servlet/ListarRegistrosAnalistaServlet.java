package com.telep.servlet;

import com.telep.dao.RegistroAnalistaDAO;
import com.telep.model.RegistroAnalista;
import com.telep.model.Usuario;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/analista/listar-registros")
public class ListarRegistrosAnalistaServlet extends HttpServlet {

    private RegistroAnalistaDAO dao;

    @Override
    public void init() {
        dao = new RegistroAnalistaDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        Usuario usuario = (Usuario) session.getAttribute("usuarioLogueado");

        // SEGURIDAD
        if (usuario == null) {
            response.sendRedirect(request.getContextPath() + "/login.jsp");
            return;
        }

        // CONSULTAR RESTISTROS DE ANALISTA
        List<RegistroAnalista> registros = dao.listarPorUsuario(usuario.getId());

        // EENVIAR AL JSP
        request.setAttribute("registros", registros);

        // REDIRIGIR A LA VISTA
        request.getRequestDispatcher("/analista/listar_registros.jsp")
               .forward(request, response);
    }
}