package com.rafaelcosta.api_gestao_restaurantes.shared.domain.valueobject;

import lombok.Getter;

@Getter
public class Endereco {

    private String rua;
    private String numero;
    private String complemento;
    private String bairro;
    private String cidade;
    private String estado;
    private String cep;

    private Endereco() {
    }

    public static Endereco create(
            String rua,
            String numero,
            String complemento,
            String bairro,
            String cidade,
            String estado,
            String cep
    ) {
        Endereco endereco = new Endereco();
        endereco.setRua(rua);
        endereco.setNumero(numero);
        endereco.setComplemento(complemento);
        endereco.setBairro(bairro);
        endereco.setCidade(cidade);
        endereco.setEstado(estado);
        endereco.setCep(cep);
        return endereco;
    }

    private void setRua(String rua) {
        if (rua == null || rua.isBlank()) {
            throw new IllegalArgumentException("Rua é obrigatória");
        }
        this.rua = rua.trim();
    }

    private void setNumero(String numero) {
        if (numero == null || numero.isBlank()) {
            throw new IllegalArgumentException("Número é obrigatório");
        }
        this.numero = numero.trim();
    }

    private void setComplemento(String complemento) {
        this.complemento = complemento == null ? null : complemento.trim();
    }

    private void setBairro(String bairro) {
        if (bairro == null || bairro.isBlank()) {
            throw new IllegalArgumentException("Bairro é obrigatório");
        }
        this.bairro = bairro.trim();
    }

    private void setCidade(String cidade) {
        if (cidade == null || cidade.isBlank()) {
            throw new IllegalArgumentException("Cidade é obrigatória");
        }
        this.cidade = cidade.trim();
    }

    private void setEstado(String estado) {
        if (estado == null || estado.isBlank()) {
            throw new IllegalArgumentException("Estado é obrigatório");
        }
        if (estado.trim().length() != 2) {
            throw new IllegalArgumentException("Estado deve ter 2 caracteres");
        }
        this.estado = estado.trim().toUpperCase();
    }

    private void setCep(String cep) {
        if (cep == null || cep.isBlank()) {
            throw new IllegalArgumentException("CEP é obrigatório");
        }
        this.cep = cep.trim();
    }

}