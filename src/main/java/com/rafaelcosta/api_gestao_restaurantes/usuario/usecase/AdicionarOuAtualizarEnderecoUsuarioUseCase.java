package com.rafaelcosta.api_gestao_restaurantes.usuario.usecase;

import com.rafaelcosta.api_gestao_restaurantes.auth.exception.UsuarioNaoAutenticadoException;
import com.rafaelcosta.api_gestao_restaurantes.auth.gateway.IAuthenticatedUserGateway;
import com.rafaelcosta.api_gestao_restaurantes.auth.usecase.dto.AuthenticatedUserOutput;
import com.rafaelcosta.api_gestao_restaurantes.usuario.entity.Usuario;
import com.rafaelcosta.api_gestao_restaurantes.usuario.exception.AlteracaoEnderecoNaoPermitidaException;
import com.rafaelcosta.api_gestao_restaurantes.usuario.exception.UsuarioNaoEncontradoException;
import com.rafaelcosta.api_gestao_restaurantes.usuario.gateway.IUsuarioGateway;
import com.rafaelcosta.api_gestao_restaurantes.usuario.usecase.dto.SalvarEnderecoUsuarioInput;
import com.rafaelcosta.api_gestao_restaurantes.usuario.usecase.dto.UsuarioOutput;

import java.util.UUID;

public class AdicionarOuAtualizarEnderecoUsuarioUseCase {
    private final IUsuarioGateway usuarioGateway;
    private final IAuthenticatedUserGateway authenticatedUserGateway;
    private AdicionarOuAtualizarEnderecoUsuarioUseCase(IUsuarioGateway usuarioGateway, IAuthenticatedUserGateway authenticatedUserGateway) { this.usuarioGateway = usuarioGateway; this.authenticatedUserGateway = authenticatedUserGateway; }
    public static AdicionarOuAtualizarEnderecoUsuarioUseCase create(IUsuarioGateway usuarioGateway, IAuthenticatedUserGateway authenticatedUserGateway) { return new AdicionarOuAtualizarEnderecoUsuarioUseCase(usuarioGateway, authenticatedUserGateway); }
    public UsuarioOutput run(UUID usuarioId, SalvarEnderecoUsuarioInput input) {
        AuthenticatedUserOutput authUser = authenticatedUserGateway.obterUsuarioAutenticado().orElseThrow(UsuarioNaoAutenticadoException::new);
        validarAutorizacao(usuarioId, authUser);
        Usuario usuario = usuarioGateway.buscarPorId(usuarioId).orElseThrow(UsuarioNaoEncontradoException::new);
        usuario.definirEndereco(input.endereco());
        Usuario atualizado = usuarioGateway.atualizar(usuario);
        return new UsuarioOutput(atualizado.getId(), atualizado.getNome(), atualizado.getEmail(), atualizado.getLogin(), atualizado.getTipoUsuarioId(), atualizado.getPerfilTipo(), atualizado.getEndereco());
    }
    private void validarAutorizacao(UUID usuarioId, AuthenticatedUserOutput authUser) {
        boolean ehProprioUsuario = authUser.usuarioId().equals(usuarioId);
        boolean ehDonoRestaurante = com.rafaelcosta.api_gestao_restaurantes.auth.entity.RoleResolver.isDonoRestauranteRole(authUser.role());
        if (!ehProprioUsuario && !ehDonoRestaurante) throw new AlteracaoEnderecoNaoPermitidaException();
    }
}
