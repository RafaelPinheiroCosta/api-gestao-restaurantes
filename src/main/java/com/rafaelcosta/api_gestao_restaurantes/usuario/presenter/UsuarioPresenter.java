package com.rafaelcosta.api_gestao_restaurantes.usuario.presenter;

import com.rafaelcosta.api_gestao_restaurantes.shared.domain.valueobject.Endereco;
import com.rafaelcosta.api_gestao_restaurantes.usuario.rest.dto.response.EnderecoResponse;
import com.rafaelcosta.api_gestao_restaurantes.usuario.rest.dto.response.UsuarioResponse;
import com.rafaelcosta.api_gestao_restaurantes.usuario.usecase.dto.UsuarioOutput;

import java.util.List;

public class UsuarioPresenter {

    private UsuarioPresenter() {
    }

    public static UsuarioResponse toResponse(UsuarioOutput output) {
        return new UsuarioResponse(
                output.id(),
                output.nome(),
                output.email(),
                output.login(),
                output.tipoUsuarioId(),
                output.perfilTipo(),
                toEnderecoResponse(output.endereco())
        );
    }

    public static List<UsuarioResponse> toResponseList(List<UsuarioOutput> outputs) {
        return outputs.stream()
                .map(UsuarioPresenter::toResponse)
                .toList();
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
