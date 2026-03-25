package com.rafaelcosta.api_gestao_restaurantes.auth.controller;

import com.rafaelcosta.api_gestao_restaurantes.auth.gateway.IAuthenticatedUserGateway;
import com.rafaelcosta.api_gestao_restaurantes.auth.gateway.IAuthGateway;
import com.rafaelcosta.api_gestao_restaurantes.auth.gateway.ITokenGateway;
import com.rafaelcosta.api_gestao_restaurantes.auth.presenter.AuthPresenter;
import com.rafaelcosta.api_gestao_restaurantes.auth.rest.dto.request.LoginRequest;
import com.rafaelcosta.api_gestao_restaurantes.auth.rest.dto.response.AuthenticatedUserResponse;
import com.rafaelcosta.api_gestao_restaurantes.auth.rest.dto.response.LoginResponse;
import com.rafaelcosta.api_gestao_restaurantes.auth.usecase.AutenticarUsuarioUseCase;
import com.rafaelcosta.api_gestao_restaurantes.auth.usecase.BuscarUsuarioAutenticadoUseCase;
import com.rafaelcosta.api_gestao_restaurantes.auth.usecase.dto.AuthenticatedUserOutput;
import com.rafaelcosta.api_gestao_restaurantes.auth.usecase.dto.LoginInput;
import com.rafaelcosta.api_gestao_restaurantes.auth.usecase.dto.TokenOutput;
import com.rafaelcosta.api_gestao_restaurantes.infrastructure.gateway.IPasswordHashGateway;

public class AuthController {

    private final IAuthGateway authGateway;
    private final IPasswordHashGateway passwordGateway;
    private final ITokenGateway tokenGateway;
    private final IAuthenticatedUserGateway authenticatedUserGateway;

    private AuthController(
            IAuthGateway authGateway,
            IPasswordHashGateway passwordGateway,
            ITokenGateway tokenGateway,
            IAuthenticatedUserGateway authenticatedUserGateway
    ) {
        this.authGateway = authGateway;
        this.passwordGateway = passwordGateway;
        this.tokenGateway = tokenGateway;
        this.authenticatedUserGateway = authenticatedUserGateway;
    }

    public static AuthController create(
            IAuthGateway authGateway,
            IPasswordHashGateway passwordGateway,
            ITokenGateway tokenGateway,
            IAuthenticatedUserGateway authenticatedUserGateway
    ) {
        return new AuthController(authGateway, passwordGateway, tokenGateway, authenticatedUserGateway);
    }

    public LoginResponse login(LoginRequest request) {
        var useCase = AutenticarUsuarioUseCase.create(authGateway, passwordGateway, tokenGateway);

        TokenOutput output = useCase.run(new LoginInput(
                request.login(),
                request.senha()
        ));

        return AuthPresenter.toResponse(output);
    }

    public AuthenticatedUserResponse me() {
        var useCase = BuscarUsuarioAutenticadoUseCase.create(authenticatedUserGateway);

        AuthenticatedUserOutput output = useCase.run();

        return AuthPresenter.toResponse(output);
    }
}