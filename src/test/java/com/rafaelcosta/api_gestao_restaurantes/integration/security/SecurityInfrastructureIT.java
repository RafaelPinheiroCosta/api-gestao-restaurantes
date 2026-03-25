package com.rafaelcosta.api_gestao_restaurantes.integration.security;

import com.rafaelcosta.api_gestao_restaurantes.auth.entity.AuthUser;
import com.rafaelcosta.api_gestao_restaurantes.auth.gateway.IAuthGateway;
import com.rafaelcosta.api_gestao_restaurantes.auth.gateway.IAuthenticatedUserGateway;
import com.rafaelcosta.api_gestao_restaurantes.infrastructure.gateway.IPasswordHashGateway;
import com.rafaelcosta.api_gestao_restaurantes.infrastructure.security.jwt.JwtTokenGateway;
import com.rafaelcosta.api_gestao_restaurantes.infrastructure.security.principal.AuthUserPrincipal;
import com.rafaelcosta.api_gestao_restaurantes.integration.support.AbstractIntegrationTest;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;

import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class SecurityInfrastructureIT extends AbstractIntegrationTest {

    @Autowired
    private IAuthGateway authGateway;

    @Autowired
    private JwtTokenGateway jwtTokenGateway;

    @Autowired
    private IAuthenticatedUserGateway authenticatedUserGateway;

    @Autowired
    private IPasswordHashGateway passwordHashGateway;

    @AfterEach
    void clearSecurityContext() {
        SecurityContextHolder.clearContext();
    }

    @Test
    @DisplayName("Deve buscar usuario de autenticacao por login")
    void deveBuscarUsuarioDeAutenticacaoPorLogin() {
        Optional<AuthUser> authUserOpt = authGateway.buscarPorLogin("dono");

        assertTrue(authUserOpt.isPresent());
        AuthUser authUser = authUserOpt.get();
        assertEquals(UUID.fromString("11111111-1111-1111-1111-111111111111"), authUser.getId());
        assertEquals(2L, authUser.getTipoUsuarioId());
        assertEquals("dono", authUser.getLogin());
        assertEquals("DONO_RESTAURANTE", authUser.getPerfilTipo());
        assertEquals("ROLE_DONO_RESTAURANTE", authUser.getRole().name());
    }

    @Test
    @DisplayName("Deve gerar extrair e validar token JWT")
    void deveGerarExtrairEValidarTokenJwt() {
        AuthUser authUser = authGateway.buscarPorLogin("dono").orElseThrow();

        String token = jwtTokenGateway.gerarToken(authUser);

        assertNotNull(token);
        assertFalse(token.isBlank());
        assertEquals("dono", jwtTokenGateway.extrairLogin(token));
        assertTrue(jwtTokenGateway.tokenValido(token, "dono"));
        assertFalse(jwtTokenGateway.tokenValido(token, "joao"));
    }

    @Test
    @DisplayName("Deve retornar 401 quando token for invalido")
    void deveRetornar401QuandoTokenForInvalido() throws Exception {
        mockMvc.perform(
                        get("/api/v1/auth/me")
                                .header("Authorization", "Bearer token.invalido.aqui")
                                .accept(MediaType.APPLICATION_JSON)
                )
                .andExpect(status().isUnauthorized())
                .andExpect(jsonPath("$.title").value("Não autenticado"));
    }

    @Test
    @DisplayName("Deve permitir que cliente liste tipos de usuário")
    void devePermitirQueClienteListeTiposDeUsuario() throws Exception {
        String token = loginComoClienteSeed();

        mockMvc.perform(
                        get("/api/v1/tipos-usuario")
                                .header("Authorization", "Bearer " + token)
                                .accept(MediaType.APPLICATION_JSON)
                )
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$[0].id").exists())
                .andExpect(jsonPath("$[0].nome").exists());
    }

    @Test
    @DisplayName("Deve obter usuario autenticado a partir do contexto do Spring Security")
    void deveObterUsuarioAutenticadoAPartirDoContextoDoSpringSecurity() {
        AuthUserPrincipal principal = new AuthUserPrincipal(
                UUID.fromString("11111111-1111-1111-1111-111111111111"),
                2L,
                "dono",
                "DONO_RESTAURANTE",
                "ROLE_DONO_RESTAURANTE"
        );

        UsernamePasswordAuthenticationToken authentication =
                new UsernamePasswordAuthenticationToken(principal, null, principal.getAuthorities());

        SecurityContextHolder.getContext().setAuthentication(authentication);

        var authUserOpt = authenticatedUserGateway.obterUsuarioAutenticado();

        assertTrue(authUserOpt.isPresent());
        var authUser = authUserOpt.get();
        assertEquals(UUID.fromString("11111111-1111-1111-1111-111111111111"), authUser.usuarioId());
        assertEquals(2L, authUser.tipoUsuarioId());
        assertEquals("dono", authUser.login());
        assertEquals("DONO_RESTAURANTE", authUser.perfilTipo());
        assertEquals("ROLE_DONO_RESTAURANTE", authUser.role());
    }

    @Test
    @DisplayName("Deve retornar vazio quando nao houver usuario autenticado no contexto")
    void deveRetornarVazioQuandoNaoHouverUsuarioAutenticadoNoContexto() {
        SecurityContextHolder.clearContext();
        assertTrue(authenticatedUserGateway.obterUsuarioAutenticado().isEmpty());
    }

    @Test
    @DisplayName("Deve gerar e verificar hash de senha com gateway de senha")
    void deveGerarEVerificarHashDeSenhaComGatewayDeSenha() {
        String hash = passwordHashGateway.gerarHash("Senha@123");
        assertNotNull(hash);
        assertTrue(passwordHashGateway.verificar("Senha@123", hash));
        assertFalse(passwordHashGateway.verificar("SenhaErrada@123", hash));
    }
}
