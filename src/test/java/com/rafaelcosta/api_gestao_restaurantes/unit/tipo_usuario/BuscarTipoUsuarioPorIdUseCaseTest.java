package com.rafaelcosta.api_gestao_restaurantes.unit.tipo_usuario;

import com.rafaelcosta.api_gestao_restaurantes.tipo_usuario.exception.TipoUsuarioNaoEncontradoException;
import com.rafaelcosta.api_gestao_restaurantes.tipo_usuario.gateway.ITipoUsuarioGateway;
import com.rafaelcosta.api_gestao_restaurantes.tipo_usuario.usecase.BuscarTipoUsuarioPorIdUseCase;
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
class BuscarTipoUsuarioPorIdUseCaseTest {
    @Mock private ITipoUsuarioGateway tipoUsuarioGateway;
    @InjectMocks private BuscarTipoUsuarioPorIdUseCase useCase;

    @Test
    @DisplayName("Deve retornar tipo de usuário quando id existir")
    void deveRetornarTipoDeUsuarioQuandoIdExistir() {
        when(tipoUsuarioGateway.buscarPorId(1L)).thenReturn(Optional.of(TestDataFactory.tipoUsuarioCliente()));
        var output = useCase.run(1L);
        assertEquals("CLIENTE", output.nome());
    }

    @Test
    @DisplayName("Deve lançar exceção quando tipo de usuário não existir")
    void deveLancarExcecaoQuandoTipoDeUsuarioNaoExistir() {
        when(tipoUsuarioGateway.buscarPorId(1L)).thenReturn(Optional.empty());
        assertThrows(TipoUsuarioNaoEncontradoException.class, () -> useCase.run(1L));
    }
}
