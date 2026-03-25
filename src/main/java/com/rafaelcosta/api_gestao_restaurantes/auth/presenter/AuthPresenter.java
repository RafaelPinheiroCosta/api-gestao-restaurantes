package com.rafaelcosta.api_gestao_restaurantes.auth.presenter;

import com.rafaelcosta.api_gestao_restaurantes.auth.rest.dto.response.AuthenticatedUserResponse;
import com.rafaelcosta.api_gestao_restaurantes.auth.rest.dto.response.LoginResponse;
import com.rafaelcosta.api_gestao_restaurantes.auth.usecase.dto.AuthenticatedUserOutput;
import com.rafaelcosta.api_gestao_restaurantes.auth.usecase.dto.TokenOutput;

public class AuthPresenter {

    private AuthPresenter() {
    }

    public static LoginResponse toResponse(TokenOutput output) {
        return new LoginResponse(
                output.token(),
                output.tokenType(),
                output.usuarioId(),
                output.tipoUsuarioId(),
                output.login(),
                output.perfilTipo(),
                output.role()
        );
    }

    public static AuthenticatedUserResponse toResponse(AuthenticatedUserOutput output) {
        return new AuthenticatedUserResponse(
                output.usuarioId(),
                output.tipoUsuarioId(),
                output.login(),
                output.perfilTipo(),
                output.role()
        );
    }
}
