package com.rafaelcosta.api_gestao_restaurantes.unit.item_cardapio;

import com.rafaelcosta.api_gestao_restaurantes.item_cardapio.gateway.IItemCardapioGateway;
import com.rafaelcosta.api_gestao_restaurantes.item_cardapio.usecase.ListarItensCardapioPorRestauranteUseCase;
import com.rafaelcosta.api_gestao_restaurantes.unit.support.TestDataFactory;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ListarItensCardapioPorRestauranteUseCaseTest {
    @Mock private IItemCardapioGateway itemCardapioGateway;
    @InjectMocks private ListarItensCardapioPorRestauranteUseCase useCase;

    @Test
    @DisplayName("Deve listar itens do cardápio pelo restaurante informado")
    void deveListarItensDoCardapioPeloRestauranteInformado() {
        when(itemCardapioGateway.listarPorRestauranteId(10L)).thenReturn(List.of(TestDataFactory.itemCardapio()));
        assertEquals(1, useCase.run(10L).size());
    }
}
