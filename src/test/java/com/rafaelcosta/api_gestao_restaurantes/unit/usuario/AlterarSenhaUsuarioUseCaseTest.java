package com.rafaelcosta.api_gestao_restaurantes.unit.usuario;

import com.rafaelcosta.api_gestao_restaurantes.auth.exception.UsuarioNaoAutenticadoException;
import com.rafaelcosta.api_gestao_restaurantes.auth.gateway.IAuthenticatedUserGateway;
import com.rafaelcosta.api_gestao_restaurantes.infrastructure.gateway.IPasswordHashGateway;
import com.rafaelcosta.api_gestao_restaurantes.unit.support.TestDataFactory;
import com.rafaelcosta.api_gestao_restaurantes.usuario.exception.AlteracaoSenhaNaoPermitidaException;
import com.rafaelcosta.api_gestao_restaurantes.usuario.exception.SenhaAtualInvalidaException;
import com.rafaelcosta.api_gestao_restaurantes.usuario.gateway.IUsuarioGateway;
import com.rafaelcosta.api_gestao_restaurantes.usuario.usecase.AlterarSenhaUsuarioUseCase;
import com.rafaelcosta.api_gestao_restaurantes.usuario.usecase.dto.AlterarSenhaUsuarioInput;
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
class AlterarSenhaUsuarioUseCaseTest {
    @Mock private IUsuarioGateway usuarioGateway;
    @Mock private IPasswordHashGateway passwordHashGateway;
    @Mock private IAuthenticatedUserGateway authenticatedUserGateway;
    @InjectMocks private AlterarSenhaUsuarioUseCase useCase;

    @Test
    @DisplayName("Deve alterar senha quando usuário autenticado for o próprio usuário")
    void deveAlterarSenhaQuandoUsuarioAutenticadoForOProprioUsuario() {
        var usuario = TestDataFactory.usuarioCliente();
        when(authenticatedUserGateway.obterUsuarioAutenticado()).thenReturn(Optional.of(TestDataFactory.authenticatedCliente()));
        when(usuarioGateway.buscarPorId(usuario.getId())).thenReturn(Optional.of(usuario));
        when(passwordHashGateway.verificar("Senha@123", "hash-atual")).thenReturn(true);
        when(passwordHashGateway.gerarHash("Nova@123")).thenReturn("novo-hash");
        when(usuarioGateway.atualizar(any())).thenReturn(usuario);

        var output = useCase.run(usuario.getId(), new AlterarSenhaUsuarioInput("Senha@123", "Nova@123"));

        assertEquals(usuario.getId(), output.id());
        verify(usuarioGateway).atualizar(any());
    }

    @Test
    @DisplayName("Deve lançar exceção quando não houver usuário autenticado")
    void deveLancarExcecaoQuandoNaoHouverUsuarioAutenticado() {
        when(authenticatedUserGateway.obterUsuarioAutenticado()).thenReturn(Optional.empty());
        assertThrows(UsuarioNaoAutenticadoException.class,
                () -> useCase.run(TestDataFactory.usuarioId(), new AlterarSenhaUsuarioInput("a", "b")));
    }

    @Test
    @DisplayName("Deve lançar exceção quando usuário tentar alterar senha de outro usuário")
    void deveLancarExcecaoQuandoUsuarioTentarAlterarSenhaDeOutroUsuario() {
        when(authenticatedUserGateway.obterUsuarioAutenticado()).thenReturn(Optional.of(TestDataFactory.authenticatedOutroCliente()));
        assertThrows(AlteracaoSenhaNaoPermitidaException.class,
                () -> useCase.run(TestDataFactory.usuarioId(), new AlterarSenhaUsuarioInput("a", "b")));
    }

    @Test
    @DisplayName("Deve lançar exceção quando senha atual estiver inválida")
    void deveLancarExcecaoQuandoSenhaAtualEstiverInvalida() {
        var usuario = TestDataFactory.usuarioCliente();
        when(authenticatedUserGateway.obterUsuarioAutenticado()).thenReturn(Optional.of(TestDataFactory.authenticatedCliente()));
        when(usuarioGateway.buscarPorId(usuario.getId())).thenReturn(Optional.of(usuario));
        when(passwordHashGateway.verificar("errada", "hash-atual")).thenReturn(false);

        assertThrows(SenhaAtualInvalidaException.class,
                () -> useCase.run(usuario.getId(), new AlterarSenhaUsuarioInput("errada", "Nova@123")));
    }
}
