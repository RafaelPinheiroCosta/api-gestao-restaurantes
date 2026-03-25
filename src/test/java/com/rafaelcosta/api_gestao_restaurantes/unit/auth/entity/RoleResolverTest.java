package com.rafaelcosta.api_gestao_restaurantes.unit.auth.entity;

import com.rafaelcosta.api_gestao_restaurantes.auth.entity.Role;
import com.rafaelcosta.api_gestao_restaurantes.auth.entity.RoleResolver;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RoleResolverTest {

    @Test
    @DisplayName("Deve resolver role de cliente")
    void deveResolverRoleDeCliente() {
        Role role = RoleResolver.resolveByTipoUsuarioNome("CLIENTE");

        assertEquals(Role.ROLE_CLIENTE, role);
    }

    @Test
    @DisplayName("Deve resolver role de dono ignorando caixa e espaços")
    void deveResolverRoleDeDonoIgnorandoCaixaEEspacos() {
        Role role = RoleResolver.resolveByTipoUsuarioNome("  dono_restaurante  ");

        assertEquals(Role.ROLE_DONO_RESTAURANTE, role);
    }

    @Test
    @DisplayName("Deve lançar erro quando tipo de usuário estiver em branco")
    void deveLancarErroQuandoTipoDeUsuarioEstiverEmBranco() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> RoleResolver.resolveByTipoUsuarioNome(" "));

        assertEquals("Tipo de usuário inválido", ex.getMessage());
    }

    @Test
    @DisplayName("Deve lançar erro quando tipo de usuário não for suportado")
    void deveLancarErroQuandoTipoDeUsuarioNaoForSuportado() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> RoleResolver.resolveByTipoUsuarioNome("GERENTE"));

        assertEquals("Tipo de usuário não suportado: GERENTE", ex.getMessage());
    }

    @Test
    @DisplayName("Deve validar role de dono")
    void deveValidarRoleDeDono() {
        assertTrue(RoleResolver.isDonoRestauranteRole("ROLE_DONO_RESTAURANTE"));
        assertFalse(RoleResolver.isDonoRestauranteRole("ROLE_CLIENTE"));
    }

    @Test
    @DisplayName("Deve validar perfil de dono")
    void deveValidarPerfilDeDono() {
        assertTrue(RoleResolver.isDonoRestaurantePerfil("dono_restaurante"));
        assertFalse(RoleResolver.isDonoRestaurantePerfil("cliente"));
    }

    @Test
    @DisplayName("Deve resolver role a partir do enum")
    void deveResolverRoleAPartirDoEnum() {
        assertEquals(Role.ROLE_CLIENTE, Role.fromPerfilTipo("CLIENTE"));
    }
}
