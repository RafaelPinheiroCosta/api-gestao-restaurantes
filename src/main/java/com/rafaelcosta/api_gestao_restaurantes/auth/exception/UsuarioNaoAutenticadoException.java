package com.rafaelcosta.api_gestao_restaurantes.auth.exception;

import com.rafaelcosta.api_gestao_restaurantes.shared.domain.exception.NaoAutenticadoException;

public class UsuarioNaoAutenticadoException extends NaoAutenticadoException {
    public UsuarioNaoAutenticadoException() {
        super("Usuário não autenticado");
    }

    public UsuarioNaoAutenticadoException(String message) {
        super(message);
    }
}
