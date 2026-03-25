package com.rafaelcosta.api_gestao_restaurantes.unit.auth.entity;

import com.rafaelcosta.api_gestao_restaurantes.auth.entity.AuthUser;
import com.rafaelcosta.api_gestao_restaurantes.auth.entity.Role;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class AuthUserTest {

    @Test
    @DisplayName("Deve criar usuário autenticável com role derivada do perfil")
    void deveCriarUsuarioAutenticavelComRoleDerivadaDoPerfil() {
        UUID id = UUID.randomUUID();

        AuthUser authUser = AuthUser.create(id, 2L, "dono", "hash", "DONO_RESTAURANTE");

        assertAll(
                () -> assertEquals(id, authUser.getId()),
                () -> assertEquals(2L, authUser.getTipoUsuarioId()),
                () -> assertEquals("dono", authUser.getLogin()),
                () -> assertEquals("hash", authUser.getSenhaHash()),
                () -> assertEquals("DONO_RESTAURANTE", authUser.getPerfilTipo()),
                () -> assertEquals(Role.ROLE_DONO_RESTAURANTE, authUser.getRole())
        );
    }

    @Test
    @DisplayName("Deve lançar erro ao criar usuário autenticável sem id")
    void deveLancarErroAoCriarUsuarioAutenticavelSemId() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> AuthUser.create(null, 1L, "login", "hash", "CLIENTE"));

        assertEquals("Id do usuário é obrigatório", ex.getMessage());
    }

    @Test
    @DisplayName("Deve lançar erro ao criar usuário autenticável sem tipo de usuário")
    void deveLancarErroAoCriarUsuarioAutenticavelSemTipoDeUsuario() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> AuthUser.create(UUID.randomUUID(), null, "login", "hash", "CLIENTE"));

        assertEquals("Tipo de usuário é obrigatório", ex.getMessage());
    }

    @Test
    @DisplayName("Deve lançar erro ao criar usuário autenticável sem login")
    void deveLancarErroAoCriarUsuarioAutenticavelSemLogin() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> AuthUser.create(UUID.randomUUID(), 1L, " ", "hash", "CLIENTE"));

        assertEquals("Login é obrigatório", ex.getMessage());
    }

    @Test
    @DisplayName("Deve lançar erro ao criar usuário autenticável sem senha hash")
    void deveLancarErroAoCriarUsuarioAutenticavelSemSenhaHash() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> AuthUser.create(UUID.randomUUID(), 1L, "login", " ", "CLIENTE"));

        assertEquals("Senha hash é obrigatória", ex.getMessage());
    }

    @Test
    @DisplayName("Deve lançar erro ao criar usuário autenticável sem perfil tipo")
    void deveLancarErroAoCriarUsuarioAutenticavelSemPerfilTipo() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> AuthUser.create(UUID.randomUUID(), 1L, "login", "hash", " "));

        assertEquals("Perfil tipo é obrigatório", ex.getMessage());
    }
}
