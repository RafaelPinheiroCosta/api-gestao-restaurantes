package com.rafaelcosta.api_gestao_restaurantes.unit.support;

import com.rafaelcosta.api_gestao_restaurantes.auth.entity.AuthUser;
import com.rafaelcosta.api_gestao_restaurantes.auth.usecase.dto.AuthenticatedUserOutput;
import com.rafaelcosta.api_gestao_restaurantes.item_cardapio.entity.ItemCardapio;
import com.rafaelcosta.api_gestao_restaurantes.restaurante.entity.Restaurante;
import com.rafaelcosta.api_gestao_restaurantes.shared.domain.valueobject.Endereco;
import com.rafaelcosta.api_gestao_restaurantes.tipo_usuario.entity.TipoUsuario;
import com.rafaelcosta.api_gestao_restaurantes.usuario.entity.StatusCadastro;
import com.rafaelcosta.api_gestao_restaurantes.usuario.entity.Usuario;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public final class TestDataFactory {

    private TestDataFactory() {}

    public static UUID usuarioId() { return UUID.fromString("11111111-1111-1111-1111-111111111111"); }
    public static UUID outroUsuarioId() { return UUID.fromString("22222222-2222-2222-2222-222222222222"); }

    public static Endereco endereco() {
        return Endereco.create("Rua A", "100", "Apto 12", "Centro", "São Paulo", "SP", "01010-000");
    }

    public static Usuario usuarioCliente() {
        return Usuario.createExistente(
                usuarioId(), "João da Silva", "joao@email.com", "joao", "hash-atual", 1L, "CLIENTE",
                StatusCadastro.PENDENTE, LocalDateTime.now().minusDays(1), LocalDateTime.now().minusHours(1), endereco()
        );
    }

    public static Usuario usuarioDono() {
        return Usuario.createExistente(
                usuarioId(), "Dono Restaurante", "dono@email.com", "dono", "hash-atual", 2L, "DONO_RESTAURANTE",
                StatusCadastro.PENDENTE, LocalDateTime.now().minusDays(1), LocalDateTime.now().minusHours(1), endereco()
        );
    }

    public static Usuario outroUsuarioCliente() {
        return Usuario.createExistente(
                outroUsuarioId(), "Maria", "maria@email.com", "maria", "hash-maria", 1L, "CLIENTE",
                StatusCadastro.PENDENTE, LocalDateTime.now().minusDays(1), LocalDateTime.now().minusHours(1), endereco()
        );
    }

    public static AuthUser authUserCliente() { return AuthUser.create(usuarioId(), 1L, "joao", "hash-atual", "CLIENTE"); }
    public static AuthUser authUserDono() { return AuthUser.create(usuarioId(), 2L, "dono", "hash-atual", "DONO_RESTAURANTE"); }

    public static AuthenticatedUserOutput authenticatedCliente() { return new AuthenticatedUserOutput(usuarioId(), 1L, "joao", "CLIENTE", "ROLE_CLIENTE"); }
    public static AuthenticatedUserOutput authenticatedDono() { return new AuthenticatedUserOutput(usuarioId(), 2L, "dono", "DONO_RESTAURANTE", "ROLE_DONO_RESTAURANTE"); }
    public static AuthenticatedUserOutput authenticatedOutroCliente() { return new AuthenticatedUserOutput(outroUsuarioId(), 1L, "maria", "CLIENTE", "ROLE_CLIENTE"); }

    public static TipoUsuario tipoUsuarioCliente() { return TipoUsuario.createExistente(1L, "CLIENTE"); }
    public static TipoUsuario tipoUsuarioDono() { return TipoUsuario.createExistente(2L, "DONO_RESTAURANTE"); }

    public static Restaurante restaurante() {
        return Restaurante.createExistente(10L, "Restaurante Sabor", endereco(), "Brasileira", "08:00-22:00", usuarioId(), LocalDateTime.now().minusDays(2), LocalDateTime.now().minusHours(2));
    }

    public static ItemCardapio itemCardapio() {
        return ItemCardapio.createExistente(20L, 10L, "Prato Feito", "Arroz, feijão e bife", new BigDecimal("25.00"), false, "/imagens/pf.png", LocalDateTime.now().minusDays(1), LocalDateTime.now().minusHours(1));
    }
}
