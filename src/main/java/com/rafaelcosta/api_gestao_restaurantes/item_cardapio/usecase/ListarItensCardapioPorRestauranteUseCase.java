package com.rafaelcosta.api_gestao_restaurantes.item_cardapio.usecase;

import com.rafaelcosta.api_gestao_restaurantes.item_cardapio.gateway.IItemCardapioGateway;
import com.rafaelcosta.api_gestao_restaurantes.item_cardapio.usecase.dto.ItemCardapioOutput;

import java.util.List;

public class ListarItensCardapioPorRestauranteUseCase {

    private final IItemCardapioGateway itemCardapioGateway;

    private ListarItensCardapioPorRestauranteUseCase(IItemCardapioGateway itemCardapioGateway) {
        this.itemCardapioGateway = itemCardapioGateway;
    }

    public static ListarItensCardapioPorRestauranteUseCase create(IItemCardapioGateway itemCardapioGateway) {
        return new ListarItensCardapioPorRestauranteUseCase(itemCardapioGateway);
    }

    public List<ItemCardapioOutput> run(Long restauranteId) {
        return itemCardapioGateway.listarPorRestauranteId(restauranteId).stream()
                .map(item -> new ItemCardapioOutput(
                        item.getId(),
                        item.getRestauranteId(),
                        item.getNome(),
                        item.getDescricao(),
                        item.getPreco(),
                        item.isApenasConsumoNoLocal(),
                        item.getCaminhoFoto()
                ))
                .toList();
    }
}
