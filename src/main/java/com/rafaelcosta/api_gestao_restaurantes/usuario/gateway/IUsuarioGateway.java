package com.rafaelcosta.api_gestao_restaurantes.usuario.gateway;

import com.rafaelcosta.api_gestao_restaurantes.usuario.entity.Usuario;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface IUsuarioGateway {
    Usuario salvar(Usuario usuario);
    Usuario atualizar(Usuario usuario);
    Optional<Usuario> buscarPorId(UUID id);
    Optional<Usuario> buscarPorEmail(String email);
    Optional<Usuario> buscarPorLogin(String login);
    List<Usuario> listarTodos();
    List<Usuario> buscarPorNome(String nome);
    void excluir(UUID id);
}