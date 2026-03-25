package com.rafaelcosta.api_gestao_restaurantes.item_cardapio.exception;

import com.rafaelcosta.api_gestao_restaurantes.shared.domain.exception.RecursoNaoEncontradoException;

public class ItemCardapioNaoEncontradoException extends RecursoNaoEncontradoException {
    public ItemCardapioNaoEncontradoException() {
        super("Item do cardápio não encontrado");
    }

    public ItemCardapioNaoEncontradoException(String message) {
        super(message);
    }
}
