package com.rafaelcosta.api_gestao_restaurantes.item_cardapio.usecase.dto;

import java.math.BigDecimal;

public record AtualizarItemCardapioInput(
        Long restauranteId,
        String nome,
        String descricao,
        BigDecimal preco,
        boolean apenasConsumoNoLocal,
        String caminhoFoto
) {
}
