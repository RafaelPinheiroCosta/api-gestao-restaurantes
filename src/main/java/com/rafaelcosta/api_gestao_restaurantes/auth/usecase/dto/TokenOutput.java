package com.rafaelcosta.api_gestao_restaurantes.auth.usecase.dto;

import java.util.UUID;

public record TokenOutput(
        String token,
        String tokenType,
        UUID usuarioId,
        Long tipoUsuarioId,
        String login,
        String perfilTipo,
        String role
) {
    public String tipo() {
        return this.tokenType;
    }
}
