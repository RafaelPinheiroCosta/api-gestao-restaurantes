package com.rafaelcosta.api_gestao_restaurantes.unit.tipo_usuario;

import com.rafaelcosta.api_gestao_restaurantes.tipo_usuario.gateway.ITipoUsuarioGateway;
import com.rafaelcosta.api_gestao_restaurantes.tipo_usuario.usecase.ListarTiposUsuarioUseCase;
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
class ListarTiposUsuarioUseCaseTest {
    @Mock private ITipoUsuarioGateway tipoUsuarioGateway;
    @InjectMocks private ListarTiposUsuarioUseCase useCase;

    @Test
    @DisplayName("Deve listar todos os tipos de usuário")
    void deveListarTodosOsTiposDeUsuario() {
        when(tipoUsuarioGateway.listarTodos()).thenReturn(List.of(TestDataFactory.tipoUsuarioCliente(), TestDataFactory.tipoUsuarioDono()));
        assertEquals(2, useCase.run().size());
    }
}
