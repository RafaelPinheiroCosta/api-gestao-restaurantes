package com.rafaelcosta.api_gestao_restaurantes.tipo_usuario.usecase;

import com.rafaelcosta.api_gestao_restaurantes.tipo_usuario.entity.TipoUsuario;
import com.rafaelcosta.api_gestao_restaurantes.tipo_usuario.exception.TipoUsuarioJaCadastradoException;
import com.rafaelcosta.api_gestao_restaurantes.tipo_usuario.gateway.ITipoUsuarioGateway;
import com.rafaelcosta.api_gestao_restaurantes.tipo_usuario.usecase.dto.CadastrarTipoUsuarioInput;
import com.rafaelcosta.api_gestao_restaurantes.tipo_usuario.usecase.dto.TipoUsuarioOutput;

public class CadastrarTipoUsuarioUseCase {
    private final ITipoUsuarioGateway tipoUsuarioGateway;
    private CadastrarTipoUsuarioUseCase(ITipoUsuarioGateway tipoUsuarioGateway) { this.tipoUsuarioGateway = tipoUsuarioGateway; }
    public static CadastrarTipoUsuarioUseCase create(ITipoUsuarioGateway tipoUsuarioGateway) { return new CadastrarTipoUsuarioUseCase(tipoUsuarioGateway); }
    public TipoUsuarioOutput run(CadastrarTipoUsuarioInput input) {
        if (tipoUsuarioGateway.buscarPorNome(input.nome()).isPresent()) throw new TipoUsuarioJaCadastradoException();
        TipoUsuario salvo = tipoUsuarioGateway.salvar(TipoUsuario.createNovo(input.nome()));
        return new TipoUsuarioOutput(salvo.getId(), salvo.getNome());
    }
}
