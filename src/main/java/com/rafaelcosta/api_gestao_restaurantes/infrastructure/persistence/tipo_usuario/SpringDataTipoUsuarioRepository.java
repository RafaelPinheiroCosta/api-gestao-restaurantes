package com.rafaelcosta.api_gestao_restaurantes.infrastructure.persistence.tipo_usuario;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SpringDataTipoUsuarioRepository extends JpaRepository<TipoUsuarioJpaEntity, Long> {
    Optional<TipoUsuarioJpaEntity> findByNome(String nome);
}