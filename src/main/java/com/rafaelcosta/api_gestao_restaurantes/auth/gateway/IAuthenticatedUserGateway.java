package com.rafaelcosta.api_gestao_restaurantes.auth.gateway;

import com.rafaelcosta.api_gestao_restaurantes.auth.usecase.dto.AuthenticatedUserOutput;

import java.util.Optional;

public interface IAuthenticatedUserGateway {
    Optional<AuthenticatedUserOutput> obterUsuarioAutenticado();
}