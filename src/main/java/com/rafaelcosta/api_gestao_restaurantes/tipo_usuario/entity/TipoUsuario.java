package com.rafaelcosta.api_gestao_restaurantes.tipo_usuario.entity;

public class TipoUsuario {

    private Long id;
    private String nome;

    private TipoUsuario() {
    }

    public static TipoUsuario createNovo(String nome) {
        TipoUsuario tipoUsuario = new TipoUsuario();
        tipoUsuario.setNome(nome);
        return tipoUsuario;
    }

    public static TipoUsuario createExistente(Long id, String nome) {
        if (id == null) {
            throw new IllegalArgumentException("Id do tipo de usuário é obrigatório");
        }

        TipoUsuario tipoUsuario = new TipoUsuario();
        tipoUsuario.id = id;
        tipoUsuario.setNome(nome);
        return tipoUsuario;
    }

    public void alterarNome(String nome) {
        setNome(nome);
    }

    private void setNome(String nome) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Nome do tipo é obrigatório");
        }
        this.nome = nome.trim().toUpperCase();
    }

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }
}