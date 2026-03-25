package com.rafaelcosta.api_gestao_restaurantes.unit.usuario;

import com.rafaelcosta.api_gestao_restaurantes.unit.support.TestDataFactory;
import com.rafaelcosta.api_gestao_restaurantes.usuario.exception.UsuarioNaoEncontradoException;
import com.rafaelcosta.api_gestao_restaurantes.usuario.gateway.IUsuarioGateway;
import com.rafaelcosta.api_gestao_restaurantes.usuario.usecase.BuscarUsuarioPorIdUseCase;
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
class BuscarUsuarioPorIdUseCaseTest {
    @Mock private IUsuarioGateway usuarioGateway;
    @InjectMocks private BuscarUsuarioPorIdUseCase useCase;

    @Test
    @DisplayName("Deve retornar usuário quando id existir")
    void deveRetornarUsuarioQuandoIdExistir() {
        when(usuarioGateway.buscarPorId(TestDataFactory.usuarioId())).thenReturn(Optional.of(TestDataFactory.usuarioCliente()));
        var output = useCase.run(TestDataFactory.usuarioId());
        assertEquals("João da Silva", output.nome());
    }

    @Test
    @DisplayName("Deve lançar exceção quando usuário não for encontrado")
    void deveLancarExcecaoQuandoUsuarioNaoForEncontrado() {
        when(usuarioGateway.buscarPorId(TestDataFactory.usuarioId())).thenReturn(Optional.empty());
        assertThrows(UsuarioNaoEncontradoException.class, () -> useCase.run(TestDataFactory.usuarioId()));
    }
}
