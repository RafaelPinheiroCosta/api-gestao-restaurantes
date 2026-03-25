package com.rafaelcosta.api_gestao_restaurantes.auth.exception;

import com.rafaelcosta.api_gestao_restaurantes.shared.domain.exception.ConflitoDeNegocioException;

public class CredenciaisInvalidasException extends ConflitoDeNegocioException {
    public CredenciaisInvalidasException() {
        super("Credenciais inválidas");
    }

    public CredenciaisInvalidasException(String message) {
        super(message);
    }
}
