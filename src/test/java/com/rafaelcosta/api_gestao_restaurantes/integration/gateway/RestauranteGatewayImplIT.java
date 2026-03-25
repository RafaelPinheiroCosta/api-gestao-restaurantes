package com.rafaelcosta.api_gestao_restaurantes.integration.gateway;

import com.rafaelcosta.api_gestao_restaurantes.integration.support.AbstractIntegrationTest;
import com.rafaelcosta.api_gestao_restaurantes.restaurante.entity.Restaurante;
import com.rafaelcosta.api_gestao_restaurantes.restaurante.gateway.IRestauranteGateway;
import com.rafaelcosta.api_gestao_restaurantes.shared.domain.valueobject.Endereco;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class RestauranteGatewayImplIT extends AbstractIntegrationTest {

    @Autowired
    private IRestauranteGateway restauranteGateway;

    @Test
    @DisplayName("Deve salvar buscar atualizar listar e excluir restaurante pelo gateway")
    void deveSalvarBuscarAtualizarListarEExcluirRestaurantePeloGateway() {
        String sufixo = String.valueOf(System.nanoTime());
        UUID donoId = UUID.fromString("11111111-1111-1111-1111-111111111111");

        Restaurante novo = Restaurante.createNovo(
                "Restaurante Gateway " + sufixo,
                Endereco.create("Rua Restaurante", "50", "Loja 1", "Centro", "São Paulo", "SP", "03030-000"),
                "JAPONESA",
                "SEG-SAB 11:00-23:00",
                donoId
        );

        Restaurante salvo = restauranteGateway.salvar(novo);

        assertNotNull(salvo.getId());
        assertEquals(donoId, salvo.getDonoId());
        assertEquals("Rua Restaurante", salvo.getEndereco().getRua());

        assertTrue(restauranteGateway.buscarPorId(salvo.getId()).isPresent());
        assertTrue(restauranteGateway.listarTodos().stream().anyMatch(r -> r.getId().equals(salvo.getId())));
        assertTrue(restauranteGateway.listarPorDonoId(donoId).stream().anyMatch(r -> r.getId().equals(salvo.getId())));

        salvo.alterarDados(
                "Restaurante Gateway Alterado " + sufixo,
                Endereco.create("Rua Restaurante Alterada", "99", "Loja 2", "Bairro", "São Paulo", "SP", "04040-000"),
                "BRASILEIRA",
                "TER-DOM 12:00-22:00",
                donoId
        );

        Restaurante atualizado = restauranteGateway.atualizar(salvo);
        assertEquals("Restaurante Gateway Alterado " + sufixo, atualizado.getNome());
        assertEquals("Rua Restaurante Alterada", atualizado.getEndereco().getRua());
        assertEquals("BRASILEIRA", atualizado.getTipoCozinha());

        restauranteGateway.excluir(atualizado.getId());
        assertTrue(restauranteGateway.buscarPorId(atualizado.getId()).isEmpty());
    }
}
