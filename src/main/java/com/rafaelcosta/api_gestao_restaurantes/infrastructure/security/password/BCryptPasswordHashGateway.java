package com.rafaelcosta.api_gestao_restaurantes.infrastructure.security.password;

import com.rafaelcosta.api_gestao_restaurantes.infrastructure.gateway.IPasswordHashGateway;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class BCryptPasswordHashGateway implements IPasswordHashGateway {

    private final PasswordEncoder passwordEncoder;

    public BCryptPasswordHashGateway(PasswordEncoder passwordEncoder) {
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public String gerarHash(String senhaPura) {
        return passwordEncoder.encode(senhaPura);
    }

    @Override
    public boolean verificar(String senhaPura, String senhaHash) {
        return passwordEncoder.matches(senhaPura, senhaHash);
    }
}