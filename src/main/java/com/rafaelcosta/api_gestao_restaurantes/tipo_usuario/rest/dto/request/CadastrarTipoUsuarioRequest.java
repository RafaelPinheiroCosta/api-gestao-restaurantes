package com.rafaelcosta.api_gestao_restaurantes.tipo_usuario.rest.dto.request;

import jakarta.validation.constraints.NotBlank;

public record CadastrarTipoUsuarioRequest(
        @NotBlank(message = "Nome do tipo é obrigatório")
        String nome
) {
}