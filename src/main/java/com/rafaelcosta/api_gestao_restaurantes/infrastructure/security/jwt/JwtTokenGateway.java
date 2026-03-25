package com.rafaelcosta.api_gestao_restaurantes.infrastructure.security.jwt;

import com.rafaelcosta.api_gestao_restaurantes.auth.entity.AuthUser;
import com.rafaelcosta.api_gestao_restaurantes.auth.gateway.ITokenGateway;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Date;

@Component
public class JwtTokenGateway implements ITokenGateway {

    private final JwtProperties jwtProperties;
    private final SecretKey key;

    public JwtTokenGateway(JwtProperties jwtProperties) {
        this.jwtProperties = jwtProperties;
        this.key = Keys.hmacShaKeyFor(jwtProperties.secret().getBytes(StandardCharsets.UTF_8));
    }

    @Override
    public String gerarToken(AuthUser user) {
        Instant now = Instant.now();
        Instant expiration = now.plus(jwtProperties.expirationMinutes(), ChronoUnit.MINUTES);

        return Jwts.builder()
                .setSubject(user.getLogin())
                .claim("userId", user.getId().toString())
                .claim("tipoUsuarioId", user.getTipoUsuarioId())
                .claim("perfilTipo", user.getPerfilTipo())
                .claim("role", user.getRole().name())
                .setIssuedAt(Date.from(now))
                .setExpiration(Date.from(expiration))
                .signWith(key)
                .compact();
    }

    @Override
    public String extrairLogin(String token) {
        return extrairClaims(token).getSubject();
    }

    @Override
    public boolean tokenValido(String token, String loginEsperado) {
        String loginToken = extrairLogin(token);
        boolean expirado = extrairClaims(token).getExpiration().before(new Date());
        return loginEsperado.equals(loginToken) && !expirado;
    }

    private Claims extrairClaims(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token)
                .getBody();
    }
}
