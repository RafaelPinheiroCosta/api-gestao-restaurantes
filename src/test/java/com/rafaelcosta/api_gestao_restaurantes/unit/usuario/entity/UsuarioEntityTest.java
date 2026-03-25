package com.rafaelcosta.api_gestao_restaurantes.unit.usuario.entity;

import com.rafaelcosta.api_gestao_restaurantes.shared.domain.valueobject.Endereco;
import com.rafaelcosta.api_gestao_restaurantes.usuario.entity.StatusCadastro;
import com.rafaelcosta.api_gestao_restaurantes.usuario.entity.Usuario;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class UsuarioEntityTest {

    private Endereco endereco() {
        return Endereco.create("Rua A", "1", null, "Centro", "São Paulo", "SP", "01000-000");
    }

    @Test
    @DisplayName("Deve criar usuário novo com status pendente")
    void deveCriarUsuarioNovoComStatusPendente() {
        Usuario usuario = Usuario.createNovo(" João ", "JOAO@EMAIL.COM", " joao ", "hash", 1L, "cliente", endereco());

        assertAll(
                () -> assertEquals("João", usuario.getNome()),
                () -> assertEquals("joao@email.com", usuario.getEmail()),
                () -> assertEquals("joao", usuario.getLogin()),
                () -> assertEquals("hash", usuario.getSenhaHash()),
                () -> assertEquals(1L, usuario.getTipoUsuarioId()),
                () -> assertEquals("CLIENTE", usuario.getPerfilTipo()),
                () -> assertEquals(StatusCadastro.PENDENTE, usuario.getStatusCadastro()),
                () -> assertNotNull(usuario.getCriadoEm()),
                () -> assertNotNull(usuario.getAtualizadoEm()),
                () -> assertEquals("Rua A", usuario.getEndereco().getRua())
        );
    }

    @Test
    @DisplayName("Deve criar usuário existente")
    void deveCriarUsuarioExistente() {
        UUID id = UUID.randomUUID();
        LocalDateTime criado = LocalDateTime.now().minusDays(1);
        LocalDateTime atualizado = LocalDateTime.now();

        Usuario usuario = Usuario.createExistente(id, "João", "joao@email.com", "joao", "hash", 1L,
                "CLIENTE", StatusCadastro.ATIVO, criado, atualizado, endereco());

        assertAll(
                () -> assertEquals(id, usuario.getId()),
                () -> assertEquals(StatusCadastro.ATIVO, usuario.getStatusCadastro()),
                () -> assertEquals(criado, usuario.getCriadoEm()),
                () -> assertEquals(atualizado, usuario.getAtualizadoEm())
        );
    }

    @Test
    @DisplayName("Deve lançar erro ao criar usuário existente sem id")
    void deveLancarErroAoCriarUsuarioExistenteSemId() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> Usuario.createExistente(null, "João", "joao@email.com", "joao", "hash", 1L,
                        "CLIENTE", StatusCadastro.ATIVO, LocalDateTime.now(), LocalDateTime.now(), endereco()));

        assertEquals("Id do usuário é obrigatório", ex.getMessage());
    }

    @Test
    @DisplayName("Deve alterar dados do usuário")
    void deveAlterarDadosDoUsuario() {
        Usuario usuario = Usuario.createNovo("João", "joao@email.com", "joao", "hash", 1L, "CLIENTE", endereco());
        LocalDateTime atualizadoAntes = usuario.getAtualizadoEm();

        usuario.alterarDados("Maria", "maria@email.com", "maria", 2L, "DONO_RESTAURANTE", null);

        assertAll(
                () -> assertEquals("Maria", usuario.getNome()),
                () -> assertEquals("maria@email.com", usuario.getEmail()),
                () -> assertEquals("maria", usuario.getLogin()),
                () -> assertEquals(2L, usuario.getTipoUsuarioId()),
                () -> assertEquals("DONO_RESTAURANTE", usuario.getPerfilTipo()),
                () -> assertNull(usuario.getEndereco()),
                () -> assertTrue(usuario.getAtualizadoEm().isAfter(atualizadoAntes) || usuario.getAtualizadoEm().isEqual(atualizadoAntes))
        );
    }

    @Test
    @DisplayName("Deve alterar senha hash")
    void deveAlterarSenhaHash() {
        Usuario usuario = Usuario.createNovo("João", "joao@email.com", "joao", "hash", 1L, "CLIENTE", endereco());

        usuario.alterarSenhaHash("novo-hash");

        assertEquals("novo-hash", usuario.getSenhaHash());
    }

    @Test
    @DisplayName("Deve definir endereço")
    void deveDefinirEndereco() {
        Usuario usuario = Usuario.createNovo("João", "joao@email.com", "joao", "hash", 1L, "CLIENTE", null);
        Endereco novo = Endereco.create("Rua B", "2", null, "Centro", "São Paulo", "SP", "02000-000");

        usuario.definirEndereco(novo);

        assertEquals("Rua B", usuario.getEndereco().getRua());
    }

    @Test
    @DisplayName("Deve lançar erro quando email for inválido")
    void deveLancarErroQuandoEmailForInvalido() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> Usuario.createNovo("João", "email-invalido", "joao", "hash", 1L, "CLIENTE", endereco()));

        assertEquals("Email inválido", ex.getMessage());
    }

    @Test
    @DisplayName("Deve lançar erro quando nome for inválido")
    void deveLancarErroQuandoNomeForInvalido() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> Usuario.createNovo(" ", "joao@email.com", "joao", "hash", 1L, "CLIENTE", endereco()));

        assertEquals("Nome é obrigatório", ex.getMessage());
    }

    @Test
    @DisplayName("Deve lançar erro quando login for inválido")
    void deveLancarErroQuandoLoginForInvalido() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> Usuario.createNovo("João", "joao@email.com", " ", "hash", 1L, "CLIENTE", endereco()));

        assertEquals("Login é obrigatório", ex.getMessage());
    }

    @Test
    @DisplayName("Deve lançar erro quando senha hash for inválida")
    void deveLancarErroQuandoSenhaHashForInvalida() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> Usuario.createNovo("João", "joao@email.com", "joao", " ", 1L, "CLIENTE", endereco()));

        assertEquals("Senha hash é obrigatória", ex.getMessage());
    }

    @Test
    @DisplayName("Deve lançar erro quando tipo de usuário for nulo")
    void deveLancarErroQuandoTipoDeUsuarioForNulo() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> Usuario.createNovo("João", "joao@email.com", "joao", "hash", null, "CLIENTE", endereco()));

        assertEquals("Tipo de usuário é obrigatório", ex.getMessage());
    }

    @Test
    @DisplayName("Deve permitir perfil tipo nulo quando tipo usuário existir")
    void devePermitirPerfilTipoNuloQuandoTipoUsuarioExistir() {
        Usuario usuario = Usuario.createNovo("João", "joao@email.com", "joao", "hash", 1L, " ", endereco());

        assertNull(usuario.getPerfilTipo());
    }
}
