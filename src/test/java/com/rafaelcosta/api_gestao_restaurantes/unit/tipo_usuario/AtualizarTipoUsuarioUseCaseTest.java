package com.rafaelcosta.api_gestao_restaurantes.unit.tipo_usuario;

import com.rafaelcosta.api_gestao_restaurantes.tipo_usuario.exception.TipoUsuarioJaCadastradoException;
import com.rafaelcosta.api_gestao_restaurantes.tipo_usuario.gateway.ITipoUsuarioGateway;
import com.rafaelcosta.api_gestao_restaurantes.tipo_usuario.usecase.AtualizarTipoUsuarioUseCase;
import com.rafaelcosta.api_gestao_restaurantes.tipo_usuario.usecase.dto.AtualizarTipoUsuarioInput;
import com.rafaelcosta.api_gestao_restaurantes.unit.support.TestDataFactory;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AtualizarTipoUsuarioUseCaseTest {
    @Mock private ITipoUsuarioGateway tipoUsuarioGateway;
    @InjectMocks private AtualizarTipoUsuarioUseCase useCase;

    @Test
    @DisplayName("Deve atualizar tipo de usuário quando nome estiver disponível")
    void deveAtualizarTipoDeUsuarioQuandoNomeEstiverDisponivel() {
        when(tipoUsuarioGateway.buscarPorId(1L)).thenReturn(Optional.of(TestDataFactory.tipoUsuarioCliente()));
        when(tipoUsuarioGateway.buscarPorNome("CLIENTE_ATUALIZADO")).thenReturn(Optional.empty());
        when(tipoUsuarioGateway.atualizar(any())).thenReturn(TestDataFactory.tipoUsuarioCliente());
        var output = useCase.run(1L, new AtualizarTipoUsuarioInput("CLIENTE_ATUALIZADO"));
        assertEquals(1L, output.id());
    }

    @Test
    @DisplayName("Deve lançar exceção quando outro tipo com mesmo nome já existir")
    void deveLancarExcecaoQuandoOutroTipoComMesmoNomeJaExistir() {
        when(tipoUsuarioGateway.buscarPorId(1L)).thenReturn(Optional.of(TestDataFactory.tipoUsuarioCliente()));
        when(tipoUsuarioGateway.buscarPorNome("DONO_RESTAURANTE")).thenReturn(Optional.of(TestDataFactory.tipoUsuarioDono()));
        assertThrows(TipoUsuarioJaCadastradoException.class, () -> useCase.run(1L, new AtualizarTipoUsuarioInput("DONO_RESTAURANTE")));
        verify(tipoUsuarioGateway, never()).atualizar(any());
    }
}
