package com.rafaelcosta.api_gestao_restaurantes.usuario.usecase.dto;

public record AlterarSenhaUsuarioInput(
        String senhaAtual,
        String novaSenha
) {
}