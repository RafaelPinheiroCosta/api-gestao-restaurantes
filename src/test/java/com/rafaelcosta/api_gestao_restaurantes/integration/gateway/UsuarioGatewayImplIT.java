package com.rafaelcosta.api_gestao_restaurantes.integration.gateway;

import com.rafaelcosta.api_gestao_restaurantes.integration.support.AbstractIntegrationTest;
import com.rafaelcosta.api_gestao_restaurantes.shared.domain.valueobject.Endereco;
import com.rafaelcosta.api_gestao_restaurantes.usuario.entity.Usuario;
import com.rafaelcosta.api_gestao_restaurantes.usuario.gateway.IUsuarioGateway;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import static org.junit.jupiter.api.Assertions.*;

class UsuarioGatewayImplIT extends AbstractIntegrationTest {

    @Autowired
    private IUsuarioGateway usuarioGateway;

    @Test
    @DisplayName("Deve salvar buscar atualizar listar buscar por nome e excluir usuario pelo gateway")
    void deveSalvarBuscarAtualizarListarBuscarPorNomeEExcluirUsuarioPeloGateway() {
        String sufixo = String.valueOf(System.nanoTime());
        Usuario novo = Usuario.createNovo(
                "Usuario Gateway " + sufixo,
                "gateway." + sufixo + "@email.com",
                "gateway_" + sufixo,
                "hash-teste",
                1L,
                "CLIENTE",
                Endereco.create("Rua Gateway", "10", "Casa", "Centro", "São Paulo", "SP", "01010-000")
        );

        Usuario salvo = usuarioGateway.salvar(novo);

        assertNotNull(salvo.getId());
        assertEquals(1L, salvo.getTipoUsuarioId());
        assertEquals("CLIENTE", salvo.getPerfilTipo());
        assertEquals("Rua Gateway", salvo.getEndereco().getRua());

        assertTrue(usuarioGateway.buscarPorId(salvo.getId()).isPresent());
        assertTrue(usuarioGateway.buscarPorEmail(salvo.getEmail()).isPresent());
        assertTrue(usuarioGateway.buscarPorLogin(salvo.getLogin()).isPresent());
        assertTrue(usuarioGateway.listarTodos().stream().anyMatch(u -> u.getId().equals(salvo.getId())));
        assertTrue(usuarioGateway.buscarPorNome("Usuario Gateway").stream().anyMatch(u -> u.getId().equals(salvo.getId())));

        salvo.alterarDados(
                "Usuario Gateway Alterado " + sufixo,
                salvo.getEmail(),
                salvo.getLogin(),
                2L,
                "DONO_RESTAURANTE",
                Endereco.create("Rua Gateway Alterada", "20", "Ap 1", "Bairro", "São Paulo", "SP", "02020-000")
        );

        Usuario atualizado = usuarioGateway.atualizar(salvo);
        assertEquals("Usuario Gateway Alterado " + sufixo, atualizado.getNome());
        assertEquals(2L, atualizado.getTipoUsuarioId());
        assertEquals("DONO_RESTAURANTE", atualizado.getPerfilTipo());
        assertEquals("Rua Gateway Alterada", atualizado.getEndereco().getRua());

        usuarioGateway.excluir(atualizado.getId());
        assertTrue(usuarioGateway.buscarPorId(atualizado.getId()).isEmpty());
    }
}
