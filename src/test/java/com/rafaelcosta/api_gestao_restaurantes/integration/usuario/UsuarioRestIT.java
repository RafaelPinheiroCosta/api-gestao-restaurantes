package com.rafaelcosta.api_gestao_restaurantes.integration.usuario;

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
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class UsuarioRestIT extends AbstractIntegrationTest {

    @Test
    @DisplayName("Deve cadastrar usuário quando payload for válido")
    void deveCadastrarUsuarioQuandoPayloadForValido() throws Exception {
        String token = loginComoDonoSeed();
        String unico = UUID.randomUUID().toString().substring(0, 8);

        Map<String, Object> payload = Map.of(
                "nome", "Usuario " + unico,
                "email", "usuario" + unico + "@email.com",
                "login", "login" + unico,
                "senha", "Senha@123",
                "tipoUsuarioId", 1,
                "endereco", novoEnderecoMap("100")
        );

        mockMvc.perform(
                        post("/api/v1/usuarios")
                                .header("Authorization", "Bearer " + token)
                                .contentType(MediaType.APPLICATION_JSON)
                                .accept(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(payload))
                )
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.perfilTipo").value("CLIENTE"));
    }

    @Test
    @DisplayName("Deve retornar 401 quando cadastrar usuário sem token")
    void deveRetornar401QuandoCadastrarUsuarioSemToken() throws Exception {
        String unico = UUID.randomUUID().toString().substring(0, 8);

        Map<String, Object> payload = Map.of(
                "nome", "Usuario " + unico,
                "email", "usuario" + unico + "@email.com",
                "login", "login" + unico,
                "senha", "Senha@123",
                "tipoUsuarioId", 1,
                "endereco", novoEnderecoMap("100")
        );

        mockMvc.perform(
                        post("/api/v1/usuarios")
                                .contentType(MediaType.APPLICATION_JSON)
                                .accept(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(payload))
                )
                .andExpect(status().isUnauthorized())
                .andExpect(jsonPath("$.title").value("Não autenticado"));
    }

    @Test
    @DisplayName("Deve retornar 403 quando cliente tentar cadastrar usuário")
    void deveRetornar403QuandoClienteTentarCadastrarUsuario() throws Exception {
        String tokenCliente = loginComoClienteSeed();
        String unico = UUID.randomUUID().toString().substring(0, 8);

        Map<String, Object> payload = Map.of(
                "nome", "Usuario " + unico,
                "email", "usuario" + unico + "@email.com",
                "login", "login" + unico,
                "senha", "Senha@123",
                "tipoUsuarioId", 1,
                "endereco", novoEnderecoMap("100")
        );

        mockMvc.perform(
                        post("/api/v1/usuarios")
                                .header("Authorization", "Bearer " + tokenCliente)
                                .contentType(MediaType.APPLICATION_JSON)
                                .accept(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(payload))
                )
                .andExpect(status().isForbidden());
    }

    @Test
    @DisplayName("Deve retornar 409 quando email já estiver cadastrado")
    void deveRetornar409QuandoEmailJaEstiverCadastrado() throws Exception {
        String token = loginComoDonoSeed();

        Map<String, Object> payload = Map.of(
                "nome", "Outro Usuario",
                "email", "joao@email.com",
                "login", "login-" + UUID.randomUUID().toString().substring(0, 6),
                "senha", "Senha@123",
                "tipoUsuarioId", 1,
                "endereco", novoEnderecoMap("101")
        );

        mockMvc.perform(
                        post("/api/v1/usuarios")
                                .header("Authorization", "Bearer " + token)
                                .contentType(MediaType.APPLICATION_JSON)
                                .accept(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(payload))
                )
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.detail").value(containsString("email")));
    }

    @Test
    @DisplayName("Deve buscar usuário por id quando token for válido")
    void deveBuscarUsuarioPorIdQuandoTokenForValido() throws Exception {
        String token = loginComoDonoSeed();

        mockMvc.perform(
                        get("/api/v1/usuarios/22222222-2222-2222-2222-222222222222")
                                .header("Authorization", "Bearer " + token)
                                .accept(MediaType.APPLICATION_JSON)
                )
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.login").value("joao"))
                .andExpect(jsonPath("$.perfilTipo").value("CLIENTE"));
    }

    @Test
    @DisplayName("Deve retornar 404 quando buscar usuário inexistente")
    void deveRetornar404QuandoBuscarUsuarioInexistente() throws Exception {
        String token = loginComoDonoSeed();

        mockMvc.perform(
                        get("/api/v1/usuarios/33333333-3333-3333-3333-333333333333")
                                .header("Authorization", "Bearer " + token)
                                .accept(MediaType.APPLICATION_JSON)
                )
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.title").value("Recurso não encontrado"));
    }

    @Test
    @DisplayName("Deve listar usuários quando token de dono for válido")
    void deveListarUsuariosQuandoTokenDeDonoForValido() throws Exception {
        String token = loginComoDonoSeed();

        mockMvc.perform(
                        get("/api/v1/usuarios")
                                .header("Authorization", "Bearer " + token)
                                .accept(MediaType.APPLICATION_JSON)
                )
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(greaterThanOrEqualTo(2))));
    }

    @Test
    @DisplayName("Deve buscar usuários por nome quando nome for informado")
    void deveBuscarUsuariosPorNomeQuandoNomeForInformado() throws Exception {
        String token = loginComoDonoSeed();

        mockMvc.perform(
                        get("/api/v1/usuarios/busca")
                                .header("Authorization", "Bearer " + token)
                                .queryParam("nome", "João")
                                .accept(MediaType.APPLICATION_JSON)
                )
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(greaterThanOrEqualTo(1))));
    }

    @Test
    @DisplayName("Deve atualizar usuário quando o próprio usuário estiver autenticado")
    void deveAtualizarUsuarioQuandoOProprioUsuarioEstiverAutenticado() throws Exception {
        UserFixture usuario = criarUsuario("CLIENTE");
        String token = login(usuario.login(), usuario.senha());

        Map<String, Object> payload = Map.of(
                "nome", "Usuario Atualizado",
                "email", usuario.email(),
                "login", usuario.login(),
                "tipoUsuarioId", 1,
                "endereco", novoEnderecoMap("200")
        );

        mockMvc.perform(
                        put("/api/v1/usuarios/" + usuario.id())
                                .header("Authorization", "Bearer " + token)
                                .contentType(MediaType.APPLICATION_JSON)
                                .accept(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(payload))
                )
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nome").value("Usuario Atualizado"))
                .andExpect(jsonPath("$.endereco.numero").value("200"));
    }

    @Test
    @DisplayName("Deve retornar 403 quando cliente tentar atualizar outro usuário")
    void deveRetornar403QuandoClienteTentarAtualizarOutroUsuario() throws Exception {
        UserFixture usuario1 = criarUsuario("CLIENTE");
        UserFixture usuario2 = criarUsuario("CLIENTE");
        String tokenUsuario1 = login(usuario1.login(), usuario1.senha());

        Map<String, Object> payload = Map.of(
                "nome", "Outro",
                "email", usuario2.email(),
                "login", usuario2.login(),
                "tipoUsuarioId", 1,
                "endereco", novoEnderecoMap("201")
        );

        mockMvc.perform(
                        put("/api/v1/usuarios/" + usuario2.id())
                                .header("Authorization", "Bearer " + tokenUsuario1)
                                .contentType(MediaType.APPLICATION_JSON)
                                .accept(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(payload))
                )
                .andExpect(status().isForbidden());
    }

    @Test
    @DisplayName("Deve alterar a própria senha quando senha atual for válida")
    void deveAlterarAPropriaSenhaQuandoSenhaAtualForValida() throws Exception {
        UserFixture usuario = criarUsuario("CLIENTE");
        String token = login(usuario.login(), usuario.senha());

        Map<String, Object> payload = Map.of(
                "senhaAtual", usuario.senha(),
                "novaSenha", "NovaSenha@123"
        );

        mockMvc.perform(
                        patch("/api/v1/usuarios/" + usuario.id() + "/senha")
                                .header("Authorization", "Bearer " + token)
                                .contentType(MediaType.APPLICATION_JSON)
                                .accept(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(payload))
                )
                .andExpect(status().isOk());

        Map<String, Object> novoLogin = Map.of(
                "login", usuario.login(),
                "senha", "NovaSenha@123"
        );

        mockMvc.perform(
                        post("/api/v1/auth/login")
                                .contentType(MediaType.APPLICATION_JSON)
                                .accept(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(novoLogin))
                )
                .andExpect(status().isOk());
    }

    @Test
    @DisplayName("Deve retornar 403 quando tentar alterar a senha de outro usuário")
    void deveRetornar403QuandoTentarAlterarSenhaDeOutroUsuario() throws Exception {
        UserFixture usuario1 = criarUsuario("CLIENTE");
        UserFixture usuario2 = criarUsuario("CLIENTE");
        String tokenUsuario1 = login(usuario1.login(), usuario1.senha());

        Map<String, Object> payload = Map.of(
                "senhaAtual", usuario1.senha(),
                "novaSenha", "OutraSenha@123"
        );

        mockMvc.perform(
                        patch("/api/v1/usuarios/" + usuario2.id() + "/senha")
                                .header("Authorization", "Bearer " + tokenUsuario1)
                                .contentType(MediaType.APPLICATION_JSON)
                                .accept(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(payload))
                )
                .andExpect(status().isForbidden());
    }

    @Test
    @DisplayName("Deve retornar 400 quando senha atual for inválida")
    void deveRetornar400QuandoSenhaAtualForInvalida() throws Exception {
        UserFixture usuario = criarUsuario("CLIENTE");
        String token = login(usuario.login(), usuario.senha());

        Map<String, Object> payload = Map.of(
                "senhaAtual", "senha-errada",
                "novaSenha", "NovaSenha@123"
        );

        mockMvc.perform(
                        patch("/api/v1/usuarios/" + usuario.id() + "/senha")
                                .header("Authorization", "Bearer " + token)
                                .contentType(MediaType.APPLICATION_JSON)
                                .accept(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(payload))
                )
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.detail").value(containsString("Senha atual inválida")));
    }

    @Test
    @DisplayName("Deve salvar endereço do usuário quando token for válido")
    void deveSalvarEnderecoDoUsuarioQuandoTokenForValido() throws Exception {
        UserFixture usuario = criarUsuario("CLIENTE");
        String token = login(usuario.login(), usuario.senha());

        Map<String, Object> payload = Map.of(
                "rua", "Rua Nova",
                "numero", "321",
                "complemento", "Apto 1",
                "bairro", "Bairro Novo",
                "cidade", "São Paulo",
                "estado", "SP",
                "cep", "02020-000"
        );

        mockMvc.perform(
                        put("/api/v1/usuarios/" + usuario.id() + "/endereco")
                                .header("Authorization", "Bearer " + token)
                                .contentType(MediaType.APPLICATION_JSON)
                                .accept(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(payload))
                )
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.endereco.rua").value("Rua Nova"))
                .andExpect(jsonPath("$.endereco.numero").value("321"));
    }

    @Test
    @DisplayName("Deve excluir usuário quando dono estiver autenticado")
    void deveExcluirUsuarioQuandoDonoEstiverAutenticado() throws Exception {
        UserFixture usuario = criarUsuario("CLIENTE");
        String token = loginComoDonoSeed();

        mockMvc.perform(
                        delete("/api/v1/usuarios/" + usuario.id())
                                .header("Authorization", "Bearer " + token)
                                .accept(MediaType.APPLICATION_JSON)
                )
                .andExpect(status().isNoContent());

        mockMvc.perform(
                        get("/api/v1/usuarios/" + usuario.id())
                                .header("Authorization", "Bearer " + token)
                                .accept(MediaType.APPLICATION_JSON)
                )
                .andExpect(status().isNotFound());
    }
}