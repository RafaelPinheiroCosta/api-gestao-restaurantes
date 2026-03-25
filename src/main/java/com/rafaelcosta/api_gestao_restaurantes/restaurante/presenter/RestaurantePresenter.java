package com.rafaelcosta.api_gestao_restaurantes.restaurante.presenter;

import com.rafaelcosta.api_gestao_restaurantes.restaurante.rest.dto.response.RestauranteResponse;
import com.rafaelcosta.api_gestao_restaurantes.restaurante.usecase.dto.RestauranteOutput;
import com.rafaelcosta.api_gestao_restaurantes.shared.domain.valueobject.Endereco;
import com.rafaelcosta.api_gestao_restaurantes.usuario.rest.dto.response.EnderecoResponse;

import java.util.List;

public class RestaurantePresenter {

    private RestaurantePresenter() {
    }

    public static RestauranteResponse toResponse(RestauranteOutput output) {
        return new RestauranteResponse(
                output.id(),
                output.nome(),
                toEnderecoResponse(output.endereco()),
                output.tipoCozinha(),
                output.horarioFuncionamento(),
                output.donoId()
        );
    }

    public static List<RestauranteResponse> toResponseList(List<RestauranteOutput> outputs) {
        return outputs.stream().map(RestaurantePresenter::toResponse).toList();
    }

    private static EnderecoResponse toEnderecoResponse(Endereco endereco) {
        if (endereco == null) {
            return null;
        }

        return new EnderecoResponse(
                endereco.getRua(),
                endereco.getNumero(),
                endereco.getComplemento(),
                endereco.getBairro(),
                endereco.getCidade(),
                endereco.getEstado(),
                endereco.getCep()
        );
    }
}
