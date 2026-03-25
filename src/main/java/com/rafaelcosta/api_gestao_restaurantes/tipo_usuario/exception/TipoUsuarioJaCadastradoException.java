package com.rafaelcosta.api_gestao_restaurantes.tipo_usuario.exception;

import com.rafaelcosta.api_gestao_restaurantes.shared.domain.exception.ConflitoDeNegocioException;

public class TipoUsuarioJaCadastradoException extends ConflitoDeNegocioException {
    public TipoUsuarioJaCadastradoException() {
        super("Já existe tipo de usuário com este nome");
    }

    public TipoUsuarioJaCadastradoException(String message) {
        super(message);
    }
}
