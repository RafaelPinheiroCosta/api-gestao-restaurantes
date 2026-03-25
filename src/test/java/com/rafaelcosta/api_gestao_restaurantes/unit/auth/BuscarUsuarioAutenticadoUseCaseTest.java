package com.rafaelcosta.api_gestao_restaurantes.unit.auth;

import com.rafaelcosta.api_gestao_restaurantes.auth.exception.UsuarioNaoAutenticadoException;
import com.rafaelcosta.api_gestao_restaurantes.auth.gateway.IAuthenticatedUserGateway;
import com.rafaelcosta.api_gestao_restaurantes.auth.usecase.BuscarUsuarioAutenticadoUseCase;
import com.rafaelcosta.api_gestao_restaurantes.unit.support.TestDataFactory;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class BuscarUsuarioAutenticadoUseCaseTest {
    @Mock private IAuthenticatedUserGateway authenticatedUserGateway;
    @InjectMocks private BuscarUsuarioAutenticadoUseCase useCase;

    @Test
    @DisplayName("Deve retornar usuário autenticado quando existir no contexto")
    void deveRetornarUsuarioAutenticadoQuandoExistirNoContexto() {
        when(authenticatedUserGateway.obterUsuarioAutenticado()).thenReturn(Optional.of(TestDataFactory.authenticatedCliente()));
        var output = useCase.run();
        assertEquals("joao", output.login());
    }

    @Test
    @DisplayName("Deve lançar exceção quando não houver usuário autenticado")
    void deveLancarExcecaoQuandoNaoHouverUsuarioAutenticado() {
        when(authenticatedUserGateway.obterUsuarioAutenticado()).thenReturn(Optional.empty());
        assertThrows(UsuarioNaoAutenticadoException.class, useCase::run);
    }
}
