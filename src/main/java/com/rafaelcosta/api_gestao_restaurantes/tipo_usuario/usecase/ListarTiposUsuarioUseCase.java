package com.rafaelcosta.api_gestao_restaurantes.tipo_usuario.usecase;

import com.rafaelcosta.api_gestao_restaurantes.tipo_usuario.gateway.ITipoUsuarioGateway;
import com.rafaelcosta.api_gestao_restaurantes.tipo_usuario.usecase.dto.TipoUsuarioOutput;

import java.util.List;

public class ListarTiposUsuarioUseCase {

    private final ITipoUsuarioGateway tipoUsuarioGateway;

    private ListarTiposUsuarioUseCase(ITipoUsuarioGateway tipoUsuarioGateway) {
        this.tipoUsuarioGateway = tipoUsuarioGateway;
    }

    public static ListarTiposUsuarioUseCase create(ITipoUsuarioGateway tipoUsuarioGateway) {
        return new ListarTiposUsuarioUseCase(tipoUsuarioGateway);
    }

    public List<TipoUsuarioOutput> run() {
        return tipoUsuarioGateway.listarTodos()
                .stream()
                .map(tipo -> new TipoUsuarioOutput(
                        tipo.getId(),
                        tipo.getNome()
                ))
                .toList();
    }
}