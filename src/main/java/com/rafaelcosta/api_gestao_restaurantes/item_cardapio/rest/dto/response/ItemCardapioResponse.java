package com.rafaelcosta.api_gestao_restaurantes.item_cardapio.rest.dto.response;

import java.math.BigDecimal;

public record ItemCardapioResponse(
        Long id,
        Long restauranteId,
        String nome,
        String descricao,
        BigDecimal preco,
        boolean apenasConsumoNoLocal,
        String caminhoFoto
) {
}
