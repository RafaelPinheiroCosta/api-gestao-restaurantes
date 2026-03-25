package com.rafaelcosta.api_gestao_restaurantes.auth.entity;

import lombok.Getter;

import java.util.UUID;

@Getter
public class AuthUser {

    private UUID id;
    private Long tipoUsuarioId;
    private String login;
    private String senhaHash;
    private String perfilTipo;
    private Role role;

    private AuthUser() {
    }

    public static AuthUser create(
            UUID id,
            Long tipoUsuarioId,
            String login,
            String senhaHash,
            String perfilTipo
    ) {
        if (id == null) {
            throw new IllegalArgumentException("Id do usuário é obrigatório");
        }
        if (tipoUsuarioId == null) {
            throw new IllegalArgumentException("Tipo de usuário é obrigatório");
        }
        if (login == null || login.isBlank()) {
            throw new IllegalArgumentException("Login é obrigatório");
        }
        if (senhaHash == null || senhaHash.isBlank()) {
            throw new IllegalArgumentException("Senha hash é obrigatória");
        }
        if (perfilTipo == null || perfilTipo.isBlank()) {
            throw new IllegalArgumentException("Perfil tipo é obrigatório");
        }

        AuthUser user = new AuthUser();
        user.id = id;
        user.tipoUsuarioId = tipoUsuarioId;
        user.login = login;
        user.senhaHash = senhaHash;
        user.perfilTipo = perfilTipo;
        user.role = RoleResolver.resolveByTipoUsuarioNome(perfilTipo);
        return user;
    }
}
