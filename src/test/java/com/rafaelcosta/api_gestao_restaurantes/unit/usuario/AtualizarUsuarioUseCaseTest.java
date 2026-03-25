package com.rafaelcosta.api_gestao_restaurantes.unit.usuario;

import com.rafaelcosta.api_gestao_restaurantes.auth.exception.UsuarioNaoAutenticadoException;
import com.rafaelcosta.api_gestao_restaurantes.auth.gateway.IAuthenticatedUserGateway;
import com.rafaelcosta.api_gestao_restaurantes.unit.support.TestDataFactory;
import com.rafaelcosta.api_gestao_restaurantes.usuario.exception.AlteracaoUsuarioNaoPermitidaException;
import com.rafaelcosta.api_gestao_restaurantes.usuario.exception.EmailJaCadastradoException;
import com.rafaelcosta.api_gestao_restaurantes.usuario.exception.LoginJaCadastradoException;
import com.rafaelcosta.api_gestao_restaurantes.usuario.gateway.IUsuarioGateway;
import com.rafaelcosta.api_gestao_restaurantes.usuario.usecase.AtualizarUsuarioUseCase;
import com.rafaelcosta.api_gestao_restaurantes.usuario.usecase.dto.AtualizarUsuarioInput;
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
class AtualizarUsuarioUseCaseTest {
    @Mock private IUsuarioGateway usuarioGateway;
    @Mock private IAuthenticatedUserGateway authenticatedUserGateway;
    @InjectMocks private AtualizarUsuarioUseCase useCase;

    private AtualizarUsuarioInput input() {
        return new AtualizarUsuarioInput("João Atualizado", "joao.atualizado@email.com", "joao-novo", 1L, TestDataFactory.endereco());
    }

    @Test
    @DisplayName("Deve atualizar usuário quando o próprio usuário estiver autenticado")
    void deveAtualizarUsuarioQuandoOProprioUsuarioEstiverAutenticado() {
        var usuario = TestDataFactory.usuarioCliente();
        when(authenticatedUserGateway.obterUsuarioAutenticado()).thenReturn(Optional.of(TestDataFactory.authenticatedCliente()));
        when(usuarioGateway.buscarPorId(usuario.getId())).thenReturn(Optional.of(usuario));
        when(usuarioGateway.buscarPorEmail("joao.atualizado@email.com")).thenReturn(Optional.empty());
        when(usuarioGateway.buscarPorLogin("joao-novo")).thenReturn(Optional.empty());
        when(usuarioGateway.atualizar(any())).thenReturn(usuario);

        var output = useCase.run(usuario.getId(), input());

        assertEquals(usuario.getId(), output.id());
        verify(usuarioGateway).atualizar(any());
    }

    @Test
    @DisplayName("Deve lançar exceção quando não houver usuário autenticado")
    void deveLancarExcecaoQuandoNaoHouverUsuarioAutenticado() {
        when(authenticatedUserGateway.obterUsuarioAutenticado()).thenReturn(Optional.empty());
        assertThrows(UsuarioNaoAutenticadoException.class, () -> useCase.run(TestDataFactory.usuarioId(), input()));
    }

    @Test
    @DisplayName("Deve lançar exceção quando usuário não tiver permissão para atualizar outro usuário")
    void deveLancarExcecaoQuandoUsuarioNaoTiverPermissaoParaAtualizarOutroUsuario() {
        when(authenticatedUserGateway.obterUsuarioAutenticado()).thenReturn(Optional.of(TestDataFactory.authenticatedOutroCliente()));
        assertThrows(AlteracaoUsuarioNaoPermitidaException.class, () -> useCase.run(TestDataFactory.usuarioId(), input()));
    }

    @Test
    @DisplayName("Deve lançar exceção quando email já estiver cadastrado por outro usuário")
    void deveLancarExcecaoQuandoEmailJaEstiverCadastradoPorOutroUsuario() {
        var usuario = TestDataFactory.usuarioCliente();
        when(authenticatedUserGateway.obterUsuarioAutenticado()).thenReturn(Optional.of(TestDataFactory.authenticatedCliente()));
        when(usuarioGateway.buscarPorId(usuario.getId())).thenReturn(Optional.of(usuario));
        when(usuarioGateway.buscarPorEmail("joao.atualizado@email.com")).thenReturn(Optional.of(TestDataFactory.outroUsuarioCliente()));

        assertThrows(EmailJaCadastradoException.class, () -> useCase.run(usuario.getId(), input()));
    }

    @Test
    @DisplayName("Deve lançar exceção quando login já estiver cadastrado por outro usuário")
    void deveLancarExcecaoQuandoLoginJaEstiverCadastradoPorOutroUsuario() {
        var usuario = TestDataFactory.usuarioCliente();
        when(authenticatedUserGateway.obterUsuarioAutenticado()).thenReturn(Optional.of(TestDataFactory.authenticatedCliente()));
        when(usuarioGateway.buscarPorId(usuario.getId())).thenReturn(Optional.of(usuario));
        when(usuarioGateway.buscarPorEmail("joao.atualizado@email.com")).thenReturn(Optional.empty());
        when(usuarioGateway.buscarPorLogin("joao-novo")).thenReturn(Optional.of(TestDataFactory.outroUsuarioCliente()));

        assertThrows(LoginJaCadastradoException.class, () -> useCase.run(usuario.getId(), input()));
    }
}
