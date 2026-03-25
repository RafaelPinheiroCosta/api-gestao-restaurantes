package com.rafaelcosta.api_gestao_restaurantes.auth.usecase.dto;

public record LoginInput(
        String login,
        String senha
) {
}