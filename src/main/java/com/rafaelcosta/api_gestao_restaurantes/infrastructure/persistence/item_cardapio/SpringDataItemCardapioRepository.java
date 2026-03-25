package com.rafaelcosta.api_gestao_restaurantes.infrastructure.persistence.item_cardapio;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SpringDataItemCardapioRepository extends JpaRepository<ItemCardapioJpaEntity, Long> {
    List<ItemCardapioJpaEntity> findByRestaurante_Id(Long restauranteId);
}
