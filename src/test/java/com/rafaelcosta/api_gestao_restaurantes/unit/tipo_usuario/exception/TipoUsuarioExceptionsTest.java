package com.rafaelcosta.api_gestao_restaurantes.unit.tipo_usuario.exception;

import com.rafaelcosta.api_gestao_restaurantes.shared.domain.exception.ConflitoDeNegocioException;
import com.rafaelcosta.api_gestao_restaurantes.shared.domain.exception.RecursoNaoEncontradoException;
import com.rafaelcosta.api_gestao_restaurantes.tipo_usuario.exception.TipoUsuarioEmUsoException;
import com.rafaelcosta.api_gestao_restaurantes.tipo_usuario.exception.TipoUsuarioJaCadastradoException;
import com.rafaelcosta.api_gestao_restaurantes.tipo_usuario.exception.TipoUsuarioNaoEncontradoException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TipoUsuarioExceptionsTest {

    @Test
    @DisplayName("Deve criar exceção de tipo em uso")
    void deveCriarExcecaoDeTipoEmUso() {
        TipoUsuarioEmUsoException ex = new TipoUsuarioEmUsoException();
        assertAll(() -> assertEquals("Não é possível excluir um tipo de usuário associado a usuários", ex.getMessage()),
                () -> assertInstanceOf(ConflitoDeNegocioException.class, ex));
    }

    @Test
    @DisplayName("Deve criar exceção de tipo já cadastrado")
    void deveCriarExcecaoDeTipoJaCadastrado() {
        TipoUsuarioJaCadastradoException ex = new TipoUsuarioJaCadastradoException();
        assertAll(() -> assertEquals("Já existe tipo de usuário com este nome", ex.getMessage()),
                () -> assertInstanceOf(ConflitoDeNegocioException.class, ex));
    }

    @Test
    @DisplayName("Deve criar exceção de tipo não encontrado")
    void deveCriarExcecaoDeTipoNaoEncontrado() {
        TipoUsuarioNaoEncontradoException ex = new TipoUsuarioNaoEncontradoException();
        assertAll(() -> assertEquals("Tipo de usuário não encontrado", ex.getMessage()),
                () -> assertInstanceOf(RecursoNaoEncontradoException.class, ex));
    }
}
