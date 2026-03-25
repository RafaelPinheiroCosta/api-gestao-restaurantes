package com.rafaelcosta.api_gestao_restaurantes.auth.entity;

public enum Role {
    ROLE_CLIENTE,
    ROLE_DONO_RESTAURANTE;

    public static Role fromPerfilTipo(String perfilTipo) {
        return RoleResolver.resolveByTipoUsuarioNome(perfilTipo);
    }
}
