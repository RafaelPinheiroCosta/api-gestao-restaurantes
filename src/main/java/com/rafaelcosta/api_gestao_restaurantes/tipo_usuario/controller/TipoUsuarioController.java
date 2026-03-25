package com.rafaelcosta.api_gestao_restaurantes.tipo_usuario.controller;

import com.rafaelcosta.api_gestao_restaurantes.tipo_usuario.gateway.ITipoUsuarioGateway;
import com.rafaelcosta.api_gestao_restaurantes.tipo_usuario.presenter.TipoUsuarioPresenter;
import com.rafaelcosta.api_gestao_restaurantes.tipo_usuario.rest.dto.request.AtualizarTipoUsuarioRequest;
import com.rafaelcosta.api_gestao_restaurantes.tipo_usuario.rest.dto.request.CadastrarTipoUsuarioRequest;
import com.rafaelcosta.api_gestao_restaurantes.tipo_usuario.rest.dto.response.TipoUsuarioResponse;
import com.rafaelcosta.api_gestao_restaurantes.tipo_usuario.usecase.AtualizarTipoUsuarioUseCase;
import com.rafaelcosta.api_gestao_restaurantes.tipo_usuario.usecase.BuscarTipoUsuarioPorIdUseCase;
import com.rafaelcosta.api_gestao_restaurantes.tipo_usuario.usecase.CadastrarTipoUsuarioUseCase;
import com.rafaelcosta.api_gestao_restaurantes.tipo_usuario.usecase.ExcluirTipoUsuarioUseCase;
import com.rafaelcosta.api_gestao_restaurantes.tipo_usuario.usecase.ListarTiposUsuarioUseCase;
import com.rafaelcosta.api_gestao_restaurantes.tipo_usuario.usecase.dto.AtualizarTipoUsuarioInput;
import com.rafaelcosta.api_gestao_restaurantes.tipo_usuario.usecase.dto.CadastrarTipoUsuarioInput;

import java.util.List;

public class TipoUsuarioController {

    private final ITipoUsuarioGateway tipoUsuarioGateway;

    private TipoUsuarioController(ITipoUsuarioGateway tipoUsuarioGateway) {
        this.tipoUsuarioGateway = tipoUsuarioGateway;
    }

    public static TipoUsuarioController create(ITipoUsuarioGateway tipoUsuarioGateway) {
        return new TipoUsuarioController(tipoUsuarioGateway);
    }

    public TipoUsuarioResponse cadastrar(CadastrarTipoUsuarioRequest request) {
        var useCase = CadastrarTipoUsuarioUseCase.create(tipoUsuarioGateway);
        var output = useCase.run(new CadastrarTipoUsuarioInput(request.nome()));
        return TipoUsuarioPresenter.toResponse(output);
    }

    public TipoUsuarioResponse buscarPorId(Long id) {
        var useCase = BuscarTipoUsuarioPorIdUseCase.create(tipoUsuarioGateway);
        return TipoUsuarioPresenter.toResponse(useCase.run(id));
    }

    public List<TipoUsuarioResponse> listarTodos() {
        var useCase = ListarTiposUsuarioUseCase.create(tipoUsuarioGateway);
        return TipoUsuarioPresenter.toResponseList(useCase.run());
    }

    public TipoUsuarioResponse atualizar(Long id, AtualizarTipoUsuarioRequest request) {
        var useCase = AtualizarTipoUsuarioUseCase.create(tipoUsuarioGateway);
        var output = useCase.run(id, new AtualizarTipoUsuarioInput(request.nome()));
        return TipoUsuarioPresenter.toResponse(output);
    }

    public void excluir(Long id) {
        var useCase = ExcluirTipoUsuarioUseCase.create(tipoUsuarioGateway);
        useCase.run(id);
    }
}