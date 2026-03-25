package com.rafaelcosta.api_gestao_restaurantes.unit.usuario;

import com.rafaelcosta.api_gestao_restaurantes.auth.exception.UsuarioNaoAutenticadoException;
import com.rafaelcosta.api_gestao_restaurantes.auth.gateway.IAuthenticatedUserGateway;
import com.rafaelcosta.api_gestao_restaurantes.unit.support.TestDataFactory;
import com.rafaelcosta.api_gestao_restaurantes.usuario.exception.AlteracaoEnderecoNaoPermitidaException;
import com.rafaelcosta.api_gestao_restaurantes.usuario.gateway.IUsuarioGateway;
import com.rafaelcosta.api_gestao_restaurantes.usuario.usecase.AdicionarOuAtualizarEnderecoUsuarioUseCase;
import com.rafaelcosta.api_gestao_restaurantes.usuario.usecase.dto.SalvarEnderecoUsuarioInput;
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
class AdicionarOuAtualizarEnderecoUsuarioUseCaseTest {
    @Mock private IUsuarioGateway usuarioGateway;
    @Mock private IAuthenticatedUserGateway authenticatedUserGateway;
    @InjectMocks private AdicionarOuAtualizarEnderecoUsuarioUseCase useCase;

    @Test
    @DisplayName("Deve salvar endereço quando o próprio usuário estiver autenticado")
    void deveSalvarEnderecoQuandoOProprioUsuarioEstiverAutenticado() {
        var usuario = TestDataFactory.usuarioCliente();
        var input = new SalvarEnderecoUsuarioInput(TestDataFactory.endereco());
        when(authenticatedUserGateway.obterUsuarioAutenticado()).thenReturn(Optional.of(TestDataFactory.authenticatedCliente()));
        when(usuarioGateway.buscarPorId(usuario.getId())).thenReturn(Optional.of(usuario));
        when(usuarioGateway.atualizar(any())).thenReturn(usuario);

        var output = useCase.run(usuario.getId(), input);

        assertEquals(usuario.getId(), output.id());
        verify(usuarioGateway).atualizar(any());
    }

    @Test
    @DisplayName("Deve lançar exceção quando não houver usuário autenticado")
    void deveLancarExcecaoQuandoNaoHouverUsuarioAutenticado() {
        when(authenticatedUserGateway.obterUsuarioAutenticado()).thenReturn(Optional.empty());
        assertThrows(UsuarioNaoAutenticadoException.class,
                () -> useCase.run(TestDataFactory.usuarioId(), new SalvarEnderecoUsuarioInput(TestDataFactory.endereco())));
    }

    @Test
    @DisplayName("Deve lançar exceção quando usuário não tiver permissão para alterar o endereço")
    void deveLancarExcecaoQuandoUsuarioNaoTiverPermissaoParaAlterarEndereco() {
        when(authenticatedUserGateway.obterUsuarioAutenticado()).thenReturn(Optional.of(TestDataFactory.authenticatedOutroCliente()));
        assertThrows(AlteracaoEnderecoNaoPermitidaException.class,
                () -> useCase.run(TestDataFactory.usuarioId(), new SalvarEnderecoUsuarioInput(TestDataFactory.endereco())));
    }
}
