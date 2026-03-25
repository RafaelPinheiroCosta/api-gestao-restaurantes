package com.rafaelcosta.api_gestao_restaurantes.unit.auth.exception;

import com.rafaelcosta.api_gestao_restaurantes.auth.exception.CredenciaisInvalidasException;
import com.rafaelcosta.api_gestao_restaurantes.auth.exception.UsuarioNaoAutenticadoException;
import com.rafaelcosta.api_gestao_restaurantes.shared.domain.exception.ConflitoDeNegocioException;
import com.rafaelcosta.api_gestao_restaurantes.shared.domain.exception.NaoAutenticadoException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AuthExceptionsTest {

    @Test
    @DisplayName("Deve criar credenciais inválidas com mensagem padrão")
    void deveCriarCredenciaisInvalidasComMensagemPadrao() {
        CredenciaisInvalidasException ex = new CredenciaisInvalidasException();

        assertAll(
                () -> assertEquals("Credenciais inválidas", ex.getMessage()),
                () -> assertInstanceOf(ConflitoDeNegocioException.class, ex)
        );
    }

    @Test
    @DisplayName("Deve criar usuário não autenticado com mensagem personalizada")
    void deveCriarUsuarioNaoAutenticadoComMensagemPersonalizada() {
        UsuarioNaoAutenticadoException ex = new UsuarioNaoAutenticadoException("Token ausente");

        assertAll(
                () -> assertEquals("Token ausente", ex.getMessage()),
                () -> assertInstanceOf(NaoAutenticadoException.class, ex)
        );
    }
}
