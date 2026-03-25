package com.rafaelcosta.api_gestao_restaurantes.usuario.exception;

import com.rafaelcosta.api_gestao_restaurantes.shared.domain.exception.RegraDeNegocioException;

public class SenhaAtualInvalidaException extends RegraDeNegocioException {
    public SenhaAtualInvalidaException() {
        super("Senha atual inválida");
    }

    public SenhaAtualInvalidaException(String message) {
        super(message);
    }
}
