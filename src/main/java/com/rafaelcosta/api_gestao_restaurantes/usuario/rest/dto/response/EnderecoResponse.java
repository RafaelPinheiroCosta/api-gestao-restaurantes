package com.rafaelcosta.api_gestao_restaurantes.usuario.rest.dto.response;


public record EnderecoResponse(
        String rua,
        String numero,
        String complemento,
        String bairro,
        String cidade,
        String estado,
        String cep
) {
}