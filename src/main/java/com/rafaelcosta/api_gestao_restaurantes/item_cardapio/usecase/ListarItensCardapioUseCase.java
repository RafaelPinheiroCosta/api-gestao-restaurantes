package com.rafaelcosta.api_gestao_restaurantes.item_cardapio.usecase;

import com.rafaelcosta.api_gestao_restaurantes.item_cardapio.gateway.IItemCardapioGateway;
import com.rafaelcosta.api_gestao_restaurantes.item_cardapio.usecase.dto.ItemCardapioOutput;

import java.util.List;

public class ListarItensCardapioUseCase {

    private final IItemCardapioGateway itemCardapioGateway;

    private ListarItensCardapioUseCase(IItemCardapioGateway itemCardapioGateway) {
        this.itemCardapioGateway = itemCardapioGateway;
    }

    public static ListarItensCardapioUseCase create(IItemCardapioGateway itemCardapioGateway) {
        return new ListarItensCardapioUseCase(itemCardapioGateway);
    }

    public List<ItemCardapioOutput> run() {
        return itemCardapioGateway.listarTodos().stream()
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
