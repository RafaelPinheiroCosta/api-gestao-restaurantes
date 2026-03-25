package com.rafaelcosta.api_gestao_restaurantes.item_cardapio.gateway;

import com.rafaelcosta.api_gestao_restaurantes.item_cardapio.entity.ItemCardapio;

import java.util.List;
import java.util.Optional;

public interface IItemCardapioGateway {
    ItemCardapio salvar(ItemCardapio itemCardapio);
    ItemCardapio atualizar(ItemCardapio itemCardapio);
    Optional<ItemCardapio> buscarPorId(Long id);
    List<ItemCardapio> listarTodos();
    List<ItemCardapio> listarPorRestauranteId(Long restauranteId);
    void excluir(Long id);
}
