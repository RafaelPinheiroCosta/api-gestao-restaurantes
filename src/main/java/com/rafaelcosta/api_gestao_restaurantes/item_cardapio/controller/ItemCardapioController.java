package com.rafaelcosta.api_gestao_restaurantes.item_cardapio.controller;

import com.rafaelcosta.api_gestao_restaurantes.item_cardapio.gateway.IItemCardapioGateway;
import com.rafaelcosta.api_gestao_restaurantes.item_cardapio.presenter.ItemCardapioPresenter;
import com.rafaelcosta.api_gestao_restaurantes.item_cardapio.rest.dto.request.AtualizarItemCardapioRequest;
import com.rafaelcosta.api_gestao_restaurantes.item_cardapio.rest.dto.request.CadastrarItemCardapioRequest;
import com.rafaelcosta.api_gestao_restaurantes.item_cardapio.rest.dto.response.ItemCardapioResponse;
import com.rafaelcosta.api_gestao_restaurantes.item_cardapio.usecase.*;
import com.rafaelcosta.api_gestao_restaurantes.item_cardapio.usecase.dto.AtualizarItemCardapioInput;
import com.rafaelcosta.api_gestao_restaurantes.item_cardapio.usecase.dto.CadastrarItemCardapioInput;
import com.rafaelcosta.api_gestao_restaurantes.restaurante.gateway.IRestauranteGateway;

import java.util.List;

public class ItemCardapioController {

    private final IItemCardapioGateway itemCardapioGateway;
    private final IRestauranteGateway restauranteGateway;

    private ItemCardapioController(IItemCardapioGateway itemCardapioGateway, IRestauranteGateway restauranteGateway) {
        this.itemCardapioGateway = itemCardapioGateway;
        this.restauranteGateway = restauranteGateway;
    }

    public static ItemCardapioController create(IItemCardapioGateway itemCardapioGateway, IRestauranteGateway restauranteGateway) {
        return new ItemCardapioController(itemCardapioGateway, restauranteGateway);
    }

    public ItemCardapioResponse cadastrar(CadastrarItemCardapioRequest request) {
        var useCase = CadastrarItemCardapioUseCase.create(itemCardapioGateway, restauranteGateway);
        var output = useCase.run(new CadastrarItemCardapioInput(
                request.restauranteId(),
                request.nome(),
                request.descricao(),
                request.preco(),
                request.apenasConsumoNoLocal(),
                request.caminhoFoto()
        ));
        return ItemCardapioPresenter.toResponse(output);
    }

    public ItemCardapioResponse buscarPorId(Long id) {
        var useCase = BuscarItemCardapioPorIdUseCase.create(itemCardapioGateway);
        return ItemCardapioPresenter.toResponse(useCase.run(id));
    }

    public List<ItemCardapioResponse> listarTodos() {
        var useCase = ListarItensCardapioUseCase.create(itemCardapioGateway);
        return ItemCardapioPresenter.toResponseList(useCase.run());
    }

    public List<ItemCardapioResponse> listarPorRestaurante(Long restauranteId) {
        var useCase = ListarItensCardapioPorRestauranteUseCase.create(itemCardapioGateway);
        return ItemCardapioPresenter.toResponseList(useCase.run(restauranteId));
    }

    public ItemCardapioResponse atualizar(Long id, AtualizarItemCardapioRequest request) {
        var useCase = AtualizarItemCardapioUseCase.create(itemCardapioGateway, restauranteGateway);
        var output = useCase.run(id, new AtualizarItemCardapioInput(
                request.restauranteId(),
                request.nome(),
                request.descricao(),
                request.preco(),
                request.apenasConsumoNoLocal(),
                request.caminhoFoto()
        ));
        return ItemCardapioPresenter.toResponse(output);
    }

    public void excluir(Long id) {
        var useCase = ExcluirItemCardapioUseCase.create(itemCardapioGateway);
        useCase.run(id);
    }
}
