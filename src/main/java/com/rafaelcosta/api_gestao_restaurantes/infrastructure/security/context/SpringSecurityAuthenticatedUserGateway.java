package com.rafaelcosta.api_gestao_restaurantes.infrastructure.security.context;

import com.rafaelcosta.api_gestao_restaurantes.auth.gateway.IAuthenticatedUserGateway;
import com.rafaelcosta.api_gestao_restaurantes.auth.usecase.dto.AuthenticatedUserOutput;
import com.rafaelcosta.api_gestao_restaurantes.infrastructure.security.principal.AuthUserPrincipal;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class SpringSecurityAuthenticatedUserGateway implements IAuthenticatedUserGateway {

    @Override
    public Optional<AuthenticatedUserOutput> obterUsuarioAutenticado() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        if (authentication == null) {
            return Optional.empty();
        }

        if (!(authentication.getPrincipal() instanceof AuthUserPrincipal principal)) {
            return Optional.empty();
        }

        return Optional.of(new AuthenticatedUserOutput(
                principal.getUserId(),
                principal.getTipoUsuarioId(),
                principal.getUsername(),
                principal.getPerfilTipo(),
                principal.getRole()
        ));
    }
}
