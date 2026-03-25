package com.rafaelcosta.api_gestao_restaurantes.item_cardapio.usecase;

import com.rafaelcosta.api_gestao_restaurantes.item_cardapio.exception.ItemCardapioNaoEncontradoException;
import com.rafaelcosta.api_gestao_restaurantes.item_cardapio.gateway.IItemCardapioGateway;

public class ExcluirItemCardapioUseCase {
    private final IItemCardapioGateway itemCardapioGateway;

    private ExcluirItemCardapioUseCase(IItemCardapioGateway itemCardapioGateway) {
        this.itemCardapioGateway = itemCardapioGateway;
    }

    public static ExcluirItemCardapioUseCase create(IItemCardapioGateway itemCardapioGateway) {
        return new ExcluirItemCardapioUseCase(itemCardapioGateway);
    }

    public void run(Long id) {
        itemCardapioGateway.buscarPorId(id).orElseThrow(ItemCardapioNaoEncontradoException::new);
        itemCardapioGateway.excluir(id);
    }
}
