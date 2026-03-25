package com.rafaelcosta.api_gestao_restaurantes.unit.restaurante.entity;

import com.rafaelcosta.api_gestao_restaurantes.restaurante.entity.Restaurante;
import com.rafaelcosta.api_gestao_restaurantes.shared.domain.valueobject.Endereco;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class RestauranteEntityTest {

    private Endereco endereco() {
        return Endereco.create("Rua A", "1", null, "Centro", "São Paulo", "SP", "01000-000");
    }

    @Test
    @DisplayName("Deve criar restaurante novo")
    void deveCriarRestauranteNovo() {
        UUID donoId = UUID.randomUUID();

        Restaurante restaurante = Restaurante.createNovo(" Cantina ", endereco(), " Italiana ", " 10:00 às 22:00 ", donoId);

        assertAll(
                () -> assertEquals("Cantina", restaurante.getNome()),
                () -> assertEquals("Italiana", restaurante.getTipoCozinha()),
                () -> assertEquals("10:00 às 22:00", restaurante.getHorarioFuncionamento()),
                () -> assertEquals(donoId, restaurante.getDonoId()),
                () -> assertNotNull(restaurante.getCriadoEm()),
                () -> assertNotNull(restaurante.getAtualizadoEm())
        );
    }

    @Test
    @DisplayName("Deve criar restaurante existente")
    void deveCriarRestauranteExistente() {
        Restaurante restaurante = Restaurante.createExistente(1L, "Cantina", endereco(), "Italiana",
                "10:00 às 22:00", UUID.randomUUID(), LocalDateTime.now().minusDays(1), LocalDateTime.now());

        assertEquals(1L, restaurante.getId());
    }

    @Test
    @DisplayName("Deve lançar erro ao criar restaurante existente sem id")
    void deveLancarErroAoCriarRestauranteExistenteSemId() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> Restaurante.createExistente(null, "Cantina", endereco(), "Italiana",
                        "10:00 às 22:00", UUID.randomUUID(), LocalDateTime.now(), LocalDateTime.now()));

        assertEquals("Id do restaurante é obrigatório", ex.getMessage());
    }

    @Test
    @DisplayName("Deve alterar dados do restaurante")
    void deveAlterarDadosDoRestaurante() {
        Restaurante restaurante = Restaurante.createNovo("Cantina", endereco(), "Italiana", "10:00 às 22:00", UUID.randomUUID());
        Endereco novoEndereco = Endereco.create("Rua B", "2", null, "Centro", "São Paulo", "SP", "02000-000");
        UUID novoDono = UUID.randomUUID();

        restaurante.alterarDados("Bistrô", novoEndereco, "Francesa", "12:00 às 23:00", novoDono);

        assertAll(
                () -> assertEquals("Bistrô", restaurante.getNome()),
                () -> assertEquals("Francesa", restaurante.getTipoCozinha()),
                () -> assertEquals("12:00 às 23:00", restaurante.getHorarioFuncionamento()),
                () -> assertEquals(novoDono, restaurante.getDonoId()),
                () -> assertEquals("Rua B", restaurante.getEndereco().getRua())
        );
    }

    @Test
    @DisplayName("Deve lançar erro quando nome for inválido")
    void deveLancarErroQuandoNomeForInvalido() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> Restaurante.createNovo(" ", endereco(), "Italiana", "10:00 às 22:00", UUID.randomUUID()));

        assertEquals("Nome do restaurante é obrigatório", ex.getMessage());
    }

    @Test
    @DisplayName("Deve lançar erro quando endereço for nulo")
    void deveLancarErroQuandoEnderecoForNulo() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> Restaurante.createNovo("Cantina", null, "Italiana", "10:00 às 22:00", UUID.randomUUID()));

        assertEquals("Endereço do restaurante é obrigatório", ex.getMessage());
    }

    @Test
    @DisplayName("Deve lançar erro quando tipo de cozinha for inválido")
    void deveLancarErroQuandoTipoDeCozinhaForInvalido() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> Restaurante.createNovo("Cantina", endereco(), " ", "10:00 às 22:00", UUID.randomUUID()));

        assertEquals("Tipo de cozinha é obrigatório", ex.getMessage());
    }

    @Test
    @DisplayName("Deve lançar erro quando horário de funcionamento for inválido")
    void deveLancarErroQuandoHorarioDeFuncionamentoForInvalido() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> Restaurante.createNovo("Cantina", endereco(), "Italiana", " ", UUID.randomUUID()));

        assertEquals("Horário de funcionamento é obrigatório", ex.getMessage());
    }

    @Test
    @DisplayName("Deve lançar erro quando dono for nulo")
    void deveLancarErroQuandoDonoForNulo() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> Restaurante.createNovo("Cantina", endereco(), "Italiana", "10:00 às 22:00", null));

        assertEquals("Dono do restaurante é obrigatório", ex.getMessage());
    }
}
