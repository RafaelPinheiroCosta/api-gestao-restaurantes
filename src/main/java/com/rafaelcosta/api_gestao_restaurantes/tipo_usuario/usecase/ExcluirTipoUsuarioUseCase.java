package com.rafaelcosta.api_gestao_restaurantes.tipo_usuario.usecase;

import com.rafaelcosta.api_gestao_restaurantes.tipo_usuario.exception.TipoUsuarioEmUsoException;
import com.rafaelcosta.api_gestao_restaurantes.tipo_usuario.exception.TipoUsuarioNaoEncontradoException;
import com.rafaelcosta.api_gestao_restaurantes.tipo_usuario.gateway.ITipoUsuarioGateway;

public class ExcluirTipoUsuarioUseCase {
    private final ITipoUsuarioGateway tipoUsuarioGateway;
    private ExcluirTipoUsuarioUseCase(ITipoUsuarioGateway tipoUsuarioGateway) { this.tipoUsuarioGateway = tipoUsuarioGateway; }
    public static ExcluirTipoUsuarioUseCase create(ITipoUsuarioGateway tipoUsuarioGateway) { return new ExcluirTipoUsuarioUseCase(tipoUsuarioGateway); }
    public void run(Long id) {
        tipoUsuarioGateway.buscarPorId(id).orElseThrow(TipoUsuarioNaoEncontradoException::new);
        if (tipoUsuarioGateway.existeUsuarioAssociado(id)) throw new TipoUsuarioEmUsoException();
        tipoUsuarioGateway.excluir(id);
    }
}
