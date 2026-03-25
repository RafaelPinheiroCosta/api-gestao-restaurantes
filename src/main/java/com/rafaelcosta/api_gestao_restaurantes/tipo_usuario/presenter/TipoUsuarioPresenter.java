package com.rafaelcosta.api_gestao_restaurantes.tipo_usuario.presenter;

import com.rafaelcosta.api_gestao_restaurantes.tipo_usuario.rest.dto.response.TipoUsuarioResponse;
import com.rafaelcosta.api_gestao_restaurantes.tipo_usuario.usecase.dto.TipoUsuarioOutput;

import java.util.List;

public class TipoUsuarioPresenter {

    private TipoUsuarioPresenter() {
    }

    public static TipoUsuarioResponse toResponse(TipoUsuarioOutput output) {
        return new TipoUsuarioResponse(
                output.id(),
                output.nome()
        );
    }

    public static List<TipoUsuarioResponse> toResponseList(List<TipoUsuarioOutput> outputs) {
        return outputs.stream()
                .map(TipoUsuarioPresenter::toResponse)
                .toList();
    }
}