package com.rafaelcosta.api_gestao_restaurantes.infrastructure.gateway;

import com.rafaelcosta.api_gestao_restaurantes.infrastructure.persistence.restaurante.RestauranteJpaEntity;
import com.rafaelcosta.api_gestao_restaurantes.infrastructure.persistence.restaurante.RestaurantePersistenceMapper;
import com.rafaelcosta.api_gestao_restaurantes.infrastructure.persistence.restaurante.SpringDataRestauranteRepository;
import com.rafaelcosta.api_gestao_restaurantes.infrastructure.persistence.usuario.SpringDataUsuarioRepository;
import com.rafaelcosta.api_gestao_restaurantes.restaurante.entity.Restaurante;
import com.rafaelcosta.api_gestao_restaurantes.restaurante.exception.RestauranteNaoEncontradoException;
import com.rafaelcosta.api_gestao_restaurantes.restaurante.gateway.IRestauranteGateway;
import com.rafaelcosta.api_gestao_restaurantes.usuario.exception.UsuarioNaoEncontradoException;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Component
public class RestauranteGatewayImpl implements IRestauranteGateway {
    private final SpringDataRestauranteRepository restauranteRepository; private final SpringDataUsuarioRepository usuarioRepository; private final RestaurantePersistenceMapper mapper;
    public RestauranteGatewayImpl(SpringDataRestauranteRepository restauranteRepository, SpringDataUsuarioRepository usuarioRepository, RestaurantePersistenceMapper mapper) { this.restauranteRepository = restauranteRepository; this.usuarioRepository = usuarioRepository; this.mapper = mapper; }
    @Override public Restaurante salvar(Restaurante restaurante) { var donoEntity = usuarioRepository.findById(restaurante.getDonoId()).orElseThrow(UsuarioNaoEncontradoException::new); var saved = restauranteRepository.save(mapper.toJpaEntity(restaurante, donoEntity)); return mapper.toDomain(saved); }
    @Override public Restaurante atualizar(Restaurante restaurante) { var donoEntity = usuarioRepository.findById(restaurante.getDonoId()).orElseThrow(UsuarioNaoEncontradoException::new); RestauranteJpaEntity entityExistente = restauranteRepository.findById(restaurante.getId()).orElseThrow(RestauranteNaoEncontradoException::new); mapper.updateJpaEntity(restaurante, entityExistente, donoEntity); return mapper.toDomain(restauranteRepository.save(entityExistente)); }
    @Override public Optional<Restaurante> buscarPorId(Long id) { return restauranteRepository.findById(id).map(mapper::toDomain); }
    @Override public List<Restaurante> listarTodos() { return restauranteRepository.findAll().stream().map(mapper::toDomain).toList(); }
    @Override public List<Restaurante> listarPorDonoId(UUID donoId) { return restauranteRepository.findByDono_Id(donoId).stream().map(mapper::toDomain).toList(); }
    @Override public void excluir(Long id) { restauranteRepository.deleteById(id); }
}
