package com.rafaelcosta.api_gestao_restaurantes.unit.item_cardapio;

import com.rafaelcosta.api_gestao_restaurantes.item_cardapio.gateway.IItemCardapioGateway;
import com.rafaelcosta.api_gestao_restaurantes.item_cardapio.usecase.ExcluirItemCardapioUseCase;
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
class ExcluirItemCardapioUseCaseTest {
    @Mock private IItemCardapioGateway itemCardapioGateway;
    @InjectMocks private ExcluirItemCardapioUseCase useCase;

    @Test
    @DisplayName("Deve excluir item do cardápio quando id existir")
    void deveExcluirItemDoCardapioQuandoIdExistir() {
        when(itemCardapioGateway.buscarPorId(20L)).thenReturn(Optional.of(TestDataFactory.itemCardapio()));
        useCase.run(20L);
        verify(itemCardapioGateway).excluir(20L);
    }
}
