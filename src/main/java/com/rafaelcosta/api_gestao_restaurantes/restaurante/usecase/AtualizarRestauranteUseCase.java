package com.rafaelcosta.api_gestao_restaurantes.restaurante.usecase;

import com.rafaelcosta.api_gestao_restaurantes.restaurante.exception.DonoRestauranteInvalidoException;
import com.rafaelcosta.api_gestao_restaurantes.restaurante.exception.RestauranteNaoEncontradoException;
import com.rafaelcosta.api_gestao_restaurantes.restaurante.gateway.IRestauranteGateway;
import com.rafaelcosta.api_gestao_restaurantes.restaurante.usecase.dto.AtualizarRestauranteInput;
import com.rafaelcosta.api_gestao_restaurantes.restaurante.usecase.dto.RestauranteOutput;
import com.rafaelcosta.api_gestao_restaurantes.usuario.exception.UsuarioNaoEncontradoException;
import com.rafaelcosta.api_gestao_restaurantes.usuario.gateway.IUsuarioGateway;

public class AtualizarRestauranteUseCase {
    private final IRestauranteGateway restauranteGateway;
    private final IUsuarioGateway usuarioGateway;

    private AtualizarRestauranteUseCase(IRestauranteGateway restauranteGateway, IUsuarioGateway usuarioGateway) {
        this.restauranteGateway = restauranteGateway;
        this.usuarioGateway = usuarioGateway;
    }

    public static AtualizarRestauranteUseCase create(IRestauranteGateway restauranteGateway, IUsuarioGateway usuarioGateway) {
        return new AtualizarRestauranteUseCase(restauranteGateway, usuarioGateway);
    }

    public RestauranteOutput run(Long id, AtualizarRestauranteInput input) {
        var restaurante = restauranteGateway.buscarPorId(id).orElseThrow(RestauranteNaoEncontradoException::new);
        var donoIdFinal = input.donoId() != null ? input.donoId() : restaurante.getDonoId();
        var dono = usuarioGateway.buscarPorId(donoIdFinal).orElseThrow(UsuarioNaoEncontradoException::new);
        if (!com.rafaelcosta.api_gestao_restaurantes.auth.entity.RoleResolver.isDonoRestaurantePerfil(dono.getPerfilTipo())) throw new DonoRestauranteInvalidoException();
        restaurante.alterarDados(input.nome(), input.endereco(), input.tipoCozinha(), input.horarioFuncionamento(), donoIdFinal);
        var atualizado = restauranteGateway.atualizar(restaurante);
        return new RestauranteOutput(atualizado.getId(), atualizado.getNome(), atualizado.getEndereco(), atualizado.getTipoCozinha(), atualizado.getHorarioFuncionamento(), atualizado.getDonoId());
    }
}
