package com.rafaelcosta.api_gestao_restaurantes.integration.gateway;

import com.rafaelcosta.api_gestao_restaurantes.auth.gateway.IAuthGateway;
import com.rafaelcosta.api_gestao_restaurantes.integration.support.AbstractIntegrationTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class AuthGatewayImplIT extends AbstractIntegrationTest {

    @Autowired
    private IAuthGateway authGateway;

    @Test
    @DisplayName("Deve buscar auth user do seed dono")
    void deveBuscarAuthUserDoSeedDono() {
        var authUserOpt = authGateway.buscarPorLogin("dono");

        assertTrue(authUserOpt.isPresent());
        var authUser = authUserOpt.get();
        assertEquals(UUID.fromString("11111111-1111-1111-1111-111111111111"), authUser.getId());
        assertEquals(2L, authUser.getTipoUsuarioId());
        assertEquals("DONO_RESTAURANTE", authUser.getPerfilTipo());
        assertEquals("ROLE_DONO_RESTAURANTE", authUser.getRole().name());
    }

    @Test
    @DisplayName("Deve retornar vazio ao buscar auth user inexistente")
    void deveRetornarVazioAoBuscarAuthUserInexistente() {
        assertTrue(authGateway.buscarPorLogin("nao-existe").isEmpty());
    }
}
