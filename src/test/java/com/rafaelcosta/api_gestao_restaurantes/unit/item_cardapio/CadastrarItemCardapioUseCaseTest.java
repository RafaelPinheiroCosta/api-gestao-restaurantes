package com.rafaelcosta.api_gestao_restaurantes.unit.item_cardapio;

import com.rafaelcosta.api_gestao_restaurantes.item_cardapio.gateway.IItemCardapioGateway;
import com.rafaelcosta.api_gestao_restaurantes.item_cardapio.usecase.CadastrarItemCardapioUseCase;
import com.rafaelcosta.api_gestao_restaurantes.item_cardapio.usecase.dto.CadastrarItemCardapioInput;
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

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CadastrarItemCardapioUseCaseTest {
    @Mock private IItemCardapioGateway itemCardapioGateway;
    @Mock private IRestauranteGateway restauranteGateway;
    @InjectMocks private CadastrarItemCardapioUseCase useCase;

    @Test
    @DisplayName("Deve cadastrar item quando restaurante existir")
    void deveCadastrarItemQuandoRestauranteExistir() {
        when(restauranteGateway.buscarPorId(10L)).thenReturn(Optional.of(TestDataFactory.restaurante()));
        when(itemCardapioGateway.salvar(any())).thenReturn(TestDataFactory.itemCardapio());
        var output = useCase.run(new CadastrarItemCardapioInput(10L, "Prato", "Descrição", new BigDecimal("10.00"), false, "/img.png"));
        assertEquals(20L, output.id());
    }
}
