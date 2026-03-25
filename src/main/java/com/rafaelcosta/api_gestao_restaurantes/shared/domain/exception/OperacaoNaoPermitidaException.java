package com.rafaelcosta.api_gestao_restaurantes.shared.domain.exception;

public class OperacaoNaoPermitidaException extends RegraDeNegocioException {
    public OperacaoNaoPermitidaException(String message) {
        super(message);
    }
}
