package com.rafaelcosta.api_gestao_restaurantes.unit.tipo_usuario.entity;

import com.rafaelcosta.api_gestao_restaurantes.tipo_usuario.entity.TipoUsuario;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TipoUsuarioEntityTest {

    @Test
    @DisplayName("Deve criar tipo de usuário novo em maiúsculo")
    void deveCriarTipoDeUsuarioNovoEmMaiusculo() {
        TipoUsuario tipoUsuario = TipoUsuario.createNovo(" cliente ");

        assertEquals("CLIENTE", tipoUsuario.getNome());
    }

    @Test
    @DisplayName("Deve criar tipo de usuário existente")
    void deveCriarTipoDeUsuarioExistente() {
        TipoUsuario tipoUsuario = TipoUsuario.createExistente(1L, "cliente");

        assertAll(
                () -> assertEquals(1L, tipoUsuario.getId()),
                () -> assertEquals("CLIENTE", tipoUsuario.getNome())
        );
    }

    @Test
    @DisplayName("Deve lançar erro ao criar tipo existente sem id")
    void deveLancarErroAoCriarTipoExistenteSemId() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> TipoUsuario.createExistente(null, "cliente"));

        assertEquals("Id do tipo de usuário é obrigatório", ex.getMessage());
    }

    @Test
    @DisplayName("Deve alterar nome do tipo")
    void deveAlterarNomeDoTipo() {
        TipoUsuario tipoUsuario = TipoUsuario.createNovo("cliente");

        tipoUsuario.alterarNome("dono_restaurante");

        assertEquals("DONO_RESTAURANTE", tipoUsuario.getNome());
    }

    @Test
    @DisplayName("Deve lançar erro quando nome do tipo for inválido")
    void deveLancarErroQuandoNomeDoTipoForInvalido() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> TipoUsuario.createNovo(" "));

        assertEquals("Nome do tipo é obrigatório", ex.getMessage());
    }
}
