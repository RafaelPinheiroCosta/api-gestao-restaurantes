package com.rafaelcosta.api_gestao_restaurantes.integration.restaurante;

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

class RestauranteRestIT extends AbstractIntegrationTest {

    @Test
    @DisplayName("Deve cadastrar restaurante quando payload for válido")
    void deveCadastrarRestauranteQuandoPayloadForValido() throws Exception {
        String token = loginComoDonoSeed();

        Map<String, Object> payload = Map.of(
                "nome", "Restaurante " + UUID.randomUUID().toString().substring(0, 6),
                "endereco", novoEnderecoMap("50"),
                "tipoCozinha", "BRASILEIRA",
                "horarioFuncionamento", "SEG-SAB 10:00-22:00",
                "donoId", "11111111-1111-1111-1111-111111111111"
        );

        mockMvc.perform(
                        post("/api/v1/restaurantes")
                                .header("Authorization", "Bearer " + token)
                                .contentType(MediaType.APPLICATION_JSON)
                                .accept(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(payload))
                )
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").exists());
    }

    @Test
    @DisplayName("Deve retornar 401 quando cadastrar restaurante sem token")
    void deveRetornar401QuandoCadastrarRestauranteSemToken() throws Exception {
        Map<String, Object> payload = Map.of(
                "nome", "Restaurante Sem Token",
                "endereco", novoEnderecoMap("51"),
                "tipoCozinha", "BRASILEIRA",
                "horarioFuncionamento", "SEG-SAB 10:00-22:00",
                "donoId", "11111111-1111-1111-1111-111111111111"
        );

        mockMvc.perform(
                        post("/api/v1/restaurantes")
                                .contentType(MediaType.APPLICATION_JSON)
                                .accept(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(payload))
                )
                .andExpect(status().isUnauthorized());
    }

    @Test
    @DisplayName("Deve retornar 403 quando cliente tentar cadastrar restaurante")
    void deveRetornar403QuandoClienteTentarCadastrarRestaurante() throws Exception {
        String token = loginComoClienteSeed();

        Map<String, Object> payload = Map.of(
                "nome", "Restaurante Invalido",
                "endereco", novoEnderecoMap("52"),
                "tipoCozinha", "BRASILEIRA",
                "horarioFuncionamento", "SEG-SAB 10:00-22:00",
                "donoId", "11111111-1111-1111-1111-111111111111"
        );

        mockMvc.perform(
                        post("/api/v1/restaurantes")
                                .header("Authorization", "Bearer " + token)
                                .contentType(MediaType.APPLICATION_JSON)
                                .accept(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(payload))
                )
                .andExpect(status().isForbidden());
    }

    @Test
    @DisplayName("Deve retornar 403 quando dono informado não possuir perfil de dono")
    void deveRetornar403QuandoDonoInformadoNaoPossuirPerfilDeDono() throws Exception {
        String token = loginComoDonoSeed();

        Map<String, Object> payload = Map.of(
                "nome", "Restaurante Invalido",
                "endereco", novoEnderecoMap("53"),
                "tipoCozinha", "BRASILEIRA",
                "horarioFuncionamento", "SEG-SAB 10:00-22:00",
                "donoId", "22222222-2222-2222-2222-222222222222"
        );

        mockMvc.perform(
                        post("/api/v1/restaurantes")
                                .header("Authorization", "Bearer " + token)
                                .contentType(MediaType.APPLICATION_JSON)
                                .accept(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(payload))
                )
                .andExpect(status().isForbidden())
                .andExpect(jsonPath("$.detail").value(containsString("dono")));
    }

    @Test
    @DisplayName("Deve retornar 404 quando dono informado não existir")
    void deveRetornar404QuandoDonoInformadoNaoExistir() throws Exception {
        String token = loginComoDonoSeed();

        Map<String, Object> payload = Map.of(
                "nome", "Restaurante Inexistente",
                "endereco", novoEnderecoMap("54"),
                "tipoCozinha", "BRASILEIRA",
                "horarioFuncionamento", "SEG-SAB 10:00-22:00",
                "donoId", "33333333-3333-3333-3333-333333333333"
        );

        mockMvc.perform(
                        post("/api/v1/restaurantes")
                                .header("Authorization", "Bearer " + token)
                                .contentType(MediaType.APPLICATION_JSON)
                                .accept(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(payload))
                )
                .andExpect(status().isNotFound());
    }

    @Test
    @DisplayName("Deve buscar restaurante por id")
    void deveBuscarRestaurantePorId() throws Exception {
        String token = loginComoDonoSeed();

        mockMvc.perform(
                        get("/api/v1/restaurantes/1")
                                .header("Authorization", "Bearer " + token)
                                .accept(MediaType.APPLICATION_JSON)
                )
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nome").value("Cantina do Bairro"));
    }

    @Test
    @DisplayName("Deve retornar 404 quando restaurante não existir")
    void deveRetornar404QuandoRestauranteNaoExistir() throws Exception {
        String token = loginComoDonoSeed();

        mockMvc.perform(
                        get("/api/v1/restaurantes/99999")
                                .header("Authorization", "Bearer " + token)
                                .accept(MediaType.APPLICATION_JSON)
                )
                .andExpect(status().isNotFound());
    }

    @Test
    @DisplayName("Deve listar restaurantes")
    void deveListarRestaurantes() throws Exception {
        String token = loginComoDonoSeed();

        mockMvc.perform(
                        get("/api/v1/restaurantes")
                                .header("Authorization", "Bearer " + token)
                                .accept(MediaType.APPLICATION_JSON)
                )
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(greaterThanOrEqualTo(1))));
    }

    @Test
    @DisplayName("Deve listar restaurantes por dono")
    void deveListarRestaurantesPorDono() throws Exception {
        String token = loginComoDonoSeed();

        mockMvc.perform(
                        get("/api/v1/restaurantes/por-dono/11111111-1111-1111-1111-111111111111")
                                .header("Authorization", "Bearer " + token)
                                .accept(MediaType.APPLICATION_JSON)
                )
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(greaterThanOrEqualTo(1))));
    }

    @Test
    @DisplayName("Deve atualizar restaurante quando payload for válido")
    void deveAtualizarRestauranteQuandoPayloadForValido() throws Exception {
        String token = loginComoDonoSeed();
        RestaurantFixture fixture = criarRestaurante(token, UUID.fromString("11111111-1111-1111-1111-111111111111"));

        Map<String, Object> payload = Map.of(
                "nome", fixture.nome() + " Atualizado",
                "endereco", novoEnderecoMap("77"),
                "tipoCozinha", "CONTEMPORANEA",
                "horarioFuncionamento", "TER-DOM 12:00-23:00",
                "donoId", fixture.donoId().toString()
        );

        mockMvc.perform(
                        put("/api/v1/restaurantes/" + fixture.id())
                                .header("Authorization", "Bearer " + token)
                                .contentType(MediaType.APPLICATION_JSON)
                                .accept(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(payload))
                )
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nome").value(fixture.nome() + " Atualizado"))
                .andExpect(jsonPath("$.endereco.numero").value("77"));
    }

    @Test
    @DisplayName("Deve excluir restaurante")
    void deveExcluirRestaurante() throws Exception {
        String token = loginComoDonoSeed();
        RestaurantFixture fixture = criarRestaurante(token, UUID.fromString("11111111-1111-1111-1111-111111111111"));

        mockMvc.perform(
                        delete("/api/v1/restaurantes/" + fixture.id())
                                .header("Authorization", "Bearer " + token)
                                .accept(MediaType.APPLICATION_JSON)
                )
                .andExpect(status().isNoContent());
    }
}