package com.rafaelcosta.api_gestao_restaurantes.usuario.usecase;

import com.rafaelcosta.api_gestao_restaurantes.auth.exception.UsuarioNaoAutenticadoException;
import com.rafaelcosta.api_gestao_restaurantes.auth.gateway.IAuthenticatedUserGateway;
import com.rafaelcosta.api_gestao_restaurantes.auth.usecase.dto.AuthenticatedUserOutput;
import com.rafaelcosta.api_gestao_restaurantes.usuario.exception.ExclusaoUsuarioNaoPermitidaException;
import com.rafaelcosta.api_gestao_restaurantes.usuario.exception.UsuarioNaoEncontradoException;
import com.rafaelcosta.api_gestao_restaurantes.usuario.gateway.IUsuarioGateway;

import java.util.UUID;

public class ExcluirUsuarioUseCase {
    private final IUsuarioGateway usuarioGateway;
    private final IAuthenticatedUserGateway authenticatedUserGateway;
    private ExcluirUsuarioUseCase(IUsuarioGateway usuarioGateway, IAuthenticatedUserGateway authenticatedUserGateway) { this.usuarioGateway = usuarioGateway; this.authenticatedUserGateway = authenticatedUserGateway; }
    public static ExcluirUsuarioUseCase create(IUsuarioGateway usuarioGateway, IAuthenticatedUserGateway authenticatedUserGateway) { return new ExcluirUsuarioUseCase(usuarioGateway, authenticatedUserGateway); }
    public void run(UUID id) {
        AuthenticatedUserOutput authUser = authenticatedUserGateway.obterUsuarioAutenticado().orElseThrow(UsuarioNaoAutenticadoException::new);
        boolean ehProprioUsuario = authUser.usuarioId().equals(id);
        boolean ehDonoRestaurante = com.rafaelcosta.api_gestao_restaurantes.auth.entity.RoleResolver.isDonoRestauranteRole(authUser.role());
        if (!ehProprioUsuario && !ehDonoRestaurante) throw new ExclusaoUsuarioNaoPermitidaException();
        usuarioGateway.buscarPorId(id).orElseThrow(UsuarioNaoEncontradoException::new);
        usuarioGateway.excluir(id);
    }
}
