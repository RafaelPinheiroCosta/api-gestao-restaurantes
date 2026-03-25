package com.rafaelcosta.api_gestao_restaurantes.integration.tipo_usuario;

import com.rafaelcosta.api_gestao_restaurantes.integration.support.AbstractIntegrationTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;

import java.util.Map;
import java.util.UUID;

import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.greaterThanOrEqualTo;
import static org.hamcrest.Matchers.hasSize;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class TipoUsuarioRestIT extends AbstractIntegrationTest {

    @Test
    @DisplayName("Deve listar tipos de usuário quando token for válido")
    void deveListarTiposDeUsuarioQuandoTokenForValido() throws Exception {
        String token = loginComoDonoSeed();

        mockMvc.perform(
                        get("/api/v1/tipos-usuario")
                                .header("Authorization", "Bearer " + token)
                                .accept(MediaType.APPLICATION_JSON)
                )
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(greaterThanOrEqualTo(2))));
    }

    @Test
    @DisplayName("Deve retornar 401 quando listar tipos de usuário sem token")
    void deveRetornar401QuandoListarTiposDeUsuarioSemToken() throws Exception {
        mockMvc.perform(
                        get("/api/v1/tipos-usuario")
                                .accept(MediaType.APPLICATION_JSON)
                )
                .andExpect(status().isUnauthorized());
    }

    @Test
    @DisplayName("Deve retornar 403 quando cliente tentar cadastrar tipo de usuário")
    void deveRetornar403QuandoClienteTentarCadastrarTipoDeUsuario() throws Exception {
        String token = loginComoClienteSeed();

        Map<String, Object> payload = Map.of(
                "nome", "TIPO_" + UUID.randomUUID().toString().substring(0, 6)
        );

        mockMvc.perform(
                        post("/api/v1/tipos-usuario")
                                .header("Authorization", "Bearer " + token)
                                .contentType(MediaType.APPLICATION_JSON)
                                .accept(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(payload))
                )
                .andExpect(status().isForbidden());
    }

    @Test
    @DisplayName("Deve cadastrar tipo de usuário quando token de dono for válido")
    void deveCadastrarTipoDeUsuarioQuandoTokenDeDonoForValido() throws Exception {
        String token = loginComoDonoSeed();

        Map<String, Object> payload = Map.of(
                "nome", "TIPO_" + UUID.randomUUID().toString().substring(0, 6)
        );

        mockMvc.perform(
                        post("/api/v1/tipos-usuario")
                                .header("Authorization", "Bearer " + token)
                                .contentType(MediaType.APPLICATION_JSON)
                                .accept(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(payload))
                )
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").exists());
    }

    @Test
    @DisplayName("Deve retornar 400 quando payload de tipo de usuário for inválido")
    void deveRetornar400QuandoPayloadDeTipoDeUsuarioForInvalido() throws Exception {
        String token = loginComoDonoSeed();

        Map<String, Object> payload = Map.of("nome", "");

        mockMvc.perform(
                        post("/api/v1/tipos-usuario")
                                .header("Authorization", "Bearer " + token)
                                .contentType(MediaType.APPLICATION_JSON)
                                .accept(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(payload))
                )
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errors.nome").exists());
    }

    @Test
    @DisplayName("Deve retornar 409 quando cadastrar tipo de usuário duplicado")
    void deveRetornar409QuandoCadastrarTipoDeUsuarioDuplicado() throws Exception {
        String token = loginComoDonoSeed();

        Map<String, Object> payload = Map.of("nome", "CLIENTE");

        mockMvc.perform(
                        post("/api/v1/tipos-usuario")
                                .header("Authorization", "Bearer " + token)
                                .contentType(MediaType.APPLICATION_JSON)
                                .accept(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(payload))
                )
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.detail").value(containsString("tipo")));
    }

    @Test
    @DisplayName("Deve buscar tipo de usuário por id")
    void deveBuscarTipoDeUsuarioPorId() throws Exception {
        String token = loginComoDonoSeed();

        mockMvc.perform(
                        get("/api/v1/tipos-usuario/1")
                                .header("Authorization", "Bearer " + token)
                                .accept(MediaType.APPLICATION_JSON)
                )
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nome").value("CLIENTE"));
    }

    @Test
    @DisplayName("Deve retornar 404 quando tipo de usuário não existir")
    void deveRetornar404QuandoTipoDeUsuarioNaoExistir() throws Exception {
        String token = loginComoDonoSeed();

        mockMvc.perform(
                        get("/api/v1/tipos-usuario/99999")
                                .header("Authorization", "Bearer " + token)
                                .accept(MediaType.APPLICATION_JSON)
                )
                .andExpect(status().isNotFound());
    }

    @Test
    @DisplayName("Deve atualizar tipo de usuário")
    void deveAtualizarTipoDeUsuario() throws Exception {
        String token = loginComoDonoSeed();
        TipoFixture tipo = criarTipoUsuario(token);

        Map<String, Object> payload = Map.of(
                "nome", tipo.nome() + "_ALT"
        );

        mockMvc.perform(
                        put("/api/v1/tipos-usuario/" + tipo.id())
                                .header("Authorization", "Bearer " + token)
                                .contentType(MediaType.APPLICATION_JSON)
                                .accept(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(payload))
                )
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nome").value(tipo.nome() + "_ALT"));
    }

    @Test
    @DisplayName("Deve retornar 404 ao atualizar tipo de usuário inexistente")
    void deveRetornar404AoAtualizarTipoDeUsuarioInexistente() throws Exception {
        String token = loginComoDonoSeed();

        Map<String, Object> payload = Map.of("nome", "TIPO_X");

        mockMvc.perform(
                        put("/api/v1/tipos-usuario/99999")
                                .header("Authorization", "Bearer " + token)
                                .contentType(MediaType.APPLICATION_JSON)
                                .accept(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(payload))
                )
                .andExpect(status().isNotFound());
    }

    @Test
    @DisplayName("Deve retornar 409 ao excluir tipo de usuário em uso")
    void deveRetornar409AoExcluirTipoDeUsuarioEmUso() throws Exception {
        String token = loginComoDonoSeed();

        mockMvc.perform(
                        delete("/api/v1/tipos-usuario/1")
                                .header("Authorization", "Bearer " + token)
                                .accept(MediaType.APPLICATION_JSON)
                )
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.detail")
                        .value("Não é possível excluir um tipo de usuário associado a usuários"));
    }

    @Test
    @DisplayName("Deve excluir tipo de usuário sem associação")
    void deveExcluirTipoDeUsuarioSemAssociacao() throws Exception {
        String token = loginComoDonoSeed();
        TipoFixture tipo = criarTipoUsuario(token);

        mockMvc.perform(
                        delete("/api/v1/tipos-usuario/" + tipo.id())
                                .header("Authorization", "Bearer " + token)
                                .accept(MediaType.APPLICATION_JSON)
                )
                .andExpect(status().isNoContent());
    }
}