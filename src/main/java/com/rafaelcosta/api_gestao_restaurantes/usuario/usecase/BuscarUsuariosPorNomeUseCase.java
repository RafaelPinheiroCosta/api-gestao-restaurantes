package com.rafaelcosta.api_gestao_restaurantes.usuario.usecase;

import com.rafaelcosta.api_gestao_restaurantes.usuario.gateway.IUsuarioGateway;
import com.rafaelcosta.api_gestao_restaurantes.usuario.usecase.dto.UsuarioOutput;

import java.util.List;

public class BuscarUsuariosPorNomeUseCase {

    private final IUsuarioGateway usuarioGateway;

    private BuscarUsuariosPorNomeUseCase(IUsuarioGateway usuarioGateway) {
        this.usuarioGateway = usuarioGateway;
    }

    public static BuscarUsuariosPorNomeUseCase create(IUsuarioGateway usuarioGateway) {
        return new BuscarUsuariosPorNomeUseCase(usuarioGateway);
    }

    public List<UsuarioOutput> run(String nome) {
        return usuarioGateway.buscarPorNome(nome)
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