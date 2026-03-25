package com.rafaelcosta.api_gestao_restaurantes.usuario.usecase;

import com.rafaelcosta.api_gestao_restaurantes.usuario.gateway.IUsuarioGateway;
import com.rafaelcosta.api_gestao_restaurantes.usuario.usecase.dto.UsuarioOutput;

import java.util.List;

public class ListarUsuariosUseCase {

    private final IUsuarioGateway usuarioGateway;

    private ListarUsuariosUseCase(IUsuarioGateway usuarioGateway) {
        this.usuarioGateway = usuarioGateway;
    }

    public static ListarUsuariosUseCase create(IUsuarioGateway usuarioGateway) {
        return new ListarUsuariosUseCase(usuarioGateway);
    }

    public List<UsuarioOutput> run() {
        return usuarioGateway.listarTodos()
                .stream()
                .map(usuario -> new UsuarioOutput(
                        usuario.getId(),
                        usuario.getNome(),
                        usuario.getEmail(),
                        usuario.getLogin(),
                        usuario.getTipoUsuarioId(),
                        usuario.getPerfilTipo(),
                        usuario.getEndereco()
                ))
                .toList();
    }
}