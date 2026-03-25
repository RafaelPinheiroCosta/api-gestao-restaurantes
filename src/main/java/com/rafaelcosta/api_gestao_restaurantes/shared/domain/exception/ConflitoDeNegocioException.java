package com.rafaelcosta.api_gestao_restaurantes.shared.domain.exception;

public class ConflitoDeNegocioException extends RegraDeNegocioException {
    public ConflitoDeNegocioException(String message) {
        super(message);
    }
}
