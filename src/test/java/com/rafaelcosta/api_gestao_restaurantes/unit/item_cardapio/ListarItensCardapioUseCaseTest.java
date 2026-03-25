package com.rafaelcosta.api_gestao_restaurantes.unit.item_cardapio;

import com.rafaelcosta.api_gestao_restaurantes.item_cardapio.gateway.IItemCardapioGateway;
import com.rafaelcosta.api_gestao_restaurantes.item_cardapio.usecase.ListarItensCardapioUseCase;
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
class ListarItensCardapioUseCaseTest {
    @Mock private IItemCardapioGateway itemCardapioGateway;
    @InjectMocks private ListarItensCardapioUseCase useCase;

    @Test
    @DisplayName("Deve listar todos os itens do cardápio")
    void deveListarTodosOsItensDoCardapio() {
        when(itemCardapioGateway.listarTodos()).thenReturn(List.of(TestDataFactory.itemCardapio()));
        assertEquals(1, useCase.run().size());
    }
}
