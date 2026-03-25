package com.rafaelcosta.api_gestao_restaurantes.integration.gateway;

import com.rafaelcosta.api_gestao_restaurantes.integration.support.AbstractIntegrationTest;
import com.rafaelcosta.api_gestao_restaurantes.item_cardapio.entity.ItemCardapio;
import com.rafaelcosta.api_gestao_restaurantes.item_cardapio.gateway.IItemCardapioGateway;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class ItemCardapioGatewayImplIT extends AbstractIntegrationTest {

    @Autowired
    private IItemCardapioGateway itemCardapioGateway;

    @Test
    @DisplayName("Deve salvar buscar atualizar listar e excluir item de cardapio pelo gateway")
    void deveSalvarBuscarAtualizarListarEExcluirItemDeCardapioPeloGateway() {
        String sufixo = String.valueOf(System.nanoTime());

        ItemCardapio novo = ItemCardapio.createNovo(
                1L,
                "Item Gateway " + sufixo,
                "Descricao do item gateway",
                new BigDecimal("19.90"),
                false,
                "/fotos/item-gateway.png"
        );

        ItemCardapio salvo = itemCardapioGateway.salvar(novo);

        assertNotNull(salvo.getId());
        assertEquals(1L, salvo.getRestauranteId());
        assertEquals("Item Gateway " + sufixo, salvo.getNome());

        assertTrue(itemCardapioGateway.buscarPorId(salvo.getId()).isPresent());
        assertTrue(itemCardapioGateway.listarTodos().stream().anyMatch(i -> i.getId().equals(salvo.getId())));
        assertTrue(itemCardapioGateway.listarPorRestauranteId(1L).stream().anyMatch(i -> i.getId().equals(salvo.getId())));

        salvo.alterarDados(
                1L,
                "Item Gateway Alterado " + sufixo,
                "Descricao alterada",
                new BigDecimal("29.90"),
                true,
                "/fotos/item-gateway-alt.png"
        );

        ItemCardapio atualizado = itemCardapioGateway.atualizar(salvo);
        assertEquals("Item Gateway Alterado " + sufixo, atualizado.getNome());
        assertTrue(atualizado.isApenasConsumoNoLocal());
        assertEquals(new BigDecimal("29.90"), atualizado.getPreco());

        itemCardapioGateway.excluir(atualizado.getId());
        assertTrue(itemCardapioGateway.buscarPorId(atualizado.getId()).isEmpty());
    }
}
