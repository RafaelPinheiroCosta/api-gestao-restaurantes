package com.rafaelcosta.api_gestao_restaurantes.unit.item_cardapio;

import com.rafaelcosta.api_gestao_restaurantes.item_cardapio.exception.ItemCardapioNaoEncontradoException;
import com.rafaelcosta.api_gestao_restaurantes.item_cardapio.gateway.IItemCardapioGateway;
import com.rafaelcosta.api_gestao_restaurantes.item_cardapio.usecase.BuscarItemCardapioPorIdUseCase;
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
class BuscarItemCardapioPorIdUseCaseTest {
    @Mock private IItemCardapioGateway itemCardapioGateway;
    @InjectMocks private BuscarItemCardapioPorIdUseCase useCase;

    @Test
    @DisplayName("Deve retornar item quando id existir")
    void deveRetornarItemQuandoIdExistir() {
        when(itemCardapioGateway.buscarPorId(20L)).thenReturn(Optional.of(TestDataFactory.itemCardapio()));
        assertEquals("Prato Feito", useCase.run(20L).nome());
    }

    @Test
    @DisplayName("Deve lançar exceção quando item não existir")
    void deveLancarExcecaoQuandoItemNaoExistir() {
        when(itemCardapioGateway.buscarPorId(20L)).thenReturn(Optional.empty());
        assertThrows(ItemCardapioNaoEncontradoException.class, () -> useCase.run(20L));
    }
}
