package com.rafaelcosta.api_gestao_restaurantes.unit.item_cardapio.exception;

import com.rafaelcosta.api_gestao_restaurantes.item_cardapio.exception.ItemCardapioNaoEncontradoException;
import com.rafaelcosta.api_gestao_restaurantes.shared.domain.exception.RecursoNaoEncontradoException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ItemCardapioExceptionsTest {

    @Test
    @DisplayName("Deve criar exceção de item do cardápio não encontrado")
    void deveCriarExcecaoDeItemDoCardapioNaoEncontrado() {
        ItemCardapioNaoEncontradoException ex = new ItemCardapioNaoEncontradoException();
        assertAll(() -> assertEquals("Item do cardápio não encontrado", ex.getMessage()),
                () -> assertInstanceOf(RecursoNaoEncontradoException.class, ex));
    }
}
