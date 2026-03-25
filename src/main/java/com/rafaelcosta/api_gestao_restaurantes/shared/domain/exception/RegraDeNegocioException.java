package com.rafaelcosta.api_gestao_restaurantes.shared.domain.exception;

public class RegraDeNegocioException extends RuntimeException {
    public RegraDeNegocioException(String message) {
        super(message);
    }
}
