package com.rafaelcosta.api_gestao_restaurantes.usuario.exception;

import com.rafaelcosta.api_gestao_restaurantes.shared.domain.exception.OperacaoNaoPermitidaException;

public class AlteracaoUsuarioNaoPermitidaException extends OperacaoNaoPermitidaException {
    public AlteracaoUsuarioNaoPermitidaException() {
        super("Você não tem permissão para atualizar este usuário");
    }

    public AlteracaoUsuarioNaoPermitidaException(String message) {
        super(message);
    }
}
