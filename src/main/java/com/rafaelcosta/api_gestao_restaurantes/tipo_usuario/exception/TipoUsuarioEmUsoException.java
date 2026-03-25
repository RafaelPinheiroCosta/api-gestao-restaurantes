package com.rafaelcosta.api_gestao_restaurantes.tipo_usuario.exception;

import com.rafaelcosta.api_gestao_restaurantes.shared.domain.exception.ConflitoDeNegocioException;

public class TipoUsuarioEmUsoException extends ConflitoDeNegocioException {
    public TipoUsuarioEmUsoException() {
        super("Não é possível excluir um tipo de usuário associado a usuários");
    }

    public TipoUsuarioEmUsoException(String message) {
        super(message);
    }
}
