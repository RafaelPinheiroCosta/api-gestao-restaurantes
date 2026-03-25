package com.rafaelcosta.api_gestao_restaurantes.integration.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.rafaelcosta.api_gestao_restaurantes.integration.support.AbstractIntegrationTest;
import io.swagger.v3.oas.models.OpenAPI;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class ApplicationInfrastructureIT extends AbstractIntegrationTest {

    @Autowired
    private OpenAPI openAPI;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private ObjectMapper springObjectMapper;

    @Test
    @DisplayName("Deve carregar bean OpenAPI com esquema bearer")
    void deveCarregarBeanOpenApiComEsquemaBearer() {
        assertNotNull(openAPI);
        assertNotNull(openAPI.getInfo());
        assertEquals("API Gestão de Restaurantes", openAPI.getInfo().getTitle());
        assertNotNull(openAPI.getComponents());
        assertNotNull(openAPI.getComponents().getSecuritySchemes());
        assertTrue(openAPI.getComponents().getSecuritySchemes().containsKey("bearerAuth"));
    }

    @Test
    @DisplayName("Deve carregar bean ObjectMapper do contexto")
    void deveCarregarBeanObjectMapperDoContexto() throws Exception {
        assertNotNull(springObjectMapper);
        String json = springObjectMapper.writeValueAsString(Map.of("status", "ok"));
        assertTrue(json.contains("status"));
        assertTrue(json.contains("ok"));
    }

    @Test
    @DisplayName("Deve carregar bean PasswordEncoder e validar hash")
    void deveCarregarBeanPasswordEncoderEValidarHash() {
        assertNotNull(passwordEncoder);
        String hash = passwordEncoder.encode("Senha@123");
        assertNotNull(hash);
        assertNotEquals("Senha@123", hash);
        assertTrue(passwordEncoder.matches("Senha@123", hash));
    }

    @Test
    @DisplayName("Deve expor endpoint publico do OpenAPI sem autenticacao")
    void deveExporEndpointPublicoDoOpenApiSemAutenticacao() throws Exception {
        mockMvc.perform(
                        get("/v3/api-docs")
                                .accept(MediaType.APPLICATION_JSON)
                )
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.openapi").exists())
                .andExpect(jsonPath("$.info.title").value("API Gestão de Restaurantes"));
    }
}
