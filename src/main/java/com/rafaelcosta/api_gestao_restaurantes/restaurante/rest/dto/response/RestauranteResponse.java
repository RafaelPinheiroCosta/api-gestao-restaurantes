package com.rafaelcosta.api_gestao_restaurantes.restaurante.rest.dto.response;

import com.rafaelcosta.api_gestao_restaurantes.usuario.rest.dto.response.EnderecoResponse;

import java.util.UUID;

public record RestauranteResponse(
        Long id,
        String nome,
        EnderecoResponse endereco,
        String tipoCozinha,
        String horarioFuncionamento,
        UUID donoId
) {
}
