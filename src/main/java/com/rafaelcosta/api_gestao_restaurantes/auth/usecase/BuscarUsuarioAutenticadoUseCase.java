package com.rafaelcosta.api_gestao_restaurantes.auth.usecase;

import com.rafaelcosta.api_gestao_restaurantes.auth.exception.UsuarioNaoAutenticadoException;
import com.rafaelcosta.api_gestao_restaurantes.auth.gateway.IAuthenticatedUserGateway;
import com.rafaelcosta.api_gestao_restaurantes.auth.usecase.dto.AuthenticatedUserOutput;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class BuscarUsuarioAutenticadoUseCase {

    private final IAuthenticatedUserGateway authenticatedUserGateway;

    public static BuscarUsuarioAutenticadoUseCase create(IAuthenticatedUserGateway authenticatedUserGateway) {
        return new BuscarUsuarioAutenticadoUseCase(authenticatedUserGateway);
    }

    public AuthenticatedUserOutput run() {
        return authenticatedUserGateway.obterUsuarioAutenticado()
                .orElseThrow(UsuarioNaoAutenticadoException::new);
    }
}
