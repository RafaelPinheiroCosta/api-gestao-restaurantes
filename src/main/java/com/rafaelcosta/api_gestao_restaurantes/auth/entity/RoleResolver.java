package com.rafaelcosta.api_gestao_restaurantes.auth.entity;

public final class RoleResolver {

    private RoleResolver() {
    }

    public static Role resolveByTipoUsuarioNome(String tipoUsuarioNome) {
        if (tipoUsuarioNome == null || tipoUsuarioNome.isBlank()) {
            throw new IllegalArgumentException("Tipo de usuário inválido");
        }

        return switch (tipoUsuarioNome.trim().toUpperCase()) {
            case "CLIENTE" -> Role.ROLE_CLIENTE;
            case "DONO_RESTAURANTE" -> Role.ROLE_DONO_RESTAURANTE;
            default -> throw new IllegalArgumentException("Tipo de usuário não suportado: " + tipoUsuarioNome);
        };
    }

    public static boolean isDonoRestauranteRole(String role) {
        return Role.ROLE_DONO_RESTAURANTE.name().equals(role);
    }

    public static boolean isDonoRestaurantePerfil(String perfilTipo) {
        return "DONO_RESTAURANTE".equalsIgnoreCase(perfilTipo);
    }
}
