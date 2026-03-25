package com.rafaelcosta.api_gestao_restaurantes.infrastructure.gateway;

import com.rafaelcosta.api_gestao_restaurantes.infrastructure.persistence.item_cardapio.ItemCardapioPersistenceMapper;
import com.rafaelcosta.api_gestao_restaurantes.infrastructure.persistence.item_cardapio.SpringDataItemCardapioRepository;
import com.rafaelcosta.api_gestao_restaurantes.infrastructure.persistence.restaurante.SpringDataRestauranteRepository;
import com.rafaelcosta.api_gestao_restaurantes.item_cardapio.entity.ItemCardapio;
import com.rafaelcosta.api_gestao_restaurantes.item_cardapio.exception.ItemCardapioNaoEncontradoException;
import com.rafaelcosta.api_gestao_restaurantes.item_cardapio.gateway.IItemCardapioGateway;
import com.rafaelcosta.api_gestao_restaurantes.restaurante.exception.RestauranteNaoEncontradoException;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class ItemCardapioGatewayImpl implements IItemCardapioGateway {
    private final SpringDataItemCardapioRepository itemCardapioRepository; private final SpringDataRestauranteRepository restauranteRepository; private final ItemCardapioPersistenceMapper mapper;
    public ItemCardapioGatewayImpl(SpringDataItemCardapioRepository itemCardapioRepository, SpringDataRestauranteRepository restauranteRepository, ItemCardapioPersistenceMapper mapper) { this.itemCardapioRepository = itemCardapioRepository; this.restauranteRepository = restauranteRepository; this.mapper = mapper; }
    @Override public ItemCardapio salvar(ItemCardapio itemCardapio) { var restaurante = restauranteRepository.findById(itemCardapio.getRestauranteId()).orElseThrow(RestauranteNaoEncontradoException::new); return mapper.toDomain(itemCardapioRepository.save(mapper.toJpaEntity(itemCardapio, restaurante))); }
    @Override public ItemCardapio atualizar(ItemCardapio itemCardapio) { var entity = itemCardapioRepository.findById(itemCardapio.getId()).orElseThrow(ItemCardapioNaoEncontradoException::new); var restaurante = restauranteRepository.findById(itemCardapio.getRestauranteId()).orElseThrow(RestauranteNaoEncontradoException::new); mapper.updateJpaEntity(itemCardapio, entity, restaurante); return mapper.toDomain(itemCardapioRepository.save(entity)); }
    @Override public Optional<ItemCardapio> buscarPorId(Long id) { return itemCardapioRepository.findById(id).map(mapper::toDomain); }
    @Override public List<ItemCardapio> listarTodos() { return itemCardapioRepository.findAll().stream().map(mapper::toDomain).toList(); }
    @Override public List<ItemCardapio> listarPorRestauranteId(Long restauranteId) { return itemCardapioRepository.findByRestaurante_Id(restauranteId).stream().map(mapper::toDomain).toList(); }
    @Override public void excluir(Long id) { itemCardapioRepository.deleteById(id); }
}
