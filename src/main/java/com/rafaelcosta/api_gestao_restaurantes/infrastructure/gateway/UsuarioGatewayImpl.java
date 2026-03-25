package com.rafaelcosta.api_gestao_restaurantes.infrastructure.gateway;

import com.rafaelcosta.api_gestao_restaurantes.infrastructure.persistence.tipo_usuario.SpringDataTipoUsuarioRepository;
import com.rafaelcosta.api_gestao_restaurantes.infrastructure.persistence.tipo_usuario.TipoUsuarioJpaEntity;
import com.rafaelcosta.api_gestao_restaurantes.infrastructure.persistence.usuario.SpringDataUsuarioRepository;
import com.rafaelcosta.api_gestao_restaurantes.infrastructure.persistence.usuario.UsuarioJpaEntity;
import com.rafaelcosta.api_gestao_restaurantes.infrastructure.persistence.usuario.UsuarioPersistenceMapper;
import com.rafaelcosta.api_gestao_restaurantes.tipo_usuario.exception.TipoUsuarioNaoEncontradoException;
import com.rafaelcosta.api_gestao_restaurantes.usuario.entity.Usuario;
import com.rafaelcosta.api_gestao_restaurantes.usuario.exception.UsuarioNaoEncontradoException;
import com.rafaelcosta.api_gestao_restaurantes.usuario.gateway.IUsuarioGateway;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Component
public class UsuarioGatewayImpl implements IUsuarioGateway {
    private final SpringDataUsuarioRepository repository;
    private final SpringDataTipoUsuarioRepository tipoUsuarioRepository;
    private final UsuarioPersistenceMapper mapper;

    public UsuarioGatewayImpl(
            SpringDataUsuarioRepository repository,
            SpringDataTipoUsuarioRepository tipoUsuarioRepository,
            UsuarioPersistenceMapper mapper
    ) {
        this.repository = repository;
        this.tipoUsuarioRepository = tipoUsuarioRepository;
        this.mapper = mapper;
    }

    @Override
    @Transactional
    public Usuario salvar(Usuario usuario) {
        TipoUsuarioJpaEntity tipoUsuarioEntity = buscarTipoUsuarioPorId(usuario.getTipoUsuarioId());
        UsuarioJpaEntity saved = repository.saveAndFlush(mapper.toJpaEntity(usuario, tipoUsuarioEntity));
        UsuarioJpaEntity recarregado = repository.findById(saved.getId())
                .orElseThrow(UsuarioNaoEncontradoException::new);
        return mapper.toDomain(recarregado);
    }

    @Override
    @Transactional
    public Usuario atualizar(Usuario usuario) {
        UsuarioJpaEntity entity = repository.findById(usuario.getId())
                .orElseThrow(UsuarioNaoEncontradoException::new);

        TipoUsuarioJpaEntity tipoUsuarioEntity = buscarTipoUsuarioPorId(usuario.getTipoUsuarioId());
        mapper.updateJpaEntity(usuario, entity, tipoUsuarioEntity);

        repository.saveAndFlush(entity);
        UsuarioJpaEntity recarregado = repository.findById(usuario.getId())
                .orElseThrow(UsuarioNaoEncontradoException::new);
        return mapper.toDomain(recarregado);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Usuario> buscarPorId(UUID id) {
        return repository.findById(id).map(mapper::toDomain);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Usuario> buscarPorEmail(String email) {
        return repository.findByEmail(email).map(mapper::toDomain);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Usuario> buscarPorLogin(String login) {
        return repository.findByLogin(login).map(mapper::toDomain);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Usuario> listarTodos() {
        return repository.findAll().stream().map(mapper::toDomain).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<Usuario> buscarPorNome(String nome) {
        return repository.findByNomeContainingIgnoreCase(nome)
                .stream()
                .map(mapper::toDomain)
                .toList();
    }

    @Override
    @Transactional
    public void excluir(UUID id) {
        repository.deleteById(id);
    }

    private TipoUsuarioJpaEntity buscarTipoUsuarioPorId(Long id) {
        return tipoUsuarioRepository.findById(id)
                .orElseThrow(TipoUsuarioNaoEncontradoException::new);
    }
}
