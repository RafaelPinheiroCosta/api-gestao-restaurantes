package com.rafaelcosta.api_gestao_restaurantes.infrastructure.persistence.usuario;

import com.rafaelcosta.api_gestao_restaurantes.infrastructure.persistence.tipo_usuario.TipoUsuarioJpaEntity;
import com.rafaelcosta.api_gestao_restaurantes.shared.domain.valueobject.Endereco;
import com.rafaelcosta.api_gestao_restaurantes.usuario.entity.Usuario;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class UsuarioPersistenceMapper {

    public UsuarioJpaEntity toJpaEntity(Usuario usuario, TipoUsuarioJpaEntity tipoUsuarioEntity) {
        UsuarioJpaEntity entity = new UsuarioJpaEntity();

        entity.setId(usuario.getId());
        entity.setNome(usuario.getNome());
        entity.setEmail(usuario.getEmail());
        entity.setLogin(usuario.getLogin());
        entity.setSenhaHash(usuario.getSenhaHash());
        entity.setTipoUsuario(tipoUsuarioEntity);
        entity.setStatusCadastro(usuario.getStatusCadastro());
        entity.setCriadoEm(usuario.getCriadoEm() != null ? usuario.getCriadoEm() : LocalDateTime.now());
        entity.setAtualizadoEm(usuario.getAtualizadoEm() != null ? usuario.getAtualizadoEm() : LocalDateTime.now());

        if (usuario.getEndereco() != null) {
            UsuarioEnderecoJpaEntity enderecoEntity = new UsuarioEnderecoJpaEntity();
            enderecoEntity.setRua(usuario.getEndereco().getRua());
            enderecoEntity.setNumero(usuario.getEndereco().getNumero());
            enderecoEntity.setComplemento(usuario.getEndereco().getComplemento());
            enderecoEntity.setBairro(usuario.getEndereco().getBairro());
            enderecoEntity.setCidade(usuario.getEndereco().getCidade());
            enderecoEntity.setEstado(usuario.getEndereco().getEstado());
            enderecoEntity.setCep(usuario.getEndereco().getCep());
            enderecoEntity.setUsuario(entity);

            entity.setEndereco(enderecoEntity);
        }

        return entity;
    }

    public void updateJpaEntity(Usuario usuario, UsuarioJpaEntity entity, TipoUsuarioJpaEntity tipoUsuarioEntity) {
        entity.setNome(usuario.getNome());
        entity.setEmail(usuario.getEmail());
        entity.setLogin(usuario.getLogin());
        entity.setSenhaHash(usuario.getSenhaHash());
        entity.setTipoUsuario(tipoUsuarioEntity);
        entity.setStatusCadastro(usuario.getStatusCadastro());
        entity.setCriadoEm(usuario.getCriadoEm() != null ? usuario.getCriadoEm() : entity.getCriadoEm());
        entity.setAtualizadoEm(usuario.getAtualizadoEm() != null ? usuario.getAtualizadoEm() : LocalDateTime.now());

        if (usuario.getEndereco() != null) {
            UsuarioEnderecoJpaEntity enderecoEntity = entity.getEndereco();
            if (enderecoEntity == null) {
                enderecoEntity = new UsuarioEnderecoJpaEntity();
                enderecoEntity.setUsuario(entity);
                entity.setEndereco(enderecoEntity);
            }
            enderecoEntity.setRua(usuario.getEndereco().getRua());
            enderecoEntity.setNumero(usuario.getEndereco().getNumero());
            enderecoEntity.setComplemento(usuario.getEndereco().getComplemento());
            enderecoEntity.setBairro(usuario.getEndereco().getBairro());
            enderecoEntity.setCidade(usuario.getEndereco().getCidade());
            enderecoEntity.setEstado(usuario.getEndereco().getEstado());
            enderecoEntity.setCep(usuario.getEndereco().getCep());
        }
    }

    public Usuario toDomain(UsuarioJpaEntity entity) {
        Endereco endereco = null;

        if (entity.getEndereco() != null) {
            endereco = Endereco.create(
                    entity.getEndereco().getRua(),
                    entity.getEndereco().getNumero(),
                    entity.getEndereco().getComplemento(),
                    entity.getEndereco().getBairro(),
                    entity.getEndereco().getCidade(),
                    entity.getEndereco().getEstado(),
                    entity.getEndereco().getCep()
            );
        }

        Long tipoUsuarioId = entity.getTipoUsuario() != null ? entity.getTipoUsuario().getId() : null;
        String perfilTipo = entity.getTipoUsuario() != null ? entity.getTipoUsuario().getNome() : null;

        return Usuario.createExistente(
                entity.getId(),
                entity.getNome(),
                entity.getEmail(),
                entity.getLogin(),
                entity.getSenhaHash(),
                tipoUsuarioId,
                perfilTipo,
                entity.getStatusCadastro(),
                entity.getCriadoEm(),
                entity.getAtualizadoEm(),
                endereco
        );
    }
}
