package com.rafaelcosta.api_gestao_restaurantes.restaurante.rest.dto.request;

import com.rafaelcosta.api_gestao_restaurantes.usuario.rest.dto.request.EnderecoRequest;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record CadastrarRestauranteRequest(
        @NotBlank(message = "Nome é obrigatório")
        String nome,

        @Valid
        @NotNull(message = "Endereço é obrigatório")
        EnderecoRequest endereco,

        @NotBlank(message = "Tipo de cozinha é obrigatório")
        String tipoCozinha,

        @NotBlank(message = "Horário de funcionamento é obrigatório")
        String horarioFuncionamento,

        @NotNull(message = "Dono do restaurante é obrigatório")
        UUID donoId
) {
}
