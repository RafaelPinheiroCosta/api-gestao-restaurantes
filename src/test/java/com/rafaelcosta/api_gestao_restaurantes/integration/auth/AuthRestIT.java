package com.rafaelcosta.api_gestao_restaurantes.integration.auth;

import com.rafaelcosta.api_gestao_restaurantes.integration.support.AbstractIntegrationTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class AuthRestIT extends AbstractIntegrationTest {

    @Test
    @DisplayName("Deve autenticar quando credenciais forem válidas")
    void deveAutenticarQuandoCredenciaisForemValidas() throws Exception {
        String payload = """
                {
                  "login": "dono",
                  "senha": "Senha@123"
                }
                """;

        mockMvc.perform(
                        post("/api/v1/auth/login")
                                .contentType(MediaType.APPLICATION_JSON)
                                .accept(MediaType.APPLICATION_JSON)
                                .content(payload)
                )
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.token").isNotEmpty())
                .andExpect(jsonPath("$.tokenType").value("Bearer"))
                .andExpect(jsonPath("$.usuarioId").exists())
                .andExpect(jsonPath("$.tipoUsuarioId").value(2))
                .andExpect(jsonPath("$.login").value("dono"))
                .andExpect(jsonPath("$.perfilTipo").value("DONO_RESTAURANTE"))
                .andExpect(jsonPath("$.role").value("ROLE_DONO_RESTAURANTE"));
    }

    @Test
    @DisplayName("Deve retornar 401 quando credenciais forem inválidas")
    void deveRetornar401QuandoCredenciaisForemInvalidas() throws Exception {
        String payload = """
                {
                  "login": "dono",
                  "senha": "senha-errada"
                }
                """;

        mockMvc.perform(
                        post("/api/v1/auth/login")
                                .contentType(MediaType.APPLICATION_JSON)
                                .accept(MediaType.APPLICATION_JSON)
                                .content(payload)
                )
                .andExpect(status().isUnauthorized())
                .andExpect(jsonPath("$.title").value("Credenciais inválidas"));
    }

    @Test
    @DisplayName("Deve retornar 400 quando payload de login for inválido")
    void deveRetornar400QuandoPayloadDeLoginForInvalido() throws Exception {
        String payload = """
                {
                  "login": "",
                  "senha": ""
                }
                """;

        mockMvc.perform(
                        post("/api/v1/auth/login")
                                .contentType(MediaType.APPLICATION_JSON)
                                .accept(MediaType.APPLICATION_JSON)
                                .content(payload)
                )
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.title").value("Erro de validação"))
                .andExpect(jsonPath("$.errors.login").exists())
                .andExpect(jsonPath("$.errors.senha").exists());
    }

    @Test
    @DisplayName("Deve retornar dados do usuário autenticado quando token for válido")
    void deveRetornarDadosDoUsuarioAutenticadoQuandoTokenForValido() throws Exception {
        String token = loginComoDonoSeed();

        mockMvc.perform(
                        get("/api/v1/auth/me")
                                .header("Authorization", "Bearer " + token)
                                .accept(MediaType.APPLICATION_JSON)
                )
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.usuarioId").exists())
                .andExpect(jsonPath("$.tipoUsuarioId").value(2))
                .andExpect(jsonPath("$.login").value("dono"))
                .andExpect(jsonPath("$.perfilTipo").value("DONO_RESTAURANTE"))
                .andExpect(jsonPath("$.role").value("ROLE_DONO_RESTAURANTE"));
    }

    @Test
    @DisplayName("Deve retornar 401 quando acessar auth me sem token")
    void deveRetornar401QuandoAcessarAuthMeSemToken() throws Exception {
        mockMvc.perform(
                        get("/api/v1/auth/me")
                                .accept(MediaType.APPLICATION_JSON)
                )
                .andExpect(status().isUnauthorized())
                .andExpect(jsonPath("$.title").value("Não autenticado"));
    }
}