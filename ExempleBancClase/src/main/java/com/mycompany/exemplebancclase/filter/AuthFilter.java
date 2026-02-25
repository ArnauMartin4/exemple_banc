package com.mycompany.exemplebancclase.filter;

import java.io.IOException;
import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

/**
 *
 * @author mfontana
 */
@WebFilter(filterName = "AuthFilter", urlPatterns = {"/*"})
public class AuthFilter implements Filter {

    /**
     *
     * @param request The servlet request we are processing
     * @param response The servlet response we are creating
     * @param chain The filter chain we are processing
     *
     * @exception IOException if an input/output error occurs
     * @exception ServletException if a servlet error occurs
     */
    public void doFilter(ServletRequest request, ServletResponse response,
            FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest httpRequest = (HttpServletRequest) request;
        String uri = httpRequest.getRequestURI();
        HttpServletResponse httpResponse = (HttpServletResponse) response;
        HttpSession session = httpRequest.getSession(false);
        // Si la página no es login ni la página principal ni es registro
        if (!uri.startsWith(httpRequest.getContextPath() + "/login") && !uri.startsWith(httpRequest.getContextPath() + "/Login") &&
                !uri.equals(httpRequest.getContextPath() + "/") && 
                !uri.startsWith(httpRequest.getContextPath() + "/register") && !uri.startsWith(httpRequest.getContextPath() + "/Register")) {
            // Si no hay usuario logueado redirigimos a login
            if (session == null || session.getAttribute("usuari") == null) {
                httpResponse.sendRedirect(httpRequest.getContextPath() + "/login.jsp");
                return;
            }
        }
        // Se deja pasar a login, register y páginas con usuario != null
        chain.doFilter(request, response);
    }

}
