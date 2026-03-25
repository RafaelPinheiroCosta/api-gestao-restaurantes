package com.rafaelcosta.api_gestao_restaurantes.tipo_usuario.usecase;

import com.rafaelcosta.api_gestao_restaurantes.tipo_usuario.entity.TipoUsuario;
import com.rafaelcosta.api_gestao_restaurantes.tipo_usuario.exception.TipoUsuarioJaCadastradoException;
import com.rafaelcosta.api_gestao_restaurantes.tipo_usuario.exception.TipoUsuarioNaoEncontradoException;
import com.rafaelcosta.api_gestao_restaurantes.tipo_usuario.gateway.ITipoUsuarioGateway;
import com.rafaelcosta.api_gestao_restaurantes.tipo_usuario.usecase.dto.AtualizarTipoUsuarioInput;
import com.rafaelcosta.api_gestao_restaurantes.tipo_usuario.usecase.dto.TipoUsuarioOutput;

public class AtualizarTipoUsuarioUseCase {
    private final ITipoUsuarioGateway tipoUsuarioGateway;
    private AtualizarTipoUsuarioUseCase(ITipoUsuarioGateway tipoUsuarioGateway) { this.tipoUsuarioGateway = tipoUsuarioGateway; }
    public static AtualizarTipoUsuarioUseCase create(ITipoUsuarioGateway tipoUsuarioGateway) { return new AtualizarTipoUsuarioUseCase(tipoUsuarioGateway); }
    public TipoUsuarioOutput run(Long id, AtualizarTipoUsuarioInput input) {
        TipoUsuario existente = tipoUsuarioGateway.buscarPorId(id).orElseThrow(TipoUsuarioNaoEncontradoException::new);
        var outroMesmoNome = tipoUsuarioGateway.buscarPorNome(input.nome());
        if (outroMesmoNome.isPresent() && !outroMesmoNome.get().getId().equals(id)) throw new TipoUsuarioJaCadastradoException();
        existente.alterarNome(input.nome());
        TipoUsuario atualizado = tipoUsuarioGateway.atualizar(existente);
        return new TipoUsuarioOutput(atualizado.getId(), atualizado.getNome());
    }
}
