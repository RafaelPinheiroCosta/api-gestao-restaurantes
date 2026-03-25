package com.rafaelcosta.api_gestao_restaurantes.usuario.usecase.dto;

import com.rafaelcosta.api_gestao_restaurantes.shared.domain.valueobject.Endereco;

import java.util.UUID;

public record UsuarioOutput(
        UUID id,
        String nome,
        String email,
        String login,
        Long tipoUsuarioId,
        String perfilTipo,
        Endereco endereco
) {
}
