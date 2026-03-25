package com.rafaelcosta.api_gestao_restaurantes.item_cardapio.rest.dto.request;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record AtualizarItemCardapioRequest(
        @NotNull(message = "Restaurante é obrigatório")
        Long restauranteId,

        @NotBlank(message = "Nome é obrigatório")
        String nome,

        @NotBlank(message = "Descrição é obrigatória")
        String descricao,

        @NotNull(message = "Preço é obrigatório")
        @DecimalMin(value = "0.00", inclusive = true, message = "Preço deve ser maior ou igual a zero")
        BigDecimal preco,

        boolean apenasConsumoNoLocal,

        @NotBlank(message = "Caminho da foto é obrigatório")
        String caminhoFoto
) {
}
