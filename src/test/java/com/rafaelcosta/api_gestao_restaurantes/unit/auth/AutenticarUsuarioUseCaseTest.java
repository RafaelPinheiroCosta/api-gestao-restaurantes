package com.rafaelcosta.api_gestao_restaurantes.unit.auth;

import com.rafaelcosta.api_gestao_restaurantes.auth.exception.CredenciaisInvalidasException;
import com.rafaelcosta.api_gestao_restaurantes.auth.gateway.IAuthGateway;
import com.rafaelcosta.api_gestao_restaurantes.auth.gateway.ITokenGateway;
import com.rafaelcosta.api_gestao_restaurantes.auth.usecase.AutenticarUsuarioUseCase;
import com.rafaelcosta.api_gestao_restaurantes.auth.usecase.dto.LoginInput;
import com.rafaelcosta.api_gestao_restaurantes.infrastructure.gateway.IPasswordHashGateway;
import com.rafaelcosta.api_gestao_restaurantes.unit.support.TestDataFactory;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AutenticarUsuarioUseCaseTest {
    @Mock private IAuthGateway authGateway;
    @Mock private IPasswordHashGateway passwordGateway;
    @Mock private ITokenGateway tokenGateway;
    @InjectMocks private AutenticarUsuarioUseCase useCase;

    @Test
    @DisplayName("Deve autenticar quando login e senha forem válidos")
    void deveAutenticarQuandoLoginESenhaForemValidos() {
        var input = new LoginInput("joao", "Senha@123");
        var authUser = TestDataFactory.authUserCliente();
        when(authGateway.buscarPorLogin("joao")).thenReturn(Optional.of(authUser));
        when(passwordGateway.verificar("Senha@123", "hash-atual")).thenReturn(true);
        when(tokenGateway.gerarToken(authUser)).thenReturn("jwt-token");

        var output = useCase.run(input);

        assertEquals("jwt-token", output.token());
        assertEquals("Bearer", output.tipo());
        assertEquals("ROLE_CLIENTE", output.role());
        verify(tokenGateway).gerarToken(authUser);
    }

    @Test
    @DisplayName("Deve lançar exceção quando login não existir")
    void deveLancarExcecaoQuandoLoginNaoExistir() {
        when(authGateway.buscarPorLogin("joao")).thenReturn(Optional.empty());

        assertThrows(CredenciaisInvalidasException.class, () -> useCase.run(new LoginInput("joao", "Senha@123")));
        verify(passwordGateway, never()).verificar(anyString(), anyString());
    }

    @Test
    @DisplayName("Deve lançar exceção quando senha estiver inválida")
    void deveLancarExcecaoQuandoSenhaEstiverInvalida() {
        var authUser = TestDataFactory.authUserCliente();
        when(authGateway.buscarPorLogin("joao")).thenReturn(Optional.of(authUser));
        when(passwordGateway.verificar("errada", "hash-atual")).thenReturn(false);

        assertThrows(CredenciaisInvalidasException.class, () -> useCase.run(new LoginInput("joao", "errada")));
        verify(tokenGateway, never()).gerarToken(any());
    }
}
