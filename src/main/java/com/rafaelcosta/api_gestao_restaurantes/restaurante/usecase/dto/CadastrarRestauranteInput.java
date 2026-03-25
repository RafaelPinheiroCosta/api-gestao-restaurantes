package com.rafaelcosta.api_gestao_restaurantes.restaurante.usecase.dto;

import com.rafaelcosta.api_gestao_restaurantes.shared.domain.valueobject.Endereco;

import java.util.UUID;

public record CadastrarRestauranteInput(
        String nome,
        Endereco endereco,
        String tipoCozinha,
        String horarioFuncionamento,
        UUID donoId
) {
}
