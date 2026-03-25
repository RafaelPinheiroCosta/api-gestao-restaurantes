package com.rafaelcosta.api_gestao_restaurantes.auth.usecase.dto;

import java.util.UUID;

public record AuthenticatedUserOutput(
        UUID usuarioId,
        Long tipoUsuarioId,
        String login,
        String perfilTipo,
        String role
) {
}
