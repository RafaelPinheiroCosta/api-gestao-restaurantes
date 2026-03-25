package com.rafaelcosta.api_gestao_restaurantes.unit.usuario;

import com.rafaelcosta.api_gestao_restaurantes.infrastructure.gateway.IPasswordHashGateway;
import com.rafaelcosta.api_gestao_restaurantes.unit.support.TestDataFactory;
import com.rafaelcosta.api_gestao_restaurantes.usuario.exception.EmailJaCadastradoException;
import com.rafaelcosta.api_gestao_restaurantes.usuario.exception.LoginJaCadastradoException;
import com.rafaelcosta.api_gestao_restaurantes.usuario.gateway.IUsuarioGateway;
import com.rafaelcosta.api_gestao_restaurantes.usuario.usecase.CadastrarUsuarioUseCase;
import com.rafaelcosta.api_gestao_restaurantes.usuario.usecase.dto.CadastrarUsuarioInput;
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
class CadastrarUsuarioUseCaseTest {
    @Mock private IUsuarioGateway usuarioGateway;
    @Mock private IPasswordHashGateway passwordHashGateway;
    @InjectMocks private CadastrarUsuarioUseCase useCase;

    private CadastrarUsuarioInput input() {
        return new CadastrarUsuarioInput("João", "joao@email.com", "joao", "Senha@123", 1L, TestDataFactory.endereco());
    }

    @Test
    @DisplayName("Deve cadastrar usuário quando email e login estiverem disponíveis")
    void deveCadastrarUsuarioQuandoEmailELoginEstiveremDisponiveis() {
        when(usuarioGateway.buscarPorEmail("joao@email.com")).thenReturn(Optional.empty());
        when(usuarioGateway.buscarPorLogin("joao")).thenReturn(Optional.empty());
        when(passwordHashGateway.gerarHash("Senha@123")).thenReturn("hash-gerado");
        when(usuarioGateway.salvar(any())).thenReturn(TestDataFactory.usuarioCliente());

        var output = useCase.run(input());

        assertEquals("joao@email.com", output.email());
        verify(usuarioGateway).salvar(any());
    }

    @Test
    @DisplayName("Deve lançar exceção quando email já estiver cadastrado")
    void deveLancarExcecaoQuandoEmailJaEstiverCadastrado() {
        when(usuarioGateway.buscarPorEmail("joao@email.com")).thenReturn(Optional.of(TestDataFactory.usuarioCliente()));
        assertThrows(EmailJaCadastradoException.class, () -> useCase.run(input()));
        verify(usuarioGateway, never()).salvar(any());
    }

    @Test
    @DisplayName("Deve lançar exceção quando login já estiver cadastrado")
    void deveLancarExcecaoQuandoLoginJaEstiverCadastrado() {
        when(usuarioGateway.buscarPorEmail("joao@email.com")).thenReturn(Optional.empty());
        when(usuarioGateway.buscarPorLogin("joao")).thenReturn(Optional.of(TestDataFactory.usuarioCliente()));
        assertThrows(LoginJaCadastradoException.class, () -> useCase.run(input()));
        verify(usuarioGateway, never()).salvar(any());
    }
}
