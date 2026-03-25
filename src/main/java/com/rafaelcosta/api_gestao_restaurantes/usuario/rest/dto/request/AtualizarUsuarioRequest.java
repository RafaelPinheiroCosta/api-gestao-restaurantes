package com.rafaelcosta.api_gestao_restaurantes.usuario.rest.dto.request;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record AtualizarUsuarioRequest(
        @NotBlank(message = "Nome é obrigatório")
        String nome,

        @NotBlank(message = "Email é obrigatório")
        @Email(message = "Email inválido")
        String email,

        @NotBlank(message = "Login é obrigatório")
        String login,

        @NotNull(message = "Tipo de usuário é obrigatório")
        Long tipoUsuarioId,

        @Valid
        EnderecoRequest endereco
) {
}
