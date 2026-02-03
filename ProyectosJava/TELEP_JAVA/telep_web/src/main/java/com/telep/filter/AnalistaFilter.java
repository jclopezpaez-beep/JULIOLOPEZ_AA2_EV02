package com.telep.filter;

import javax.servlet.*;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.*;
import java.io.IOException;

@WebFilter("/analista/*")
public class AnalistaFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse res = (HttpServletResponse) response;

        HttpSession session = req.getSession(false);

        if (session == null || session.getAttribute("rolId") == null) {
            res.sendRedirect(req.getContextPath() + "/login.jsp");
            return;
        }

        int rolId = (int) session.getAttribute("rolId");

        if (rolId != 2) {
            res.sendRedirect(req.getContextPath() + "/dashboard.jsp");
            return;
        }

        chain.doFilter(request, response);
    }
}