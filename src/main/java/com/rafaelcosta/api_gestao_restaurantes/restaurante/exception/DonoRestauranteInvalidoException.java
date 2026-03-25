package com.rafaelcosta.api_gestao_restaurantes.restaurante.exception;

import com.rafaelcosta.api_gestao_restaurantes.shared.domain.exception.OperacaoNaoPermitidaException;

public class DonoRestauranteInvalidoException extends OperacaoNaoPermitidaException {
    public DonoRestauranteInvalidoException() {
        super("O usuário informado não possui perfil de dono de restaurante");
    }

    public DonoRestauranteInvalidoException(String message) {
        super(message);
    }
}
