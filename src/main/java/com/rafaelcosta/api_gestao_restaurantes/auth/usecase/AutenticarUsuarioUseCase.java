package com.rafaelcosta.api_gestao_restaurantes.auth.usecase;

import com.rafaelcosta.api_gestao_restaurantes.auth.exception.CredenciaisInvalidasException;
import com.rafaelcosta.api_gestao_restaurantes.auth.gateway.IAuthGateway;
import com.rafaelcosta.api_gestao_restaurantes.auth.gateway.ITokenGateway;
import com.rafaelcosta.api_gestao_restaurantes.auth.usecase.dto.LoginInput;
import com.rafaelcosta.api_gestao_restaurantes.auth.usecase.dto.TokenOutput;
import com.rafaelcosta.api_gestao_restaurantes.infrastructure.gateway.IPasswordHashGateway;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class AutenticarUsuarioUseCase {

    private final IAuthGateway authGateway;
    private final IPasswordHashGateway passwordGateway;
    private final ITokenGateway tokenGateway;

    public static AutenticarUsuarioUseCase create(
            IAuthGateway authGateway,
            IPasswordHashGateway passwordGateway,
            ITokenGateway tokenGateway
    ) {
        return new AutenticarUsuarioUseCase(authGateway, passwordGateway, tokenGateway);
    }

    public TokenOutput run(LoginInput input) {
        var authUser = authGateway.buscarPorLogin(input.login())
                .orElseThrow(CredenciaisInvalidasException::new);

        if (!passwordGateway.verificar(input.senha(), authUser.getSenhaHash())) {
            throw new CredenciaisInvalidasException();
        }

        String token = tokenGateway.gerarToken(authUser);
        return new TokenOutput(
                token,
                "Bearer",
                authUser.getId(),
                authUser.getTipoUsuarioId(),
                authUser.getLogin(),
                authUser.getPerfilTipo(),
                authUser.getRole().name()
        );
    }
}
