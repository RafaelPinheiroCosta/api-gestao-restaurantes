package com.rafaelcosta.api_gestao_restaurantes.unit.restaurante.exception;

import com.rafaelcosta.api_gestao_restaurantes.restaurante.exception.DonoRestauranteInvalidoException;
import com.rafaelcosta.api_gestao_restaurantes.restaurante.exception.RestauranteNaoEncontradoException;
import com.rafaelcosta.api_gestao_restaurantes.shared.domain.exception.OperacaoNaoPermitidaException;
import com.rafaelcosta.api_gestao_restaurantes.shared.domain.exception.RecursoNaoEncontradoException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RestauranteExceptionsTest {

    @Test
    @DisplayName("Deve criar exceção de dono inválido")
    void deveCriarExcecaoDeDonoInvalido() {
        DonoRestauranteInvalidoException ex = new DonoRestauranteInvalidoException();
        assertAll(() -> assertEquals("O usuário informado não possui perfil de dono de restaurante", ex.getMessage()),
                () -> assertInstanceOf(OperacaoNaoPermitidaException.class, ex));
    }

    @Test
    @DisplayName("Deve criar exceção de restaurante não encontrado")
    void deveCriarExcecaoDeRestauranteNaoEncontrado() {
        RestauranteNaoEncontradoException ex = new RestauranteNaoEncontradoException();
        assertAll(() -> assertEquals("Restaurante não encontrado", ex.getMessage()),
                () -> assertInstanceOf(RecursoNaoEncontradoException.class, ex));
    }
}
