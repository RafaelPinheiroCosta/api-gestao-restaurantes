package com.rafaelcosta.api_gestao_restaurantes.usuario.exception;

import com.rafaelcosta.api_gestao_restaurantes.shared.domain.exception.OperacaoNaoPermitidaException;

public class ExclusaoUsuarioNaoPermitidaException extends OperacaoNaoPermitidaException {
    public ExclusaoUsuarioNaoPermitidaException() {
        super("Você não tem permissão para excluir este usuário");
    }

    public ExclusaoUsuarioNaoPermitidaException(String message) {
        super(message);
    }
}
