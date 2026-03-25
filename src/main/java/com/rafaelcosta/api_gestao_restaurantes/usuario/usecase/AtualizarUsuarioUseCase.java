package com.rafaelcosta.api_gestao_restaurantes.usuario.usecase;

import com.rafaelcosta.api_gestao_restaurantes.auth.exception.UsuarioNaoAutenticadoException;
import com.rafaelcosta.api_gestao_restaurantes.auth.gateway.IAuthenticatedUserGateway;
import com.rafaelcosta.api_gestao_restaurantes.auth.usecase.dto.AuthenticatedUserOutput;
import com.rafaelcosta.api_gestao_restaurantes.usuario.entity.Usuario;
import com.rafaelcosta.api_gestao_restaurantes.usuario.exception.AlteracaoUsuarioNaoPermitidaException;
import com.rafaelcosta.api_gestao_restaurantes.usuario.exception.EmailJaCadastradoException;
import com.rafaelcosta.api_gestao_restaurantes.usuario.exception.LoginJaCadastradoException;
import com.rafaelcosta.api_gestao_restaurantes.usuario.exception.UsuarioNaoEncontradoException;
import com.rafaelcosta.api_gestao_restaurantes.usuario.gateway.IUsuarioGateway;
import com.rafaelcosta.api_gestao_restaurantes.usuario.usecase.dto.AtualizarUsuarioInput;
import com.rafaelcosta.api_gestao_restaurantes.usuario.usecase.dto.UsuarioOutput;

import java.util.Optional;
import java.util.UUID;

public class AtualizarUsuarioUseCase {
    private final IUsuarioGateway usuarioGateway;
    private final IAuthenticatedUserGateway authenticatedUserGateway;
    private AtualizarUsuarioUseCase(IUsuarioGateway usuarioGateway, IAuthenticatedUserGateway authenticatedUserGateway) {
        this.usuarioGateway = usuarioGateway;
        this.authenticatedUserGateway = authenticatedUserGateway;
    }
    public static AtualizarUsuarioUseCase create(IUsuarioGateway usuarioGateway, IAuthenticatedUserGateway authenticatedUserGateway) {
        return new AtualizarUsuarioUseCase(usuarioGateway, authenticatedUserGateway);
    }
    public UsuarioOutput run(UUID id, AtualizarUsuarioInput input) {
        AuthenticatedUserOutput authUser = authenticatedUserGateway.obterUsuarioAutenticado().orElseThrow(UsuarioNaoAutenticadoException::new);
        validarAutorizacao(id, authUser);
        Usuario existente = usuarioGateway.buscarPorId(id).orElseThrow(UsuarioNaoEncontradoException::new);
        if (input.email() != null && !input.email().isBlank()) {
            Optional<Usuario> usuarioPorEmail = usuarioGateway.buscarPorEmail(input.email());
            if (usuarioPorEmail.isPresent() && !usuarioPorEmail.get().getId().equals(id)) throw new EmailJaCadastradoException();
        }
        if (input.login() != null && !input.login().isBlank()) {
            Optional<Usuario> usuarioPorLogin = usuarioGateway.buscarPorLogin(input.login());
            if (usuarioPorLogin.isPresent() && !usuarioPorLogin.get().getId().equals(id)) throw new LoginJaCadastradoException();
        }
        existente.alterarDados(input.nome(), input.email(), input.login(), input.tipoUsuarioId(), null, input.endereco());
        Usuario atualizado = usuarioGateway.atualizar(existente);
        return new UsuarioOutput(atualizado.getId(), atualizado.getNome(), atualizado.getEmail(), atualizado.getLogin(), atualizado.getTipoUsuarioId(), atualizado.getPerfilTipo(), atualizado.getEndereco());
    }
    private void validarAutorizacao(UUID id, AuthenticatedUserOutput authUser) {
        boolean ehProprioUsuario = authUser.usuarioId().equals(id);
        boolean ehDonoRestaurante = com.rafaelcosta.api_gestao_restaurantes.auth.entity.RoleResolver.isDonoRestauranteRole(authUser.role());
        if (!ehProprioUsuario && !ehDonoRestaurante) throw new AlteracaoUsuarioNaoPermitidaException();
    }
}
