package com.rafaelcosta.api_gestao_restaurantes.unit.usuario;

import com.rafaelcosta.api_gestao_restaurantes.unit.support.TestDataFactory;
import com.rafaelcosta.api_gestao_restaurantes.usuario.gateway.IUsuarioGateway;
import com.rafaelcosta.api_gestao_restaurantes.usuario.usecase.BuscarUsuariosPorNomeUseCase;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class BuscarUsuariosPorNomeUseCaseTest {
    @Mock private IUsuarioGateway usuarioGateway;
    @InjectMocks private BuscarUsuariosPorNomeUseCase useCase;

    @Test
    @DisplayName("Deve retornar lista de usuários filtrada por nome")
    void deveRetornarListaDeUsuariosFiltradaPorNome() {
        when(usuarioGateway.buscarPorNome("João")).thenReturn(List.of(TestDataFactory.usuarioCliente()));
        var output = useCase.run("João");
        assertEquals(1, output.size());
        assertEquals("João da Silva", output.getFirst().nome());
    }
}
