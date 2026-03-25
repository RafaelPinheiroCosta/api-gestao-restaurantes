package com.rafaelcosta.api_gestao_restaurantes.tipo_usuario.exception;

import com.rafaelcosta.api_gestao_restaurantes.shared.domain.exception.RecursoNaoEncontradoException;

public class TipoUsuarioNaoEncontradoException extends RecursoNaoEncontradoException {
    public TipoUsuarioNaoEncontradoException() {
        super("Tipo de usuário não encontrado");
    }

    public TipoUsuarioNaoEncontradoException(String message) {
        super(message);
    }
}
