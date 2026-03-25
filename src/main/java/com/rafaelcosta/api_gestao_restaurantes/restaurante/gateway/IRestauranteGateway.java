package com.rafaelcosta.api_gestao_restaurantes.restaurante.gateway;

import com.rafaelcosta.api_gestao_restaurantes.restaurante.entity.Restaurante;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface IRestauranteGateway {
    Restaurante salvar(Restaurante restaurante);

    Restaurante atualizar(Restaurante restaurante);

    Optional<Restaurante> buscarPorId(Long id);

    List<Restaurante> listarTodos();

    List<Restaurante> listarPorDonoId(UUID donoId);

    void excluir(Long id);
}
