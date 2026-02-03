package com.telep.filter;

import javax.servlet.*;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.*;
import java.io.IOException;

@WebFilter("/*")
public class AuthFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse res = (HttpServletResponse) response;

        String uri = req.getRequestURI();
        String context = req.getContextPath();

        // RUTAS PUBLICAS
        if (
            uri.equals(context + "/") ||
            uri.equals(context + "/login.jsp") ||
            uri.equals(context + "/login") ||
            uri.equals(context + "/logout") ||
            uri.startsWith(context + "/css") ||
            uri.startsWith(context + "/js") ||
            uri.startsWith(context + "/images")
        ) {
            chain.doFilter(request, response);
            return;
        }

        // VALIDAR SESION
        HttpSession session = req.getSession(false);

        if (session != null && session.getAttribute("usuarioLogueado") != null) {
            chain.doFilter(request, response);
        } else {
            res.sendRedirect(context + "/login.jsp");
        }
    }
}