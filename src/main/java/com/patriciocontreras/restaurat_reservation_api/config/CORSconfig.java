package com.patriciocontreras.restaurat_reservation_api.config;
import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.io.IOException;

// lo primero que va a hacer en primer orden es el cors osea habilitar la comunicacion
//entre dominios
//funciona como un filter
@Component
@Order(Ordered.HIGHEST_PRECEDENCE)
public class CORSconfig implements Filter{


    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        Filter.super.init(filterConfig);
    }
    //lo que se dice aqui es que no hay que preocuparse se cae en un filtro

    @Override
    public void doFilter(ServletRequest req, ServletResponse res ,FilterChain chain) throws IOException, ServletException {
        // aca se define que acepte peticionesd de cualqwuier dominio
        HttpServletResponse response = (HttpServletResponse) res;
        HttpServletRequest request = (HttpServletRequest) req;
//aqui se pone las condiciones que debe cumplir ese dominio externo que hace las peticiones
        response.setHeader("Access-Control-Allow-Origin", "*");
        response.setHeader("Access-Control-Allow-Methods", "DELETE, GET, OPTIONS, PATCH, POST, PUT");
        response.setHeader("Access-Control-Max-Age", "3600");//tienen tiempo de expriracion
        response.setHeader("Access-Control-Allow-Headers", "x-requested-with, authorization, Content-Type, Authorization, credential, X-XSRF-TOKEN");

        if ("OPTIONS".equalsIgnoreCase(request.getMethod())) {
            response.setStatus(HttpServletResponse.SC_OK);
        } else {
            chain.doFilter(req, res);
        }

    }
    @Override
    public void destroy() {
       // Filter.super.destroy();
    }
}
