package com.rafaelcosta.api_gestao_restaurantes.unit.item_cardapio;

import com.rafaelcosta.api_gestao_restaurantes.item_cardapio.exception.ItemCardapioNaoEncontradoException;
import com.rafaelcosta.api_gestao_restaurantes.item_cardapio.gateway.IItemCardapioGateway;
import com.rafaelcosta.api_gestao_restaurantes.item_cardapio.usecase.AtualizarItemCardapioUseCase;
import com.rafaelcosta.api_gestao_restaurantes.item_cardapio.usecase.dto.AtualizarItemCardapioInput;
import com.rafaelcosta.api_gestao_restaurantes.restaurante.gateway.IRestauranteGateway;
import com.rafaelcosta.api_gestao_restaurantes.unit.support.TestDataFactory;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class AtualizarItemCardapioUseCaseTest {
    @Mock private IItemCardapioGateway itemCardapioGateway;
    @Mock private IRestauranteGateway restauranteGateway;
    @InjectMocks private AtualizarItemCardapioUseCase useCase;

    private AtualizarItemCardapioInput input() { return new AtualizarItemCardapioInput(10L, "Prato", "Descrição", new BigDecimal("12.00"), true, "/img2.png"); }

    @Test
    @DisplayName("Deve atualizar item quando item e restaurante existirem")
    void deveAtualizarItemQuandoItemERestauranteExistirem() {
        when(restauranteGateway.buscarPorId(10L)).thenReturn(Optional.of(TestDataFactory.restaurante()));
        when(itemCardapioGateway.buscarPorId(20L)).thenReturn(Optional.of(TestDataFactory.itemCardapio()));
        when(itemCardapioGateway.atualizar(any())).thenReturn(TestDataFactory.itemCardapio());
        assertEquals(20L, useCase.run(20L, input()).id());
    }

    @Test
    @DisplayName("Deve lançar exceção quando item não existir")
    void deveLancarExcecaoQuandoItemNaoExistir() {
        when(restauranteGateway.buscarPorId(10L)).thenReturn(Optional.of(TestDataFactory.restaurante()));
        when(itemCardapioGateway.buscarPorId(20L)).thenReturn(Optional.empty());
        assertThrows(ItemCardapioNaoEncontradoException.class, () -> useCase.run(20L, input()));
    }
}
