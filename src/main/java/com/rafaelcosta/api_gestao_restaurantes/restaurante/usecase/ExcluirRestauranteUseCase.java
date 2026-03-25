package com.rafaelcosta.api_gestao_restaurantes.restaurante.usecase;

import com.rafaelcosta.api_gestao_restaurantes.restaurante.exception.RestauranteNaoEncontradoException;
import com.rafaelcosta.api_gestao_restaurantes.restaurante.gateway.IRestauranteGateway;

public class ExcluirRestauranteUseCase {
    private final IRestauranteGateway restauranteGateway;

    private ExcluirRestauranteUseCase(IRestauranteGateway restauranteGateway) {
        this.restauranteGateway = restauranteGateway;
    }

    public static ExcluirRestauranteUseCase create(IRestauranteGateway restauranteGateway) {
        return new ExcluirRestauranteUseCase(restauranteGateway);
    }

    public void run(Long id) {
        restauranteGateway.buscarPorId(id).orElseThrow(RestauranteNaoEncontradoException::new);
        restauranteGateway.excluir(id);
    }
}
