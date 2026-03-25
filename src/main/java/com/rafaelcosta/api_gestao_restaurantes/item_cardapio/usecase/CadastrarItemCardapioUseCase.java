package com.rafaelcosta.api_gestao_restaurantes.item_cardapio.usecase;

import com.rafaelcosta.api_gestao_restaurantes.item_cardapio.entity.ItemCardapio;
import com.rafaelcosta.api_gestao_restaurantes.item_cardapio.gateway.IItemCardapioGateway;
import com.rafaelcosta.api_gestao_restaurantes.item_cardapio.usecase.dto.CadastrarItemCardapioInput;
import com.rafaelcosta.api_gestao_restaurantes.item_cardapio.usecase.dto.ItemCardapioOutput;
import com.rafaelcosta.api_gestao_restaurantes.restaurante.exception.RestauranteNaoEncontradoException;
import com.rafaelcosta.api_gestao_restaurantes.restaurante.gateway.IRestauranteGateway;

public class CadastrarItemCardapioUseCase {
    private final IItemCardapioGateway itemCardapioGateway;
    private final IRestauranteGateway restauranteGateway;

    private CadastrarItemCardapioUseCase(IItemCardapioGateway itemCardapioGateway, IRestauranteGateway restauranteGateway) {
        this.itemCardapioGateway = itemCardapioGateway;
        this.restauranteGateway = restauranteGateway;
    }

    public static CadastrarItemCardapioUseCase create(IItemCardapioGateway itemCardapioGateway, IRestauranteGateway restauranteGateway) {
        return new CadastrarItemCardapioUseCase(itemCardapioGateway, restauranteGateway);
    }

    public ItemCardapioOutput run(CadastrarItemCardapioInput input) {
        restauranteGateway.buscarPorId(input.restauranteId()).orElseThrow(RestauranteNaoEncontradoException::new);
        var salvo = itemCardapioGateway.salvar(ItemCardapio.createNovo(input.restauranteId(), input.nome(), input.descricao(), input.preco(), input.apenasConsumoNoLocal(), input.caminhoFoto()));
        return new ItemCardapioOutput(salvo.getId(), salvo.getRestauranteId(), salvo.getNome(), salvo.getDescricao(), salvo.getPreco(), salvo.isApenasConsumoNoLocal(), salvo.getCaminhoFoto());
    }
}
