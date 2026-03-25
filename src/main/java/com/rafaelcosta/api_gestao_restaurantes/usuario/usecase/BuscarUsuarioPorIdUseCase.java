package com.rafaelcosta.api_gestao_restaurantes.usuario.usecase;

import com.rafaelcosta.api_gestao_restaurantes.usuario.exception.UsuarioNaoEncontradoException;
import com.rafaelcosta.api_gestao_restaurantes.usuario.gateway.IUsuarioGateway;
import com.rafaelcosta.api_gestao_restaurantes.usuario.usecase.dto.UsuarioOutput;

import java.util.UUID;

public class BuscarUsuarioPorIdUseCase {
    private final IUsuarioGateway usuarioGateway;
    private BuscarUsuarioPorIdUseCase(IUsuarioGateway usuarioGateway) { this.usuarioGateway = usuarioGateway; }
    public static BuscarUsuarioPorIdUseCase create(IUsuarioGateway usuarioGateway) { return new BuscarUsuarioPorIdUseCase(usuarioGateway); }
    public UsuarioOutput run(UUID id) {
        var usuario = usuarioGateway.buscarPorId(id).orElseThrow(UsuarioNaoEncontradoException::new);
        return new UsuarioOutput(usuario.getId(), usuario.getNome(), usuario.getEmail(), usuario.getLogin(), usuario.getTipoUsuarioId(), usuario.getPerfilTipo(), usuario.getEndereco());
    }
}
