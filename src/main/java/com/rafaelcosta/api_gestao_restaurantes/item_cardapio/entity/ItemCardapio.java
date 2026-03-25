package com.rafaelcosta.api_gestao_restaurantes.item_cardapio.entity;

import lombok.Getter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
public class ItemCardapio {

    private Long id;
    private Long restauranteId;
    private String nome;
    private String descricao;
    private BigDecimal preco;
    private boolean apenasConsumoNoLocal;
    private String caminhoFoto;
    private LocalDateTime criadoEm;
    private LocalDateTime atualizadoEm;

    private ItemCardapio() {
    }

    public static ItemCardapio createNovo(
            Long restauranteId,
            String nome,
            String descricao,
            BigDecimal preco,
            boolean apenasConsumoNoLocal,
            String caminhoFoto
    ) {
        ItemCardapio item = new ItemCardapio();
        item.setRestauranteId(restauranteId);
        item.setNome(nome);
        item.setDescricao(descricao);
        item.setPreco(preco);
        item.apenasConsumoNoLocal = apenasConsumoNoLocal;
        item.setCaminhoFoto(caminhoFoto);
        item.criadoEm = LocalDateTime.now();
        item.atualizadoEm = LocalDateTime.now();
        return item;
    }

    public static ItemCardapio createExistente(
            Long id,
            Long restauranteId,
            String nome,
            String descricao,
            BigDecimal preco,
            boolean apenasConsumoNoLocal,
            String caminhoFoto,
            LocalDateTime criadoEm,
            LocalDateTime atualizadoEm
    ) {
        if (id == null) {
            throw new IllegalArgumentException("Id do item do cardápio é obrigatório");
        }

        ItemCardapio item = new ItemCardapio();
        item.id = id;
        item.setRestauranteId(restauranteId);
        item.setNome(nome);
        item.setDescricao(descricao);
        item.setPreco(preco);
        item.apenasConsumoNoLocal = apenasConsumoNoLocal;
        item.setCaminhoFoto(caminhoFoto);
        item.criadoEm = criadoEm;
        item.atualizadoEm = atualizadoEm;
        return item;
    }

    public void alterarDados(
            Long restauranteId,
            String nome,
            String descricao,
            BigDecimal preco,
            boolean apenasConsumoNoLocal,
            String caminhoFoto
    ) {
        setRestauranteId(restauranteId);
        setNome(nome);
        setDescricao(descricao);
        setPreco(preco);
        this.apenasConsumoNoLocal = apenasConsumoNoLocal;
        setCaminhoFoto(caminhoFoto);
        this.atualizadoEm = LocalDateTime.now();
    }

    private void setRestauranteId(Long restauranteId) {
        if (restauranteId == null) {
            throw new IllegalArgumentException("Restaurante do item é obrigatório");
        }
        this.restauranteId = restauranteId;
    }

    private void setNome(String nome) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Nome do item é obrigatório");
        }
        this.nome = nome.trim();
    }

    private void setDescricao(String descricao) {
        if (descricao == null || descricao.isBlank()) {
            throw new IllegalArgumentException("Descrição do item é obrigatória");
        }
        this.descricao = descricao.trim();
    }

    private void setPreco(BigDecimal preco) {
        if (preco == null) {
            throw new IllegalArgumentException("Preço do item é obrigatório");
        }
        if (preco.signum() < 0) {
            throw new IllegalArgumentException("Preço do item não pode ser negativo");
        }
        this.preco = preco;
    }

    private void setCaminhoFoto(String caminhoFoto) {
        if (caminhoFoto == null || caminhoFoto.isBlank()) {
            throw new IllegalArgumentException("Caminho da foto é obrigatório");
        }
        this.caminhoFoto = caminhoFoto.trim();
    }
}
