package com.rafaelcosta.api_gestao_restaurantes.auth.rest.dto.response;

import java.util.UUID;

public record AuthenticatedUserResponse(
        UUID usuarioId,
        Long tipoUsuarioId,
        String login,
        String perfilTipo,
        String role
) {
}
