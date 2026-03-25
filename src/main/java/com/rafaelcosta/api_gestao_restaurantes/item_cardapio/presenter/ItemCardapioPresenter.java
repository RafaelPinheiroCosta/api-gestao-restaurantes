package com.rafaelcosta.api_gestao_restaurantes.item_cardapio.presenter;

import com.rafaelcosta.api_gestao_restaurantes.item_cardapio.rest.dto.response.ItemCardapioResponse;
import com.rafaelcosta.api_gestao_restaurantes.item_cardapio.usecase.dto.ItemCardapioOutput;

import java.util.List;

public class ItemCardapioPresenter {

    private ItemCardapioPresenter() {
    }

    public static ItemCardapioResponse toResponse(ItemCardapioOutput output) {
        return new ItemCardapioResponse(
                output.id(),
                output.restauranteId(),
                output.nome(),
                output.descricao(),
                output.preco(),
                output.apenasConsumoNoLocal(),
                output.caminhoFoto()
        );
    }

    public static List<ItemCardapioResponse> toResponseList(List<ItemCardapioOutput> outputs) {
        return outputs.stream().map(ItemCardapioPresenter::toResponse).toList();
    }
}
