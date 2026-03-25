package com.rafaelcosta.api_gestao_restaurantes.infrastructure.persistence.restaurante;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface SpringDataRestauranteRepository extends JpaRepository<RestauranteJpaEntity, Long> {
    List<RestauranteJpaEntity> findByDono_Id(UUID donoId);
}
