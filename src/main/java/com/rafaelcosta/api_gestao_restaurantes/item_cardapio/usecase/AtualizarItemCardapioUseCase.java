package com.rafaelcosta.api_gestao_restaurantes.item_cardapio.usecase;

import com.rafaelcosta.api_gestao_restaurantes.item_cardapio.exception.ItemCardapioNaoEncontradoException;
import com.rafaelcosta.api_gestao_restaurantes.item_cardapio.gateway.IItemCardapioGateway;
import com.rafaelcosta.api_gestao_restaurantes.item_cardapio.usecase.dto.AtualizarItemCardapioInput;
import com.rafaelcosta.api_gestao_restaurantes.item_cardapio.usecase.dto.ItemCardapioOutput;
import com.rafaelcosta.api_gestao_restaurantes.restaurante.exception.RestauranteNaoEncontradoException;
import com.rafaelcosta.api_gestao_restaurantes.restaurante.gateway.IRestauranteGateway;

public class AtualizarItemCardapioUseCase {
    private final IItemCardapioGateway itemCardapioGateway;
    private final IRestauranteGateway restauranteGateway;

    private AtualizarItemCardapioUseCase(IItemCardapioGateway itemCardapioGateway, IRestauranteGateway restauranteGateway) {
        this.itemCardapioGateway = itemCardapioGateway;
        this.restauranteGateway = restauranteGateway;
    }

    public static AtualizarItemCardapioUseCase create(IItemCardapioGateway itemCardapioGateway, IRestauranteGateway restauranteGateway) {
        return new AtualizarItemCardapioUseCase(itemCardapioGateway, restauranteGateway);
    }

    public ItemCardapioOutput run(Long id, AtualizarItemCardapioInput input) {
        restauranteGateway.buscarPorId(input.restauranteId()).orElseThrow(RestauranteNaoEncontradoException::new);
        var item = itemCardapioGateway.buscarPorId(id).orElseThrow(ItemCardapioNaoEncontradoException::new);
        item.alterarDados(input.restauranteId(), input.nome(), input.descricao(), input.preco(), input.apenasConsumoNoLocal(), input.caminhoFoto());
        var atualizado = itemCardapioGateway.atualizar(item);
        return new ItemCardapioOutput(atualizado.getId(), atualizado.getRestauranteId(), atualizado.getNome(), atualizado.getDescricao(), atualizado.getPreco(), atualizado.isApenasConsumoNoLocal(), atualizado.getCaminhoFoto());
    }
}
