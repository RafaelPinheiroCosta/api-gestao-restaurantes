package com.rafaelcosta.api_gestao_restaurantes.restaurante.usecase;

import com.rafaelcosta.api_gestao_restaurantes.restaurante.gateway.IRestauranteGateway;
import com.rafaelcosta.api_gestao_restaurantes.restaurante.usecase.dto.RestauranteOutput;

import java.util.List;

public class ListarRestaurantesUseCase {

    private final IRestauranteGateway restauranteGateway;

    private ListarRestaurantesUseCase(IRestauranteGateway restauranteGateway) {
        this.restauranteGateway = restauranteGateway;
    }

    public static ListarRestaurantesUseCase create(IRestauranteGateway restauranteGateway) {
        return new ListarRestaurantesUseCase(restauranteGateway);
    }

    public List<RestauranteOutput> run() {
        return restauranteGateway.listarTodos().stream()
                .map(restaurante -> new RestauranteOutput(
                        restaurante.getId(),
                        restaurante.getNome(),
                        restaurante.getEndereco(),
                        restaurante.getTipoCozinha(),
                        restaurante.getHorarioFuncionamento(),
                        restaurante.getDonoId()
                ))
                .toList();
    }
}
