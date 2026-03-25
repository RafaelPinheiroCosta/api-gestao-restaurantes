package com.rafaelcosta.api_gestao_restaurantes.shared.domain.exception;

public class NaoAutenticadoException extends RegraDeNegocioException {
    public NaoAutenticadoException(String message) {
        super(message);
    }
}
