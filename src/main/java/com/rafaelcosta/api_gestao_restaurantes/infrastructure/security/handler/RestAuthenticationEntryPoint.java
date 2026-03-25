package com.rafaelcosta.api_gestao_restaurantes.infrastructure.security.handler;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.MediaType;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.time.OffsetDateTime;

@Component
public class RestAuthenticationEntryPoint implements AuthenticationEntryPoint {

    @Override
    public void commence(
            HttpServletRequest request,
            HttpServletResponse response,
            AuthenticationException authException
    ) throws IOException {

        String timestamp = OffsetDateTime.now().toString();

        String json = """
                {
                  "title": "Não autenticado",
                  "status": 401,
                  "detail": "É necessário estar autenticado para acessar este recurso.",
                  "timestamp": "%s",
                  "application": "api-gestao-restaurantes",
                  "path": "%s"
                }
                """.formatted(timestamp, request.getRequestURI());

        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        response.setContentType(MediaType.APPLICATION_PROBLEM_JSON_VALUE);
        response.setCharacterEncoding("UTF-8");
        response.getWriter().write(json);
    }
}