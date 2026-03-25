package com.rafaelcosta.api_gestao_restaurantes.unit.restaurante;

import com.rafaelcosta.api_gestao_restaurantes.restaurante.exception.RestauranteNaoEncontradoException;
import com.rafaelcosta.api_gestao_restaurantes.restaurante.gateway.IRestauranteGateway;
import com.rafaelcosta.api_gestao_restaurantes.restaurante.usecase.BuscarRestaurantePorIdUseCase;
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
class BuscarRestaurantePorIdUseCaseTest {
    @Mock private IRestauranteGateway restauranteGateway;
    @InjectMocks private BuscarRestaurantePorIdUseCase useCase;

    @Test
    @DisplayName("Deve retornar restaurante quando id existir")
    void deveRetornarRestauranteQuandoIdExistir() {
        when(restauranteGateway.buscarPorId(10L)).thenReturn(Optional.of(TestDataFactory.restaurante()));
        assertEquals("Restaurante Sabor", useCase.run(10L).nome());
    }

    @Test
    @DisplayName("Deve lançar exceção quando restaurante não existir")
    void deveLancarExcecaoQuandoRestauranteNaoExistir() {
        when(restauranteGateway.buscarPorId(10L)).thenReturn(Optional.empty());
        assertThrows(RestauranteNaoEncontradoException.class, () -> useCase.run(10L));
    }
}
