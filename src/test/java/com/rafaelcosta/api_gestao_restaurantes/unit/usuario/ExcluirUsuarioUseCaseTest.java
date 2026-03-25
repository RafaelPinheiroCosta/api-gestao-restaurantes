package com.rafaelcosta.api_gestao_restaurantes.unit.usuario;

import com.rafaelcosta.api_gestao_restaurantes.auth.exception.UsuarioNaoAutenticadoException;
import com.rafaelcosta.api_gestao_restaurantes.auth.gateway.IAuthenticatedUserGateway;
import com.rafaelcosta.api_gestao_restaurantes.unit.support.TestDataFactory;
import com.rafaelcosta.api_gestao_restaurantes.usuario.exception.ExclusaoUsuarioNaoPermitidaException;
import com.rafaelcosta.api_gestao_restaurantes.usuario.gateway.IUsuarioGateway;
import com.rafaelcosta.api_gestao_restaurantes.usuario.usecase.ExcluirUsuarioUseCase;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ExcluirUsuarioUseCaseTest {
    @Mock private IUsuarioGateway usuarioGateway;
    @Mock private IAuthenticatedUserGateway authenticatedUserGateway;
    @InjectMocks private ExcluirUsuarioUseCase useCase;

    @Test
    @DisplayName("Deve excluir usuário quando o próprio usuário estiver autenticado")
    void deveExcluirUsuarioQuandoOProprioUsuarioEstiverAutenticado() {
        when(authenticatedUserGateway.obterUsuarioAutenticado()).thenReturn(Optional.of(TestDataFactory.authenticatedCliente()));
        when(usuarioGateway.buscarPorId(TestDataFactory.usuarioId())).thenReturn(Optional.of(TestDataFactory.usuarioCliente()));

        useCase.run(TestDataFactory.usuarioId());

        verify(usuarioGateway).excluir(TestDataFactory.usuarioId());
    }

    @Test
    @DisplayName("Deve lançar exceção quando não houver usuário autenticado")
    void deveLancarExcecaoQuandoNaoHouverUsuarioAutenticado() {
        when(authenticatedUserGateway.obterUsuarioAutenticado()).thenReturn(Optional.empty());
        assertThrows(UsuarioNaoAutenticadoException.class, () -> useCase.run(TestDataFactory.usuarioId()));
    }

    @Test
    @DisplayName("Deve lançar exceção quando usuário não tiver permissão para excluir outro usuário")
    void deveLancarExcecaoQuandoUsuarioNaoTiverPermissaoParaExcluirOutroUsuario() {
        when(authenticatedUserGateway.obterUsuarioAutenticado()).thenReturn(Optional.of(TestDataFactory.authenticatedOutroCliente()));
        assertThrows(ExclusaoUsuarioNaoPermitidaException.class, () -> useCase.run(TestDataFactory.usuarioId()));
    }
}
