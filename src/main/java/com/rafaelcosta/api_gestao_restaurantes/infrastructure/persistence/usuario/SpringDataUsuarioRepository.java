package com.rafaelcosta.api_gestao_restaurantes.infrastructure.persistence.usuario;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface SpringDataUsuarioRepository extends JpaRepository<UsuarioJpaEntity, UUID> {

    @Override
    @EntityGraph(attributePaths = {"tipoUsuario", "endereco"})
    Optional<UsuarioJpaEntity> findById(UUID uuid);

    @EntityGraph(attributePaths = {"tipoUsuario", "endereco"})
    Optional<UsuarioJpaEntity> findByEmail(String email);

    @EntityGraph(attributePaths = {"tipoUsuario", "endereco"})
    Optional<UsuarioJpaEntity> findByLogin(String login);

    @EntityGraph(attributePaths = {"tipoUsuario", "endereco"})
    List<UsuarioJpaEntity> findByNomeContainingIgnoreCase(String nome);

    @Override
    @EntityGraph(attributePaths = {"tipoUsuario", "endereco"})
    List<UsuarioJpaEntity> findAll();

    boolean existsByTipoUsuario_Id(Long tipoUsuarioId);
}