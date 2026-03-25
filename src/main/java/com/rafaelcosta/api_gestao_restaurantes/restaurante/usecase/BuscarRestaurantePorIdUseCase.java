package com.rafaelcosta.api_gestao_restaurantes.restaurante.usecase;

import com.rafaelcosta.api_gestao_restaurantes.restaurante.exception.RestauranteNaoEncontradoException;
import com.rafaelcosta.api_gestao_restaurantes.restaurante.gateway.IRestauranteGateway;
import com.rafaelcosta.api_gestao_restaurantes.restaurante.usecase.dto.RestauranteOutput;

public class BuscarRestaurantePorIdUseCase {
    private final IRestauranteGateway restauranteGateway;

    private BuscarRestaurantePorIdUseCase(IRestauranteGateway restauranteGateway) {
        this.restauranteGateway = restauranteGateway;
    }

    public static BuscarRestaurantePorIdUseCase create(IRestauranteGateway restauranteGateway) {
        return new BuscarRestaurantePorIdUseCase(restauranteGateway);
    }

    public RestauranteOutput run(Long id) {
        var restaurante = restauranteGateway.buscarPorId(id).orElseThrow(RestauranteNaoEncontradoException::new);
        return new RestauranteOutput(restaurante.getId(), restaurante.getNome(), restaurante.getEndereco(), restaurante.getTipoCozinha(), restaurante.getHorarioFuncionamento(), restaurante.getDonoId());
    }
}
