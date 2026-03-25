package com.rafaelcosta.api_gestao_restaurantes.unit.tipo_usuario;

import com.rafaelcosta.api_gestao_restaurantes.tipo_usuario.exception.TipoUsuarioEmUsoException;
import com.rafaelcosta.api_gestao_restaurantes.tipo_usuario.gateway.ITipoUsuarioGateway;
import com.rafaelcosta.api_gestao_restaurantes.tipo_usuario.usecase.ExcluirTipoUsuarioUseCase;
import com.rafaelcosta.api_gestao_restaurantes.unit.support.TestDataFactory;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ExcluirTipoUsuarioUseCaseTest {
    @Mock private ITipoUsuarioGateway tipoUsuarioGateway;
    @InjectMocks private ExcluirTipoUsuarioUseCase useCase;

    @Test
    @DisplayName("Deve excluir tipo de usuário quando não houver usuário associado")
    void deveExcluirTipoDeUsuarioQuandoNaoHouverUsuarioAssociado() {
        when(tipoUsuarioGateway.buscarPorId(1L)).thenReturn(Optional.of(TestDataFactory.tipoUsuarioCliente()));
        when(tipoUsuarioGateway.existeUsuarioAssociado(1L)).thenReturn(false);
        useCase.run(1L);
        verify(tipoUsuarioGateway).excluir(1L);
    }

    @Test
    @DisplayName("Deve lançar exceção quando tipo de usuário estiver em uso")
    void deveLancarExcecaoQuandoTipoDeUsuarioEstiverEmUso() {
        when(tipoUsuarioGateway.buscarPorId(1L)).thenReturn(Optional.of(TestDataFactory.tipoUsuarioCliente()));
        when(tipoUsuarioGateway.existeUsuarioAssociado(1L)).thenReturn(true);
        assertThrows(TipoUsuarioEmUsoException.class, () -> useCase.run(1L));
    }
}
