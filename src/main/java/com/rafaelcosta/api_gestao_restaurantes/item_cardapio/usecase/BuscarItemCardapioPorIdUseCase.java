package com.rafaelcosta.api_gestao_restaurantes.item_cardapio.usecase;

import com.rafaelcosta.api_gestao_restaurantes.item_cardapio.exception.ItemCardapioNaoEncontradoException;
import com.rafaelcosta.api_gestao_restaurantes.item_cardapio.gateway.IItemCardapioGateway;
import com.rafaelcosta.api_gestao_restaurantes.item_cardapio.usecase.dto.ItemCardapioOutput;

public class BuscarItemCardapioPorIdUseCase {
    private final IItemCardapioGateway itemCardapioGateway;

    private BuscarItemCardapioPorIdUseCase(IItemCardapioGateway itemCardapioGateway) {
        this.itemCardapioGateway = itemCardapioGateway;
    }

    public static BuscarItemCardapioPorIdUseCase create(IItemCardapioGateway itemCardapioGateway) {
        return new BuscarItemCardapioPorIdUseCase(itemCardapioGateway);
    }

    public ItemCardapioOutput run(Long id) {
        var item = itemCardapioGateway.buscarPorId(id).orElseThrow(ItemCardapioNaoEncontradoException::new);
        return new ItemCardapioOutput(item.getId(), item.getRestauranteId(), item.getNome(), item.getDescricao(), item.getPreco(), item.isApenasConsumoNoLocal(), item.getCaminhoFoto());
    }
}
