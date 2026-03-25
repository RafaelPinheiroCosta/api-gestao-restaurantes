package com.rafaelcosta.api_gestao_restaurantes.usuario.exception;

import com.rafaelcosta.api_gestao_restaurantes.shared.domain.exception.ConflitoDeNegocioException;

public class LoginJaCadastradoException extends ConflitoDeNegocioException {
    public LoginJaCadastradoException() {
        super("Já existe usuário com este login");
    }

    public LoginJaCadastradoException(String message) {
        super(message);
    }
}
