package com.rafaelcosta.api_gestao_restaurantes.infrastructure.persistence.restaurante;

import com.rafaelcosta.api_gestao_restaurantes.infrastructure.persistence.usuario.UsuarioJpaEntity;
import com.rafaelcosta.api_gestao_restaurantes.restaurante.entity.Restaurante;
import com.rafaelcosta.api_gestao_restaurantes.shared.domain.valueobject.Endereco;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class RestaurantePersistenceMapper {

    public RestauranteJpaEntity toJpaEntity(Restaurante restaurante, UsuarioJpaEntity donoEntity) {
        RestauranteJpaEntity entity = new RestauranteJpaEntity();

        entity.setId(restaurante.getId());
        entity.setNome(restaurante.getNome());
        entity.setTipoCozinha(restaurante.getTipoCozinha());
        entity.setHorarioFuncionamento(restaurante.getHorarioFuncionamento());
        entity.setDono(donoEntity);
        entity.setCriadoEm(restaurante.getCriadoEm() != null ? restaurante.getCriadoEm() : LocalDateTime.now());
        entity.setAtualizadoEm(restaurante.getAtualizadoEm() != null ? restaurante.getAtualizadoEm() : LocalDateTime.now());

        if (restaurante.getEndereco() != null) {
            RestauranteEnderecoJpaEntity enderecoEntity = new RestauranteEnderecoJpaEntity();
            enderecoEntity.setRua(restaurante.getEndereco().getRua());
            enderecoEntity.setNumero(restaurante.getEndereco().getNumero());
            enderecoEntity.setComplemento(restaurante.getEndereco().getComplemento());
            enderecoEntity.setBairro(restaurante.getEndereco().getBairro());
            enderecoEntity.setCidade(restaurante.getEndereco().getCidade());
            enderecoEntity.setEstado(restaurante.getEndereco().getEstado());
            enderecoEntity.setCep(restaurante.getEndereco().getCep());

            enderecoEntity.setRestaurante(entity);
            entity.setEndereco(enderecoEntity);
        }

        return entity;
    }

    public void updateJpaEntity(
            Restaurante restaurante,
            RestauranteJpaEntity entity,
            UsuarioJpaEntity donoEntity
    ) {
        entity.setNome(restaurante.getNome());
        entity.setTipoCozinha(restaurante.getTipoCozinha());
        entity.setHorarioFuncionamento(restaurante.getHorarioFuncionamento());
        entity.setDono(donoEntity);

        if (entity.getCriadoEm() == null) {
            entity.setCriadoEm(
                    restaurante.getCriadoEm() != null
                            ? restaurante.getCriadoEm()
                            : LocalDateTime.now()
            );
        }

        entity.setAtualizadoEm(
                restaurante.getAtualizadoEm() != null
                        ? restaurante.getAtualizadoEm()
                        : LocalDateTime.now()
        );

        if (restaurante.getEndereco() != null) {
            RestauranteEnderecoJpaEntity enderecoEntity = entity.getEndereco();

            if (enderecoEntity == null) {
                enderecoEntity = new RestauranteEnderecoJpaEntity();
                enderecoEntity.setRestaurante(entity);
                entity.setEndereco(enderecoEntity);
            }

            enderecoEntity.setRua(restaurante.getEndereco().getRua());
            enderecoEntity.setNumero(restaurante.getEndereco().getNumero());
            enderecoEntity.setComplemento(restaurante.getEndereco().getComplemento());
            enderecoEntity.setBairro(restaurante.getEndereco().getBairro());
            enderecoEntity.setCidade(restaurante.getEndereco().getCidade());
            enderecoEntity.setEstado(restaurante.getEndereco().getEstado());
            enderecoEntity.setCep(restaurante.getEndereco().getCep());
        }
    }

    public Restaurante toDomain(RestauranteJpaEntity entity) {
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

        return Restaurante.createExistente(
                entity.getId(),
                entity.getNome(),
                endereco,
                entity.getTipoCozinha(),
                entity.getHorarioFuncionamento(),
                entity.getDono().getId(),
                entity.getCriadoEm(),
                entity.getAtualizadoEm()
        );
    }
}