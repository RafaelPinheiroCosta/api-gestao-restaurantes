package com.rafaelcosta.api_gestao_restaurantes.shared.domain.exception;

public class RecursoNaoEncontradoException extends RegraDeNegocioException {
    public RecursoNaoEncontradoException(String message) {
        super(message);
    }
}
