package com.rafaelcosta.api_gestao_restaurantes.restaurante.usecase;

import com.rafaelcosta.api_gestao_restaurantes.restaurante.gateway.IRestauranteGateway;
import com.rafaelcosta.api_gestao_restaurantes.restaurante.usecase.dto.RestauranteOutput;

import java.util.List;
import java.util.UUID;

public class ListarRestaurantesPorDonoUseCase {

    private final IRestauranteGateway restauranteGateway;

    private ListarRestaurantesPorDonoUseCase(IRestauranteGateway restauranteGateway) {
        this.restauranteGateway = restauranteGateway;
    }

    public static ListarRestaurantesPorDonoUseCase create(IRestauranteGateway restauranteGateway) {
        return new ListarRestaurantesPorDonoUseCase(restauranteGateway);
    }

    public List<RestauranteOutput> run(UUID donoId) {
        return restauranteGateway.listarPorDonoId(donoId).stream()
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
