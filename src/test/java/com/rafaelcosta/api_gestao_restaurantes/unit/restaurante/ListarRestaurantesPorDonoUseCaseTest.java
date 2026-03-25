package com.rafaelcosta.api_gestao_restaurantes.unit.restaurante;

import com.rafaelcosta.api_gestao_restaurantes.restaurante.gateway.IRestauranteGateway;
import com.rafaelcosta.api_gestao_restaurantes.restaurante.usecase.ListarRestaurantesPorDonoUseCase;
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
class ListarRestaurantesPorDonoUseCaseTest {
    @Mock private IRestauranteGateway restauranteGateway;
    @InjectMocks private ListarRestaurantesPorDonoUseCase useCase;

    @Test
    @DisplayName("Deve listar restaurantes pelo dono informado")
    void deveListarRestaurantesPeloDonoInformado() {
        when(restauranteGateway.listarPorDonoId(TestDataFactory.usuarioId())).thenReturn(List.of(TestDataFactory.restaurante()));
        assertEquals(1, useCase.run(TestDataFactory.usuarioId()).size());
    }
}
