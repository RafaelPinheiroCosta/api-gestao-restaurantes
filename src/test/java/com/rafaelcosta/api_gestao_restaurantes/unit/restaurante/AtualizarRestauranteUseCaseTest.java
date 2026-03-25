package com.rafaelcosta.api_gestao_restaurantes.unit.restaurante;

import com.rafaelcosta.api_gestao_restaurantes.restaurante.exception.DonoRestauranteInvalidoException;
import com.rafaelcosta.api_gestao_restaurantes.restaurante.gateway.IRestauranteGateway;
import com.rafaelcosta.api_gestao_restaurantes.restaurante.usecase.AtualizarRestauranteUseCase;
import com.rafaelcosta.api_gestao_restaurantes.restaurante.usecase.dto.AtualizarRestauranteInput;
import com.rafaelcosta.api_gestao_restaurantes.unit.support.TestDataFactory;
import com.rafaelcosta.api_gestao_restaurantes.usuario.gateway.IUsuarioGateway;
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
class AtualizarRestauranteUseCaseTest {
    @Mock private IRestauranteGateway restauranteGateway;
    @Mock private IUsuarioGateway usuarioGateway;
    @InjectMocks private AtualizarRestauranteUseCase useCase;

    private AtualizarRestauranteInput input() {
        return new AtualizarRestauranteInput("Restaurante Atualizado", TestDataFactory.endereco(), "Italiana", "10:00-23:00", TestDataFactory.usuarioId());
    }

    @Test
    @DisplayName("Deve atualizar restaurante quando dono informado possuir perfil válido")
    void deveAtualizarRestauranteQuandoDonoInformadoPossuirPerfilValido() {
        when(restauranteGateway.buscarPorId(10L)).thenReturn(Optional.of(TestDataFactory.restaurante()));
        when(usuarioGateway.buscarPorId(TestDataFactory.usuarioId())).thenReturn(Optional.of(TestDataFactory.usuarioDono()));
        when(restauranteGateway.atualizar(any())).thenReturn(TestDataFactory.restaurante());
        var output = useCase.run(10L, input());
        assertEquals(10L, output.id());
    }

    @Test
    @DisplayName("Deve lançar exceção quando dono informado não possuir perfil válido")
    void deveLancarExcecaoQuandoDonoInformadoNaoPossuirPerfilValido() {
        when(restauranteGateway.buscarPorId(10L)).thenReturn(Optional.of(TestDataFactory.restaurante()));
        when(usuarioGateway.buscarPorId(TestDataFactory.usuarioId())).thenReturn(Optional.of(TestDataFactory.usuarioCliente()));
        assertThrows(DonoRestauranteInvalidoException.class, () -> useCase.run(10L, input()));
    }
}
