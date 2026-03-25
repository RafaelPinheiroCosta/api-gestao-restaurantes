package com.rafaelcosta.api_gestao_restaurantes.infrastructure.persistence.item_cardapio;

import com.rafaelcosta.api_gestao_restaurantes.infrastructure.persistence.restaurante.RestauranteJpaEntity;
import com.rafaelcosta.api_gestao_restaurantes.item_cardapio.entity.ItemCardapio;
import org.springframework.stereotype.Component;

@Component
public class ItemCardapioPersistenceMapper {

    public ItemCardapioJpaEntity toJpaEntity(ItemCardapio itemCardapio, RestauranteJpaEntity restauranteEntity) {
        ItemCardapioJpaEntity entity = new ItemCardapioJpaEntity();
        updateJpaEntity(itemCardapio, entity, restauranteEntity);
        return entity;
    }

    public void updateJpaEntity(ItemCardapio itemCardapio, ItemCardapioJpaEntity entity, RestauranteJpaEntity restauranteEntity) {
        entity.setId(itemCardapio.getId());
        entity.setRestaurante(restauranteEntity);
        entity.setNome(itemCardapio.getNome());
        entity.setDescricao(itemCardapio.getDescricao());
        entity.setPreco(itemCardapio.getPreco());
        entity.setApenasConsumoNoLocal(itemCardapio.isApenasConsumoNoLocal());
        entity.setCaminhoFoto(itemCardapio.getCaminhoFoto());
        entity.setCriadoEm(itemCardapio.getCriadoEm());
        entity.setAtualizadoEm(itemCardapio.getAtualizadoEm());
    }

    public ItemCardapio toDomain(ItemCardapioJpaEntity entity) {
        return ItemCardapio.createExistente(
                entity.getId(),
                entity.getRestaurante().getId(),
                entity.getNome(),
                entity.getDescricao(),
                entity.getPreco(),
                entity.isApenasConsumoNoLocal(),
                entity.getCaminhoFoto(),
                entity.getCriadoEm(),
                entity.getAtualizadoEm()
        );
    }
}
