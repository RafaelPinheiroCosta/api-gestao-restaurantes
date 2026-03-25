package com.rafaelcosta.api_gestao_restaurantes.usuario.rest.dto.response;

import java.util.UUID;

public record UsuarioResponse(
        UUID id,
        String nome,
        String email,
        String login,
        Long tipoUsuarioId,
        String perfilTipo,
        EnderecoResponse endereco
) {
}
