package com.rafaelcosta.api_gestao_restaurantes.usuario.usecase;

import com.rafaelcosta.api_gestao_restaurantes.auth.exception.UsuarioNaoAutenticadoException;
import com.rafaelcosta.api_gestao_restaurantes.auth.gateway.IAuthenticatedUserGateway;
import com.rafaelcosta.api_gestao_restaurantes.auth.usecase.dto.AuthenticatedUserOutput;
import com.rafaelcosta.api_gestao_restaurantes.infrastructure.gateway.IPasswordHashGateway;
import com.rafaelcosta.api_gestao_restaurantes.usuario.entity.Usuario;
import com.rafaelcosta.api_gestao_restaurantes.usuario.exception.AlteracaoSenhaNaoPermitidaException;
import com.rafaelcosta.api_gestao_restaurantes.usuario.exception.SenhaAtualInvalidaException;
import com.rafaelcosta.api_gestao_restaurantes.usuario.exception.UsuarioNaoEncontradoException;
import com.rafaelcosta.api_gestao_restaurantes.usuario.gateway.IUsuarioGateway;
import com.rafaelcosta.api_gestao_restaurantes.usuario.usecase.dto.AlterarSenhaUsuarioInput;
import com.rafaelcosta.api_gestao_restaurantes.usuario.usecase.dto.UsuarioOutput;

import java.util.UUID;

public class AlterarSenhaUsuarioUseCase {
    private final IUsuarioGateway usuarioGateway;
    private final IPasswordHashGateway passwordHashGateway;
    private final IAuthenticatedUserGateway authenticatedUserGateway;
    private AlterarSenhaUsuarioUseCase(IUsuarioGateway usuarioGateway, IPasswordHashGateway passwordHashGateway, IAuthenticatedUserGateway authenticatedUserGateway) {
        this.usuarioGateway = usuarioGateway;
        this.passwordHashGateway = passwordHashGateway;
        this.authenticatedUserGateway = authenticatedUserGateway;
    }
    public static AlterarSenhaUsuarioUseCase create(IUsuarioGateway usuarioGateway, IPasswordHashGateway passwordHashGateway, IAuthenticatedUserGateway authenticatedUserGateway) {
        return new AlterarSenhaUsuarioUseCase(usuarioGateway, passwordHashGateway, authenticatedUserGateway);
    }
    public UsuarioOutput run(UUID id, AlterarSenhaUsuarioInput input) {
        AuthenticatedUserOutput authUser = authenticatedUserGateway.obterUsuarioAutenticado().orElseThrow(UsuarioNaoAutenticadoException::new);
        if (!authUser.usuarioId().equals(id)) throw new AlteracaoSenhaNaoPermitidaException();
        Usuario usuario = usuarioGateway.buscarPorId(id).orElseThrow(UsuarioNaoEncontradoException::new);
        if (!passwordHashGateway.verificar(input.senhaAtual(), usuario.getSenhaHash())) throw new SenhaAtualInvalidaException();
        usuario.alterarSenhaHash(passwordHashGateway.gerarHash(input.novaSenha()));
        Usuario atualizado = usuarioGateway.atualizar(usuario);
        return new UsuarioOutput(atualizado.getId(), atualizado.getNome(), atualizado.getEmail(), atualizado.getLogin(), atualizado.getTipoUsuarioId(), atualizado.getPerfilTipo(), atualizado.getEndereco());
    }
}
