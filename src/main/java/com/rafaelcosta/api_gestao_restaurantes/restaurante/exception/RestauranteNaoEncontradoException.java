package com.rafaelcosta.api_gestao_restaurantes.restaurante.exception;

import com.rafaelcosta.api_gestao_restaurantes.shared.domain.exception.RecursoNaoEncontradoException;

public class RestauranteNaoEncontradoException extends RecursoNaoEncontradoException {
    public RestauranteNaoEncontradoException() {
        super("Restaurante não encontrado");
    }

    public RestauranteNaoEncontradoException(String message) {
        super(message);
    }
}
