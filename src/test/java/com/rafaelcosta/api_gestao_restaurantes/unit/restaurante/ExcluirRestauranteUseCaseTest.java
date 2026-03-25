package com.rafaelcosta.api_gestao_restaurantes.unit.restaurante;

import com.rafaelcosta.api_gestao_restaurantes.restaurante.gateway.IRestauranteGateway;
import com.rafaelcosta.api_gestao_restaurantes.restaurante.usecase.ExcluirRestauranteUseCase;
import com.rafaelcosta.api_gestao_restaurantes.unit.support.TestDataFactory;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ExcluirRestauranteUseCaseTest {
    @Mock private IRestauranteGateway restauranteGateway;
    @InjectMocks private ExcluirRestauranteUseCase useCase;

    @Test
    @DisplayName("Deve excluir restaurante quando id existir")
    void deveExcluirRestauranteQuandoIdExistir() {
        when(restauranteGateway.buscarPorId(10L)).thenReturn(Optional.of(TestDataFactory.restaurante()));
        useCase.run(10L);
        verify(restauranteGateway).excluir(10L);
    }
}
