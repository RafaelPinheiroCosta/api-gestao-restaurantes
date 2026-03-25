package com.rafaelcosta.api_gestao_restaurantes.unit.tipo_usuario;

import com.rafaelcosta.api_gestao_restaurantes.tipo_usuario.exception.TipoUsuarioJaCadastradoException;
import com.rafaelcosta.api_gestao_restaurantes.tipo_usuario.gateway.ITipoUsuarioGateway;
import com.rafaelcosta.api_gestao_restaurantes.tipo_usuario.usecase.CadastrarTipoUsuarioUseCase;
import com.rafaelcosta.api_gestao_restaurantes.tipo_usuario.usecase.dto.CadastrarTipoUsuarioInput;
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
class CadastrarTipoUsuarioUseCaseTest {
    @Mock private ITipoUsuarioGateway tipoUsuarioGateway;
    @InjectMocks private CadastrarTipoUsuarioUseCase useCase;

    @Test
    @DisplayName("Deve cadastrar tipo de usuário quando nome estiver disponível")
    void deveCadastrarTipoDeUsuarioQuandoNomeEstiverDisponivel() {
        when(tipoUsuarioGateway.buscarPorNome("CLIENTE")) .thenReturn(Optional.empty());
        when(tipoUsuarioGateway.salvar(any())).thenReturn(TestDataFactory.tipoUsuarioCliente());
        var output = useCase.run(new CadastrarTipoUsuarioInput("CLIENTE"));
        assertEquals("CLIENTE", output.nome());
    }

    @Test
    @DisplayName("Deve lançar exceção quando nome do tipo já estiver cadastrado")
    void deveLancarExcecaoQuandoNomeDoTipoJaEstiverCadastrado() {
        when(tipoUsuarioGateway.buscarPorNome("CLIENTE")).thenReturn(Optional.of(TestDataFactory.tipoUsuarioCliente()));
        assertThrows(TipoUsuarioJaCadastradoException.class, () -> useCase.run(new CadastrarTipoUsuarioInput("CLIENTE")));
        verify(tipoUsuarioGateway, never()).salvar(any());
    }
}
