package com.rafaelcosta.api_gestao_restaurantes.tipo_usuario.usecase;

import com.rafaelcosta.api_gestao_restaurantes.tipo_usuario.exception.TipoUsuarioNaoEncontradoException;
import com.rafaelcosta.api_gestao_restaurantes.tipo_usuario.gateway.ITipoUsuarioGateway;
import com.rafaelcosta.api_gestao_restaurantes.tipo_usuario.usecase.dto.TipoUsuarioOutput;

public class BuscarTipoUsuarioPorIdUseCase {
    private final ITipoUsuarioGateway tipoUsuarioGateway;
    private BuscarTipoUsuarioPorIdUseCase(ITipoUsuarioGateway tipoUsuarioGateway) { this.tipoUsuarioGateway = tipoUsuarioGateway; }
    public static BuscarTipoUsuarioPorIdUseCase create(ITipoUsuarioGateway tipoUsuarioGateway) { return new BuscarTipoUsuarioPorIdUseCase(tipoUsuarioGateway); }
    public TipoUsuarioOutput run(Long id) {
        var tipoUsuario = tipoUsuarioGateway.buscarPorId(id).orElseThrow(TipoUsuarioNaoEncontradoException::new);
        return new TipoUsuarioOutput(tipoUsuario.getId(), tipoUsuario.getNome());
    }
}
