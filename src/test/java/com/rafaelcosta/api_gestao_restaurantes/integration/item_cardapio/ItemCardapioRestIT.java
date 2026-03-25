package com.rafaelcosta.api_gestao_restaurantes.integration.item_cardapio;

import com.rafaelcosta.api_gestao_restaurantes.integration.support.AbstractIntegrationTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;

import java.math.BigDecimal;
import java.util.Map;
import java.util.UUID;

import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.greaterThanOrEqualTo;
import static org.hamcrest.Matchers.hasSize;
import static org.hamcrest.Matchers.is;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class ItemCardapioRestIT extends AbstractIntegrationTest {

    @Test
    @DisplayName("Deve cadastrar item de cardápio quando payload for válido")
    void deveCadastrarItemDeCardapioQuandoPayloadForValido() throws Exception {
        String token = loginComoDonoSeed();

        Map<String, Object> payload = Map.of(
                "restauranteId", 1,
                "nome", "Item " + UUID.randomUUID().toString().substring(0, 6),
                "descricao", "Descricao do item",
                "preco", new BigDecimal("29.90"),
                "apenasConsumoNoLocal", false,
                "caminhoFoto", "/fotos/item.png"
        );

        mockMvc.perform(
                        post("/api/v1/itens-cardapio")
                                .header("Authorization", "Bearer " + token)
                                .contentType(MediaType.APPLICATION_JSON)
                                .accept(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(payload))
                )
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").exists());
    }

    @Test
    @DisplayName("Deve retornar 401 quando cadastrar item sem token")
    void deveRetornar401QuandoCadastrarItemSemToken() throws Exception {
        Map<String, Object> payload = Map.of(
                "restauranteId", 1,
                "nome", "Item Sem Token",
                "descricao", "Descricao do item",
                "preco", new BigDecimal("29.90"),
                "apenasConsumoNoLocal", false,
                "caminhoFoto", "/fotos/item.png"
        );

        mockMvc.perform(
                        post("/api/v1/itens-cardapio")
                                .contentType(MediaType.APPLICATION_JSON)
                                .accept(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(payload))
                )
                .andExpect(status().isUnauthorized());
    }

    @Test
    @DisplayName("Deve retornar 403 quando cliente tentar cadastrar item")
    void deveRetornar403QuandoClienteTentarCadastrarItem() throws Exception {
        String token = loginComoClienteSeed();

        Map<String, Object> payload = Map.of(
                "restauranteId", 1,
                "nome", "Item Cliente",
                "descricao", "Descricao do item",
                "preco", new BigDecimal("29.90"),
                "apenasConsumoNoLocal", false,
                "caminhoFoto", "/fotos/item.png"
        );

        mockMvc.perform(
                        post("/api/v1/itens-cardapio")
                                .header("Authorization", "Bearer " + token)
                                .contentType(MediaType.APPLICATION_JSON)
                                .accept(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(payload))
                )
                .andExpect(status().isForbidden());
    }

    @Test
    @DisplayName("Deve retornar 404 quando cadastrar item para restaurante inexistente")
    void deveRetornar404QuandoCadastrarItemParaRestauranteInexistente() throws Exception {
        String token = loginComoDonoSeed();

        Map<String, Object> payload = Map.of(
                "restauranteId", 99999,
                "nome", "Item Teste",
                "descricao", "Descricao do item",
                "preco", new BigDecimal("29.90"),
                "apenasConsumoNoLocal", false,
                "caminhoFoto", "/fotos/item.png"
        );

        mockMvc.perform(
                        post("/api/v1/itens-cardapio")
                                .header("Authorization", "Bearer " + token)
                                .contentType(MediaType.APPLICATION_JSON)
                                .accept(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(payload))
                )
                .andExpect(status().isNotFound());
    }

    @Test
    @DisplayName("Deve retornar 400 quando payload de item for inválido")
    void deveRetornar400QuandoPayloadDeItemForInvalido() throws Exception {
        String token = loginComoDonoSeed();

        Map<String, Object> payload = Map.of(
                "restauranteId", 1,
                "nome", "",
                "descricao", "",
                "preco", new BigDecimal("-1.00"),
                "apenasConsumoNoLocal", false,
                "caminhoFoto", ""
        );

        mockMvc.perform(
                        post("/api/v1/itens-cardapio")
                                .header("Authorization", "Bearer " + token)
                                .contentType(MediaType.APPLICATION_JSON)
                                .accept(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(payload))
                )
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errors.nome").exists())
                .andExpect(jsonPath("$.errors.descricao").exists())
                .andExpect(jsonPath("$.errors.preco").exists())
                .andExpect(jsonPath("$.errors.caminhoFoto").exists());
    }

    @Test
    @DisplayName("Deve buscar item de cardápio por id")
    void deveBuscarItemDeCardapioPorId() throws Exception {
        String token = loginComoDonoSeed();

        mockMvc.perform(
                        get("/api/v1/itens-cardapio/1")
                                .header("Authorization", "Bearer " + token)
                                .accept(MediaType.APPLICATION_JSON)
                )
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nome").value("Lasanha da Casa"));
    }

    @Test
    @DisplayName("Deve retornar 404 quando item de cardápio não existir")
    void deveRetornar404QuandoItemDeCardapioNaoExistir() throws Exception {
        String token = loginComoDonoSeed();

        mockMvc.perform(
                        get("/api/v1/itens-cardapio/99999")
                                .header("Authorization", "Bearer " + token)
                                .accept(MediaType.APPLICATION_JSON)
                )
                .andExpect(status().isNotFound());
    }

    @Test
    @DisplayName("Deve listar itens de cardápio")
    void deveListarItensDeCardapio() throws Exception {
        String token = loginComoDonoSeed();

        mockMvc.perform(
                        get("/api/v1/itens-cardapio")
                                .header("Authorization", "Bearer " + token)
                                .accept(MediaType.APPLICATION_JSON)
                )
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(greaterThanOrEqualTo(1))));
    }

    @Test
    @DisplayName("Deve listar itens por restaurante")
    void deveListarItensPorRestaurante() throws Exception {
        String token = loginComoDonoSeed();

        mockMvc.perform(
                        get("/api/v1/itens-cardapio/por-restaurante/1")
                                .header("Authorization", "Bearer " + token)
                                .accept(MediaType.APPLICATION_JSON)
                )
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(greaterThanOrEqualTo(1))));
    }

    @Test
    @DisplayName("Deve atualizar item de cardápio")
    void deveAtualizarItemDeCardapio() throws Exception {
        String token = loginComoDonoSeed();
        ItemFixture fixture = criarItem(token, 1L);

        Map<String, Object> payload = Map.of(
                "restauranteId", fixture.restauranteId(),
                "nome", fixture.nome() + " Atualizado",
                "descricao", "Descricao atualizada",
                "preco", new BigDecimal("35.00"),
                "apenasConsumoNoLocal", true,
                "caminhoFoto", "/fotos/item-atualizado.png"
        );

        mockMvc.perform(
                        put("/api/v1/itens-cardapio/" + fixture.id())
                                .header("Authorization", "Bearer " + token)
                                .contentType(MediaType.APPLICATION_JSON)
                                .accept(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(payload))
                )
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nome").value(fixture.nome() + " Atualizado"))
                .andExpect(jsonPath("$.apenasConsumoNoLocal").value(true));
    }

    @Test
    @DisplayName("Deve retornar 404 quando atualizar item com restaurante inexistente")
    void deveRetornar404QuandoAtualizarItemComRestauranteInexistente() throws Exception {
        String token = loginComoDonoSeed();
        ItemFixture fixture = criarItem(token, 1L);

        Map<String, Object> payload = Map.of(
                "restauranteId", 99999,
                "nome", fixture.nome(),
                "descricao", "Descricao atualizada",
                "preco", new BigDecimal("35.00"),
                "apenasConsumoNoLocal", true,
                "caminhoFoto", "/fotos/item-atualizado.png"
        );

        mockMvc.perform(
                        put("/api/v1/itens-cardapio/" + fixture.id())
                                .header("Authorization", "Bearer " + token)
                                .contentType(MediaType.APPLICATION_JSON)
                                .accept(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(payload))
                )
                .andExpect(status().isNotFound());
    }

    @Test
    @DisplayName("Deve excluir item de cardápio")
    void deveExcluirItemDeCardapio() throws Exception {
        String token = loginComoDonoSeed();
        ItemFixture fixture = criarItem(token, 1L);

        mockMvc.perform(
                        delete("/api/v1/itens-cardapio/" + fixture.id())
                                .header("Authorization", "Bearer " + token)
                                .accept(MediaType.APPLICATION_JSON)
                )
                .andExpect(status().isNoContent());
    }
}