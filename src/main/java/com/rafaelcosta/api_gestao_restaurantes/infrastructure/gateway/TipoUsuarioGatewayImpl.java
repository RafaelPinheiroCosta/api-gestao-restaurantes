
package com.rafaelcosta.api_gestao_restaurantes.infrastructure.gateway;

import com.rafaelcosta.api_gestao_restaurantes.infrastructure.persistence.tipo_usuario.SpringDataTipoUsuarioRepository;
import com.rafaelcosta.api_gestao_restaurantes.infrastructure.persistence.tipo_usuario.TipoUsuarioJpaEntity;
import com.rafaelcosta.api_gestao_restaurantes.infrastructure.persistence.usuario.SpringDataUsuarioRepository;
import com.rafaelcosta.api_gestao_restaurantes.tipo_usuario.entity.TipoUsuario;
import com.rafaelcosta.api_gestao_restaurantes.tipo_usuario.exception.TipoUsuarioNaoEncontradoException;
import com.rafaelcosta.api_gestao_restaurantes.tipo_usuario.gateway.ITipoUsuarioGateway;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class TipoUsuarioGatewayImpl implements ITipoUsuarioGateway {
    private final SpringDataTipoUsuarioRepository tipoUsuarioRepository;
    private final SpringDataUsuarioRepository usuarioRepository;

    public TipoUsuarioGatewayImpl(
            SpringDataTipoUsuarioRepository tipoUsuarioRepository,
            SpringDataUsuarioRepository usuarioRepository
    ) {
        this.tipoUsuarioRepository = tipoUsuarioRepository;
        this.usuarioRepository = usuarioRepository;
    }

    @Override
    public TipoUsuario salvar(TipoUsuario tipoUsuario) {
        TipoUsuarioJpaEntity entity = new TipoUsuarioJpaEntity();
        entity.setNome(tipoUsuario.getNome());
        TipoUsuarioJpaEntity saved = tipoUsuarioRepository.save(entity);
        return TipoUsuario.createExistente(saved.getId(), saved.getNome());
    }

    @Override
    public TipoUsuario atualizar(TipoUsuario tipoUsuario) {
        TipoUsuarioJpaEntity entity = tipoUsuarioRepository.findById(tipoUsuario.getId())
                .orElseThrow(TipoUsuarioNaoEncontradoException::new);
        entity.setNome(tipoUsuario.getNome());
        TipoUsuarioJpaEntity updated = tipoUsuarioRepository.save(entity);
        return TipoUsuario.createExistente(updated.getId(), updated.getNome());
    }

    @Override
    public Optional<TipoUsuario> buscarPorId(Long id) {
        return tipoUsuarioRepository.findById(id)
                .map(e -> TipoUsuario.createExistente(e.getId(), e.getNome()));
    }

    @Override
    public Optional<TipoUsuario> buscarPorNome(String nome) {
        return tipoUsuarioRepository.findByNome(nome.trim().toUpperCase())
                .map(e -> TipoUsuario.createExistente(e.getId(), e.getNome()));
    }

    @Override
    public List<TipoUsuario> listarTodos() {
        return tipoUsuarioRepository.findAll().stream()
                .map(e -> TipoUsuario.createExistente(e.getId(), e.getNome()))
                .toList();
    }

    @Override
    public boolean existeUsuarioAssociado(Long tipoUsuarioId) {
        return usuarioRepository.existsByTipoUsuario_Id(tipoUsuarioId);
    }

    @Override
    public void excluir(Long id) {
        tipoUsuarioRepository.deleteById(id);
    }
}
