package com.rafaelcosta.api_gestao_restaurantes.usuario.usecase.dto;

import com.rafaelcosta.api_gestao_restaurantes.shared.domain.valueobject.Endereco;

public record SalvarEnderecoUsuarioInput(
        Endereco endereco
) {
}