package com.rafaelcosta.api_gestao_restaurantes.integration.support;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@ActiveProfiles("local")
@AutoConfigureMockMvc
public abstract class AbstractIntegrationTest {

    @Autowired
    protected MockMvc mockMvc;

    @Autowired
    protected ObjectMapper objectMapper;

    @BeforeEach
    protected void setUp() {
    }

    protected String loginComoDonoSeed() throws Exception {
        return login("dono", "Senha@123");
    }

    protected String loginComoClienteSeed() throws Exception {
        return login("joao", "Senha@123");
    }

    @SuppressWarnings("unchecked")
    protected String login(String login, String senha) throws Exception {
        var response = mockMvc.perform(
                org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post("/api/v1/auth/login")
                        .contentType(org.springframework.http.MediaType.APPLICATION_JSON)
                        .accept(org.springframework.http.MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(Map.of(
                                "login", login,
                                "senha", senha
                        )))
        ).andReturn().getResponse();

        String body = response.getContentAsString();
        LinkedHashMap<String, Object> json = objectMapper.readValue(body, LinkedHashMap.class);

        Object token = json.get("token");
        Object tokenType = json.get("tokenType");

        assertNotNull(token, "A resposta de login não retornou token.");
        assertFalse(String.valueOf(token).isBlank(), "A resposta de login retornou token vazio.");
        assertNotNull(tokenType, "A resposta de login não retornou tokenType.");

        return String.valueOf(token);
    }

    protected UserFixture criarUsuario(String perfilTipo) throws Exception {
        return criarUsuario(loginComoDonoSeed(), perfilTipo);
    }

    protected Long tipoUsuarioIdPorNome(String perfilTipo) {
        return "DONO_RESTAURANTE".equalsIgnoreCase(perfilTipo) ? 2L : 1L;
    }

    @SuppressWarnings("unchecked")
    protected UserFixture criarUsuario(String token, String perfilTipo) throws Exception {
        String unico = UUID.randomUUID().toString().substring(0, 8);
        String email = "usuario" + unico + "@email.com";
        String login = "login" + unico;
        String nome = "Usuario " + unico;
        String senha = "Senha@123";

        Map<String, Object> payload = new LinkedHashMap<>();
        payload.put("nome", nome);
        payload.put("email", email);
        payload.put("login", login);
        payload.put("senha", senha);
        payload.put("tipoUsuarioId", tipoUsuarioIdPorNome(perfilTipo));
        payload.put("endereco", novoEnderecoMap("100"));

        var response = mockMvc.perform(
                org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post("/api/v1/usuarios")
                        .header("Authorization", "Bearer " + token)
                        .contentType(org.springframework.http.MediaType.APPLICATION_JSON)
                        .accept(org.springframework.http.MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(payload))
        ).andReturn().getResponse();

        LinkedHashMap<String, Object> json =
                objectMapper.readValue(response.getContentAsString(), LinkedHashMap.class);

        UUID id = UUID.fromString(String.valueOf(json.get("id")));
        return new UserFixture(id, nome, email, login, senha, perfilTipo);
    }

    @SuppressWarnings("unchecked")
    protected TipoFixture criarTipoUsuario(String token) throws Exception {
        String nome = "TIPO_" + UUID.randomUUID().toString().substring(0, 6).toUpperCase();

        var response = mockMvc.perform(
                org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post("/api/v1/tipos-usuario")
                        .header("Authorization", "Bearer " + token)
                        .contentType(org.springframework.http.MediaType.APPLICATION_JSON)
                        .accept(org.springframework.http.MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(Map.of("nome", nome)))
        ).andReturn().getResponse();

        LinkedHashMap<String, Object> json =
                objectMapper.readValue(response.getContentAsString(), LinkedHashMap.class);

        Long id = Long.valueOf(String.valueOf(json.get("id")));
        return new TipoFixture(id, nome);
    }

    @SuppressWarnings("unchecked")
    protected RestaurantFixture criarRestaurante(String token, UUID donoId) throws Exception {
        String unico = UUID.randomUUID().toString().substring(0, 8);
        String nome = "Restaurante " + unico;

        Map<String, Object> payload = new LinkedHashMap<>();
        payload.put("nome", nome);
        payload.put("endereco", novoEnderecoMap("10"));
        payload.put("tipoCozinha", "ITALIANA");
        payload.put("horarioFuncionamento", "SEG-SEX 11:00-22:00");
        payload.put("donoId", donoId.toString());

        var response = mockMvc.perform(
                org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post("/api/v1/restaurantes")
                        .header("Authorization", "Bearer " + token)
                        .contentType(org.springframework.http.MediaType.APPLICATION_JSON)
                        .accept(org.springframework.http.MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(payload))
        ).andReturn().getResponse();

        LinkedHashMap<String, Object> json =
                objectMapper.readValue(response.getContentAsString(), LinkedHashMap.class);

        Long id = Long.valueOf(String.valueOf(json.get("id")));
        return new RestaurantFixture(id, nome, donoId);
    }

    @SuppressWarnings("unchecked")
    protected ItemFixture criarItem(String token, Long restauranteId) throws Exception {
        String unico = UUID.randomUUID().toString().substring(0, 8);
        String nome = "Item " + unico;

        Map<String, Object> payload = new LinkedHashMap<>();
        payload.put("restauranteId", restauranteId);
        payload.put("nome", nome);
        payload.put("descricao", "Descricao " + unico);
        payload.put("preco", 19.90);
        payload.put("apenasConsumoNoLocal", false);
        payload.put("caminhoFoto", "/fotos/item-" + unico + ".png");

        var response = mockMvc.perform(
                org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post("/api/v1/itens-cardapio")
                        .header("Authorization", "Bearer " + token)
                        .contentType(org.springframework.http.MediaType.APPLICATION_JSON)
                        .accept(org.springframework.http.MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(payload))
        ).andReturn().getResponse();

        LinkedHashMap<String, Object> json =
                objectMapper.readValue(response.getContentAsString(), LinkedHashMap.class);

        Long id = Long.valueOf(String.valueOf(json.get("id")));
        return new ItemFixture(id, restauranteId, nome);
    }

    protected Map<String, Object> novoEnderecoMap(String numero) {
        Map<String, Object> endereco = new LinkedHashMap<>();
        endereco.put("rua", "Rua Teste");
        endereco.put("numero", numero);
        endereco.put("complemento", "Casa");
        endereco.put("bairro", "Centro");
        endereco.put("cidade", "São Paulo");
        endereco.put("estado", "SP");
        endereco.put("cep", "01010-000");
        return endereco;
    }

    protected record UserFixture(
            UUID id,
            String nome,
            String email,
            String login,
            String senha,
            String perfilTipo
    ) {}

    protected record TipoFixture(
            Long id,
            String nome
    ) {}

    protected record RestaurantFixture(
            Long id,
            String nome,
            UUID donoId
    ) {}

    protected record ItemFixture(
            Long id,
            Long restauranteId,
            String nome
    ) {}
}