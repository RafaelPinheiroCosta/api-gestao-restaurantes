package com.rafaelcosta.api_gestao_restaurantes.unit.restaurante;

import com.rafaelcosta.api_gestao_restaurantes.restaurante.exception.DonoRestauranteInvalidoException;
import com.rafaelcosta.api_gestao_restaurantes.restaurante.gateway.IRestauranteGateway;
import com.rafaelcosta.api_gestao_restaurantes.restaurante.usecase.CadastrarRestauranteUseCase;
import com.rafaelcosta.api_gestao_restaurantes.restaurante.usecase.dto.CadastrarRestauranteInput;
import com.rafaelcosta.api_gestao_restaurantes.unit.support.TestDataFactory;
import com.rafaelcosta.api_gestao_restaurantes.usuario.gateway.IUsuarioGateway;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CadastrarRestauranteUseCaseTest {
    @Mock private IRestauranteGateway restauranteGateway;
    @Mock private IUsuarioGateway usuarioGateway;
    @InjectMocks private CadastrarRestauranteUseCase useCase;

    private CadastrarRestauranteInput input() {
        return new CadastrarRestauranteInput("Restaurante Sabor", TestDataFactory.endereco(), "Brasileira", "08:00-22:00", TestDataFactory.usuarioId());
    }

    @Test
    @DisplayName("Deve cadastrar restaurante quando dono possuir perfil válido")
    void deveCadastrarRestauranteQuandoDonoPossuirPerfilValido() {
        when(usuarioGateway.buscarPorId(TestDataFactory.usuarioId())).thenReturn(Optional.of(TestDataFactory.usuarioDono()));
        when(restauranteGateway.salvar(any())).thenReturn(TestDataFactory.restaurante());
        var output = useCase.run(input());
        assertEquals("Restaurante Sabor", output.nome());
    }

    @Test
    @DisplayName("Deve lançar exceção quando dono não possuir perfil de dono")
    void deveLancarExcecaoQuandoDonoNaoPossuirPerfilDeDono() {
        when(usuarioGateway.buscarPorId(TestDataFactory.usuarioId())).thenReturn(Optional.of(TestDataFactory.usuarioCliente()));
        assertThrows(DonoRestauranteInvalidoException.class, () -> useCase.run(input()));
        verify(restauranteGateway, never()).salvar(any());
    }
}
