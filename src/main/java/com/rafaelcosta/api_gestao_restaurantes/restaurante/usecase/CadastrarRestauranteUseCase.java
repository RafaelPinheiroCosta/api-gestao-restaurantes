package com.rafaelcosta.api_gestao_restaurantes.restaurante.usecase;

import com.rafaelcosta.api_gestao_restaurantes.restaurante.entity.Restaurante;
import com.rafaelcosta.api_gestao_restaurantes.restaurante.exception.DonoRestauranteInvalidoException;
import com.rafaelcosta.api_gestao_restaurantes.restaurante.exception.RestauranteNaoEncontradoException;
import com.rafaelcosta.api_gestao_restaurantes.restaurante.gateway.IRestauranteGateway;
import com.rafaelcosta.api_gestao_restaurantes.restaurante.usecase.dto.CadastrarRestauranteInput;
import com.rafaelcosta.api_gestao_restaurantes.restaurante.usecase.dto.RestauranteOutput;
import com.rafaelcosta.api_gestao_restaurantes.usuario.exception.UsuarioNaoEncontradoException;
import com.rafaelcosta.api_gestao_restaurantes.usuario.gateway.IUsuarioGateway;

public class CadastrarRestauranteUseCase {
    private final IRestauranteGateway restauranteGateway;
    private final IUsuarioGateway usuarioGateway;

    private CadastrarRestauranteUseCase(IRestauranteGateway restauranteGateway, IUsuarioGateway usuarioGateway) {
        this.restauranteGateway = restauranteGateway;
        this.usuarioGateway = usuarioGateway;
    }

    public static CadastrarRestauranteUseCase create(IRestauranteGateway restauranteGateway, IUsuarioGateway usuarioGateway) {
        return new CadastrarRestauranteUseCase(restauranteGateway, usuarioGateway);
    }

    public RestauranteOutput run(CadastrarRestauranteInput input) {
        var dono = usuarioGateway.buscarPorId(input.donoId()).orElseThrow(UsuarioNaoEncontradoException::new);
        if (!com.rafaelcosta.api_gestao_restaurantes.auth.entity.RoleResolver.isDonoRestaurantePerfil(dono.getPerfilTipo())) throw new DonoRestauranteInvalidoException();
        Restaurante salvo = restauranteGateway.salvar(Restaurante.createNovo(input.nome(), input.endereco(), input.tipoCozinha(), input.horarioFuncionamento(), input.donoId()));
        return new RestauranteOutput(salvo.getId(), salvo.getNome(), salvo.getEndereco(), salvo.getTipoCozinha(), salvo.getHorarioFuncionamento(), salvo.getDonoId());
    }
}
