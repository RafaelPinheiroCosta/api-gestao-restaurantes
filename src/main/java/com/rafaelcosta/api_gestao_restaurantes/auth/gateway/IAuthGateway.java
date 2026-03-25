package com.rafaelcosta.api_gestao_restaurantes.auth.gateway;

import com.rafaelcosta.api_gestao_restaurantes.auth.entity.AuthUser;

import java.util.Optional;

public interface IAuthGateway {
    Optional<AuthUser> buscarPorLogin(String login);
}