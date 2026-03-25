package com.rafaelcosta.api_gestao_restaurantes.unit.usuario.exception;

import com.rafaelcosta.api_gestao_restaurantes.shared.domain.exception.ConflitoDeNegocioException;
import com.rafaelcosta.api_gestao_restaurantes.shared.domain.exception.OperacaoNaoPermitidaException;
import com.rafaelcosta.api_gestao_restaurantes.shared.domain.exception.RegraDeNegocioException;
import com.rafaelcosta.api_gestao_restaurantes.shared.domain.exception.RecursoNaoEncontradoException;
import com.rafaelcosta.api_gestao_restaurantes.usuario.exception.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UsuarioExceptionsTest {

    @Test
    @DisplayName("Deve criar exceção de alteração de endereço não permitida")
    void deveCriarExcecaoDeAlteracaoDeEnderecoNaoPermitida() {
        AlteracaoEnderecoNaoPermitidaException ex = new AlteracaoEnderecoNaoPermitidaException();
        assertAll(() -> assertEquals("Você não tem permissão para alterar o endereço deste usuário", ex.getMessage()),
                () -> assertInstanceOf(OperacaoNaoPermitidaException.class, ex));
    }

    @Test
    @DisplayName("Deve criar exceção de alteração de senha não permitida")
    void deveCriarExcecaoDeAlteracaoDeSenhaNaoPermitida() {
        AlteracaoSenhaNaoPermitidaException ex = new AlteracaoSenhaNaoPermitidaException();
        assertAll(() -> assertEquals("Você só pode alterar sua própria senha", ex.getMessage()),
                () -> assertInstanceOf(OperacaoNaoPermitidaException.class, ex));
    }

    @Test
    @DisplayName("Deve criar exceção de alteração de usuário não permitida")
    void deveCriarExcecaoDeAlteracaoDeUsuarioNaoPermitida() {
        AlteracaoUsuarioNaoPermitidaException ex = new AlteracaoUsuarioNaoPermitidaException();
        assertAll(() -> assertEquals("Você não tem permissão para atualizar este usuário", ex.getMessage()),
                () -> assertInstanceOf(OperacaoNaoPermitidaException.class, ex));
    }

    @Test
    @DisplayName("Deve criar exceção de email já cadastrado")
    void deveCriarExcecaoDeEmailJaCadastrado() {
        EmailJaCadastradoException ex = new EmailJaCadastradoException();
        assertAll(() -> assertEquals("Já existe usuário com este email", ex.getMessage()),
                () -> assertInstanceOf(ConflitoDeNegocioException.class, ex));
    }

    @Test
    @DisplayName("Deve criar exceção de exclusão não permitida")
    void deveCriarExcecaoDeExclusaoNaoPermitida() {
        ExclusaoUsuarioNaoPermitidaException ex = new ExclusaoUsuarioNaoPermitidaException();
        assertAll(() -> assertEquals("Você não tem permissão para excluir este usuário", ex.getMessage()),
                () -> assertInstanceOf(OperacaoNaoPermitidaException.class, ex));
    }

    @Test
    @DisplayName("Deve criar exceção de login já cadastrado")
    void deveCriarExcecaoDeLoginJaCadastrado() {
        LoginJaCadastradoException ex = new LoginJaCadastradoException();
        assertAll(() -> assertEquals("Já existe usuário com este login", ex.getMessage()),
                () -> assertInstanceOf(ConflitoDeNegocioException.class, ex));
    }

    @Test
    @DisplayName("Deve criar exceção de senha atual inválida")
    void deveCriarExcecaoDeSenhaAtualInvalida() {
        SenhaAtualInvalidaException ex = new SenhaAtualInvalidaException();
        assertAll(() -> assertEquals("Senha atual inválida", ex.getMessage()),
                () -> assertInstanceOf(RegraDeNegocioException.class, ex));
    }

    @Test
    @DisplayName("Deve criar exceção de usuário não encontrado")
    void deveCriarExcecaoDeUsuarioNaoEncontrado() {
        UsuarioNaoEncontradoException ex = new UsuarioNaoEncontradoException();
        assertAll(() -> assertEquals("Usuário não encontrado", ex.getMessage()),
                () -> assertInstanceOf(RecursoNaoEncontradoException.class, ex));
    }
}
