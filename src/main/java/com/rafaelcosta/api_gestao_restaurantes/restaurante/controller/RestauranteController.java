package com.rafaelcosta.api_gestao_restaurantes.restaurante.controller;

import com.rafaelcosta.api_gestao_restaurantes.restaurante.gateway.IRestauranteGateway;
import com.rafaelcosta.api_gestao_restaurantes.restaurante.presenter.RestaurantePresenter;
import com.rafaelcosta.api_gestao_restaurantes.restaurante.rest.dto.request.AtualizarRestauranteRequest;
import com.rafaelcosta.api_gestao_restaurantes.restaurante.rest.dto.request.CadastrarRestauranteRequest;
import com.rafaelcosta.api_gestao_restaurantes.restaurante.rest.dto.response.RestauranteResponse;
import com.rafaelcosta.api_gestao_restaurantes.restaurante.usecase.*;
import com.rafaelcosta.api_gestao_restaurantes.restaurante.usecase.dto.AtualizarRestauranteInput;
import com.rafaelcosta.api_gestao_restaurantes.restaurante.usecase.dto.CadastrarRestauranteInput;
import com.rafaelcosta.api_gestao_restaurantes.shared.domain.valueobject.Endereco;
import com.rafaelcosta.api_gestao_restaurantes.usuario.gateway.IUsuarioGateway;
import com.rafaelcosta.api_gestao_restaurantes.usuario.rest.dto.request.EnderecoRequest;

import java.util.List;
import java.util.UUID;

public class RestauranteController {

    private final IRestauranteGateway restauranteGateway;
    private final IUsuarioGateway usuarioGateway;

    private RestauranteController(IRestauranteGateway restauranteGateway, IUsuarioGateway usuarioGateway) {
        this.restauranteGateway = restauranteGateway;
        this.usuarioGateway = usuarioGateway;
    }

    public static RestauranteController create(IRestauranteGateway restauranteGateway, IUsuarioGateway usuarioGateway) {
        return new RestauranteController(restauranteGateway, usuarioGateway);
    }

    public RestauranteResponse cadastrar(CadastrarRestauranteRequest request) {
        var useCase = CadastrarRestauranteUseCase.create(restauranteGateway, usuarioGateway);
        var output = useCase.run(new CadastrarRestauranteInput(
                request.nome(),
                toEndereco(request.endereco()),
                request.tipoCozinha(),
                request.horarioFuncionamento(),
                request.donoId()
        ));
        return RestaurantePresenter.toResponse(output);
    }

    public RestauranteResponse buscarPorId(Long id) {
        var useCase = BuscarRestaurantePorIdUseCase.create(restauranteGateway);
        return RestaurantePresenter.toResponse(useCase.run(id));
    }

    public List<RestauranteResponse> listarTodos() {
        var useCase = ListarRestaurantesUseCase.create(restauranteGateway);
        return RestaurantePresenter.toResponseList(useCase.run());
    }

    public List<RestauranteResponse> listarPorDono(UUID donoId) {
        var useCase = ListarRestaurantesPorDonoUseCase.create(restauranteGateway);
        return RestaurantePresenter.toResponseList(useCase.run(donoId));
    }

    public RestauranteResponse atualizar(Long id, AtualizarRestauranteRequest request) {
        var useCase = AtualizarRestauranteUseCase.create(restauranteGateway, usuarioGateway);
        var output = useCase.run(id, new AtualizarRestauranteInput(
                request.nome(),
                toEndereco(request.endereco()),
                request.tipoCozinha(),
                request.horarioFuncionamento(),
                request.donoId()
        ));
        return RestaurantePresenter.toResponse(output);
    }

    public void excluir(Long id) {
        var useCase = ExcluirRestauranteUseCase.create(restauranteGateway);
        useCase.run(id);
    }

    private Endereco toEndereco(EnderecoRequest request) {
        return Endereco.create(
                request.rua(),
                request.numero(),
                request.complemento(),
                request.bairro(),
                request.cidade(),
                request.estado(),
                request.cep()
        );
    }
}
