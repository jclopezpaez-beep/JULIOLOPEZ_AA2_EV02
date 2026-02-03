package com.telep.servlet;

import com.telep.dao.RegistroAnalistaDAO;
import com.telep.model.RegistroAnalista;
import com.telep.model.Usuario;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/registroAnalista")
public class RegistroAnalistaServlet extends HttpServlet {

    private RegistroAnalistaDAO dao;

    @Override
    public void init() {
        dao = new RegistroAnalistaDAO();
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        Usuario usuario = (Usuario) session.getAttribute("usuarioLogueado");

        if (usuario == null) {
            response.sendRedirect(request.getContextPath() + "/login.jsp");
            return;
        }

        RegistroAnalista r = new RegistroAnalista();
        r.setIdUsuario(usuario.getId());
        r.setCliente(request.getParameter("cliente"));
        r.setEquipo(request.getParameter("equipo"));
        r.setModelo(request.getParameter("modelo"));
        r.setRam(request.getParameter("ram"));
        r.setAlmacenamiento(request.getParameter("almacenamiento"));
        r.setSerial(request.getParameter("serial"));
        r.setObservaciones(request.getParameter("observaciones"));

        boolean ok = dao.insertar(r);

        if (ok) {
            // TOAST EXITO
            session.setAttribute("msg", "Registro guardado correctamente");
            session.setAttribute("msgType", "success");
        } else {
            // TOAST ERROR
            session.setAttribute("msg", "Error al guardar el registro");
            session.setAttribute("msgType", "danger");
        }

        // VOLVER AL MISMO FORMULARIO
        response.sendRedirect(request.getContextPath() + "/analista/registro.jsp");
    }
}