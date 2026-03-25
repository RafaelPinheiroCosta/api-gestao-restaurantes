package com.rafaelcosta.api_gestao_restaurantes.unit.item_cardapio.entity;

import com.rafaelcosta.api_gestao_restaurantes.item_cardapio.entity.ItemCardapio;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class ItemCardapioEntityTest {

    @Test
    @DisplayName("Deve criar item novo")
    void deveCriarItemNovo() {
        ItemCardapio item = ItemCardapio.createNovo(1L, " Pizza ", " Queijo ", new BigDecimal("10.00"), true, " /foto.png ");

        assertAll(
                () -> assertEquals(1L, item.getRestauranteId()),
                () -> assertEquals("Pizza", item.getNome()),
                () -> assertEquals("Queijo", item.getDescricao()),
                () -> assertEquals(new BigDecimal("10.00"), item.getPreco()),
                () -> assertTrue(item.isApenasConsumoNoLocal()),
                () -> assertEquals("/foto.png", item.getCaminhoFoto()),
                () -> assertNotNull(item.getCriadoEm()),
                () -> assertNotNull(item.getAtualizadoEm())
        );
    }

    @Test
    @DisplayName("Deve criar item existente")
    void deveCriarItemExistente() {
        ItemCardapio item = ItemCardapio.createExistente(1L, 1L, "Pizza", "Queijo", new BigDecimal("10.00"), false,
                "/foto.png", LocalDateTime.now().minusDays(1), LocalDateTime.now());

        assertEquals(1L, item.getId());
    }

    @Test
    @DisplayName("Deve lançar erro ao criar item existente sem id")
    void deveLancarErroAoCriarItemExistenteSemId() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> ItemCardapio.createExistente(null, 1L, "Pizza", "Queijo", new BigDecimal("10.00"), false,
                        "/foto.png", LocalDateTime.now(), LocalDateTime.now()));

        assertEquals("Id do item do cardápio é obrigatório", ex.getMessage());
    }

    @Test
    @DisplayName("Deve alterar dados do item")
    void deveAlterarDadosDoItem() {
        ItemCardapio item = ItemCardapio.createNovo(1L, "Pizza", "Queijo", new BigDecimal("10.00"), false, "/foto.png");

        item.alterarDados(2L, "Lasanha", "Bolonhesa", new BigDecimal("20.00"), true, "/nova.png");

        assertAll(
                () -> assertEquals(2L, item.getRestauranteId()),
                () -> assertEquals("Lasanha", item.getNome()),
                () -> assertEquals("Bolonhesa", item.getDescricao()),
                () -> assertEquals(new BigDecimal("20.00"), item.getPreco()),
                () -> assertTrue(item.isApenasConsumoNoLocal()),
                () -> assertEquals("/nova.png", item.getCaminhoFoto())
        );
    }

    @Test
    @DisplayName("Deve lançar erro quando restaurante for nulo")
    void deveLancarErroQuandoRestauranteForNulo() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> ItemCardapio.createNovo(null, "Pizza", "Queijo", new BigDecimal("10.00"), false, "/foto.png"));

        assertEquals("Restaurante do item é obrigatório", ex.getMessage());
    }

    @Test
    @DisplayName("Deve lançar erro quando nome for inválido")
    void deveLancarErroQuandoNomeForInvalido() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> ItemCardapio.createNovo(1L, " ", "Queijo", new BigDecimal("10.00"), false, "/foto.png"));

        assertEquals("Nome do item é obrigatório", ex.getMessage());
    }

    @Test
    @DisplayName("Deve lançar erro quando descrição for inválida")
    void deveLancarErroQuandoDescricaoForInvalida() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> ItemCardapio.createNovo(1L, "Pizza", " ", new BigDecimal("10.00"), false, "/foto.png"));

        assertEquals("Descrição do item é obrigatória", ex.getMessage());
    }

    @Test
    @DisplayName("Deve lançar erro quando preço for nulo")
    void deveLancarErroQuandoPrecoForNulo() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> ItemCardapio.createNovo(1L, "Pizza", "Queijo", null, false, "/foto.png"));

        assertEquals("Preço do item é obrigatório", ex.getMessage());
    }

    @Test
    @DisplayName("Deve lançar erro quando preço for negativo")
    void deveLancarErroQuandoPrecoForNegativo() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> ItemCardapio.createNovo(1L, "Pizza", "Queijo", new BigDecimal("-1.00"), false, "/foto.png"));

        assertEquals("Preço do item não pode ser negativo", ex.getMessage());
    }

    @Test
    @DisplayName("Deve lançar erro quando caminho da foto for inválido")
    void deveLancarErroQuandoCaminhoDaFotoForInvalido() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> ItemCardapio.createNovo(1L, "Pizza", "Queijo", new BigDecimal("10.00"), false, " "));

        assertEquals("Caminho da foto é obrigatório", ex.getMessage());
    }
}
