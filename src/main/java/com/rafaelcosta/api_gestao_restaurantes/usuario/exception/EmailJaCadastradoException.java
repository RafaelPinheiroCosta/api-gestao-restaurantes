package com.rafaelcosta.api_gestao_restaurantes.usuario.exception;

import com.rafaelcosta.api_gestao_restaurantes.shared.domain.exception.ConflitoDeNegocioException;

public class EmailJaCadastradoException extends ConflitoDeNegocioException {
    public EmailJaCadastradoException() {
        super("Já existe usuário com este email");
    }

    public EmailJaCadastradoException(String message) {
        super(message);
    }
}
