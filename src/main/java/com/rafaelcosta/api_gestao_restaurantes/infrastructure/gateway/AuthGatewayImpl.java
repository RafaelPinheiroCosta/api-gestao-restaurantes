package com.rafaelcosta.api_gestao_restaurantes.infrastructure.gateway;

import com.rafaelcosta.api_gestao_restaurantes.auth.entity.AuthUser;
import com.rafaelcosta.api_gestao_restaurantes.auth.gateway.IAuthGateway;
import com.rafaelcosta.api_gestao_restaurantes.infrastructure.persistence.usuario.SpringDataUsuarioRepository;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class AuthGatewayImpl implements IAuthGateway {

    private final SpringDataUsuarioRepository repository;

    public AuthGatewayImpl(SpringDataUsuarioRepository repository) {
        this.repository = repository;
    }

    @Override
    public Optional<AuthUser> buscarPorLogin(String login) {
        return repository.findByLogin(login)
                .map(entity -> {
                    String perfilTipo = entity.getTipoUsuario() != null
                            ? entity.getTipoUsuario().getNome()
                            : null;
                    Long tipoUsuarioId = entity.getTipoUsuario() != null
                            ? entity.getTipoUsuario().getId()
                            : null;

                    return AuthUser.create(
                            entity.getId(),
                            tipoUsuarioId,
                            entity.getLogin(),
                            entity.getSenhaHash(),
                            perfilTipo
                    );
                });
    }
}
