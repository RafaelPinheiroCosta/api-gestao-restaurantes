package com.rafaelcosta.api_gestao_restaurantes.auth.gateway;

import com.rafaelcosta.api_gestao_restaurantes.auth.entity.AuthUser;

public interface ITokenGateway {
    String gerarToken(AuthUser user);
    String extrairLogin(String token);
    boolean tokenValido(String token, String loginEsperado);
}