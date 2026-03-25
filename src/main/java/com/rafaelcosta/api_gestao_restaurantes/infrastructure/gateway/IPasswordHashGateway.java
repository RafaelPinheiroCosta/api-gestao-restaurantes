package com.rafaelcosta.api_gestao_restaurantes.infrastructure.gateway;

public interface IPasswordHashGateway {
    String gerarHash(String senhaPura);
    boolean verificar(String senhaPura, String senhaHash);
}