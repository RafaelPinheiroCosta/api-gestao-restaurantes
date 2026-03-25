package com.rafaelcosta.api_gestao_restaurantes.usuario.entity;

import com.rafaelcosta.api_gestao_restaurantes.shared.domain.valueobject.Endereco;
import lombok.Getter;

import java.time.LocalDateTime;
import java.util.UUID;
import java.util.regex.Pattern;

@Getter
public class Usuario {

    private static final Pattern EMAIL_PATTERN =
            Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$");

    private UUID id;
    private String nome;
    private String email;
    private String login;
    private String senhaHash;
    private Long tipoUsuarioId;
    private String perfilTipo;
    private StatusCadastro statusCadastro;
    private LocalDateTime criadoEm;
    private LocalDateTime atualizadoEm;
    private Endereco endereco;

    private Usuario() {
    }

    public static Usuario createNovo(
            String nome,
            String email,
            String login,
            String senhaHash,
            Long tipoUsuarioId,
            String perfilTipo,
            Endereco endereco
    ) {
        Usuario usuario = new Usuario();
        usuario.setNome(nome);
        usuario.setEmail(email);
        usuario.setLogin(login);
        usuario.setSenhaHash(senhaHash);
        usuario.setTipoUsuario(tipoUsuarioId, perfilTipo);
        usuario.setEndereco(endereco);
        usuario.statusCadastro = StatusCadastro.PENDENTE;
        usuario.criadoEm = LocalDateTime.now();
        usuario.atualizadoEm = LocalDateTime.now();
        return usuario;
    }

    public static Usuario createExistente(
            UUID id,
            String nome,
            String email,
            String login,
            String senhaHash,
            Long tipoUsuarioId,
            String perfilTipo,
            StatusCadastro statusCadastro,
            LocalDateTime criadoEm,
            LocalDateTime atualizadoEm,
            Endereco endereco
    ) {
        if (id == null) {
            throw new IllegalArgumentException("Id do usuário é obrigatório");
        }

        Usuario usuario = new Usuario();
        usuario.id = id;
        usuario.setNome(nome);
        usuario.setEmail(email);
        usuario.setLogin(login);
        usuario.setSenhaHash(senhaHash);
        usuario.setTipoUsuario(tipoUsuarioId, perfilTipo);
        usuario.statusCadastro = statusCadastro;
        usuario.criadoEm = criadoEm;
        usuario.atualizadoEm = atualizadoEm;
        usuario.setEndereco(endereco);
        return usuario;
    }

    public void alterarDados(
            String nome,
            String email,
            String login,
            Long tipoUsuarioId,
            String perfilTipo,
            Endereco endereco
    ) {
        setNome(nome);
        setEmail(email);
        setLogin(login);
        setTipoUsuario(tipoUsuarioId, perfilTipo);
        setEndereco(endereco);
        this.atualizadoEm = LocalDateTime.now();
    }

    public void alterarSenhaHash(String novaSenhaHash) {
        setSenhaHash(novaSenhaHash);
        this.atualizadoEm = LocalDateTime.now();
    }

    public void definirEndereco(Endereco endereco) {
        this.endereco = endereco;
        this.atualizadoEm = LocalDateTime.now();
    }

    private void setNome(String nome) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Nome é obrigatório");
        }
        this.nome = nome.trim();
    }

    private void setEmail(String email) {
        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException("Email é obrigatório");
        }
        if (!EMAIL_PATTERN.matcher(email.trim()).matches()) {
            throw new IllegalArgumentException("Email inválido");
        }
        this.email = email.trim().toLowerCase();
    }

    private void setLogin(String login) {
        if (login == null || login.isBlank()) {
            throw new IllegalArgumentException("Login é obrigatório");
        }
        this.login = login.trim();
    }

    private void setSenhaHash(String senhaHash) {
        if (senhaHash == null || senhaHash.isBlank()) {
            throw new IllegalArgumentException("Senha hash é obrigatória");
        }
        this.senhaHash = senhaHash;
    }

    private void setTipoUsuario(Long tipoUsuarioId, String perfilTipo) {
        if (tipoUsuarioId == null) {
            throw new IllegalArgumentException("Tipo de usuário é obrigatório");
        }
        this.tipoUsuarioId = tipoUsuarioId;
        this.perfilTipo = perfilTipo == null || perfilTipo.isBlank()
                ? null
                : perfilTipo.trim().toUpperCase();
    }

    private void setEndereco(Endereco endereco) {
        this.endereco = endereco;
    }
}
