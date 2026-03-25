package com.rafaelcosta.api_gestao_restaurantes.usuario.exception;

import com.rafaelcosta.api_gestao_restaurantes.shared.domain.exception.OperacaoNaoPermitidaException;

public class AlteracaoSenhaNaoPermitidaException extends OperacaoNaoPermitidaException {
    public AlteracaoSenhaNaoPermitidaException() {
        super("Você só pode alterar sua própria senha");
    }

    public AlteracaoSenhaNaoPermitidaException(String message) {
        super(message);
    }
}
