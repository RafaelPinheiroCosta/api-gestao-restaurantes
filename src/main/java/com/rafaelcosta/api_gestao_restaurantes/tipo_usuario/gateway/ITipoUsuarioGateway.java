package com.rafaelcosta.api_gestao_restaurantes.tipo_usuario.gateway;

import com.rafaelcosta.api_gestao_restaurantes.tipo_usuario.entity.TipoUsuario;

import java.util.List;
import java.util.Optional;

public interface ITipoUsuarioGateway {
    TipoUsuario salvar(TipoUsuario tipoUsuario);
    TipoUsuario atualizar(TipoUsuario tipoUsuario);
    Optional<TipoUsuario> buscarPorId(Long id);
    Optional<TipoUsuario> buscarPorNome(String nome);
    List<TipoUsuario> listarTodos();
    boolean existeUsuarioAssociado(Long tipoUsuarioId);
    void excluir(Long id);
}