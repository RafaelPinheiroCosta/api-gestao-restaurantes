package com.rafaelcosta.api_gestao_restaurantes.usuario.exception;

import com.rafaelcosta.api_gestao_restaurantes.shared.domain.exception.OperacaoNaoPermitidaException;

public class AlteracaoEnderecoNaoPermitidaException extends OperacaoNaoPermitidaException {
    public AlteracaoEnderecoNaoPermitidaException() {
        super("Você não tem permissão para alterar o endereço deste usuário");
    }

    public AlteracaoEnderecoNaoPermitidaException(String message) {
        super(message);
    }
}
