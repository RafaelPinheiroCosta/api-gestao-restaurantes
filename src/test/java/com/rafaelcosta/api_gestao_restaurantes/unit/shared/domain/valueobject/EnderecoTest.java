package com.rafaelcosta.api_gestao_restaurantes.unit.shared.domain.valueobject;

import com.rafaelcosta.api_gestao_restaurantes.shared.domain.valueobject.Endereco;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EnderecoTest {

    @Test
    @DisplayName("Deve criar endereço com trim e estado em maiúsculo")
    void deveCriarEnderecoComTrimEEstadoEmMaiusculo() {
        Endereco endereco = Endereco.create(
                " Rua A ", " 123 ", " Apto 1 ", " Centro ", " São Paulo ", " sp ", " 01000-000 "
        );

        assertAll(
                () -> assertEquals("Rua A", endereco.getRua()),
                () -> assertEquals("123", endereco.getNumero()),
                () -> assertEquals("Apto 1", endereco.getComplemento()),
                () -> assertEquals("Centro", endereco.getBairro()),
                () -> assertEquals("São Paulo", endereco.getCidade()),
                () -> assertEquals("SP", endereco.getEstado()),
                () -> assertEquals("01000-000", endereco.getCep())
        );
    }

    @Test
    @DisplayName("Deve permitir complemento nulo")
    void devePermitirComplementoNulo() {
        Endereco endereco = Endereco.create("Rua A", "1", null, "Centro", "São Paulo", "SP", "01000-000");

        assertNull(endereco.getComplemento());
    }

    @Test
    @DisplayName("Deve lançar erro quando rua for inválida")
    void deveLancarErroQuandoRuaForInvalida() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> Endereco.create(" ", "1", null, "Centro", "São Paulo", "SP", "01000-000"));

        assertEquals("Rua é obrigatória", ex.getMessage());
    }

    @Test
    @DisplayName("Deve lançar erro quando número for inválido")
    void deveLancarErroQuandoNumeroForInvalido() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> Endereco.create("Rua A", " ", null, "Centro", "São Paulo", "SP", "01000-000"));

        assertEquals("Número é obrigatório", ex.getMessage());
    }

    @Test
    @DisplayName("Deve lançar erro quando bairro for inválido")
    void deveLancarErroQuandoBairroForInvalido() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> Endereco.create("Rua A", "1", null, " ", "São Paulo", "SP", "01000-000"));

        assertEquals("Bairro é obrigatório", ex.getMessage());
    }

    @Test
    @DisplayName("Deve lançar erro quando cidade for inválida")
    void deveLancarErroQuandoCidadeForInvalida() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> Endereco.create("Rua A", "1", null, "Centro", " ", "SP", "01000-000"));

        assertEquals("Cidade é obrigatória", ex.getMessage());
    }

    @Test
    @DisplayName("Deve lançar erro quando estado for inválido")
    void deveLancarErroQuandoEstadoForInvalido() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> Endereco.create("Rua A", "1", null, "Centro", "São Paulo", " ", "01000-000"));

        assertEquals("Estado é obrigatório", ex.getMessage());
    }

    @Test
    @DisplayName("Deve lançar erro quando estado não tiver dois caracteres")
    void deveLancarErroQuandoEstadoNaoTiverDoisCaracteres() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> Endereco.create("Rua A", "1", null, "Centro", "São Paulo", "Sao", "01000-000"));

        assertEquals("Estado deve ter 2 caracteres", ex.getMessage());
    }

    @Test
    @DisplayName("Deve lançar erro quando cep for inválido")
    void deveLancarErroQuandoCepForInvalido() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> Endereco.create("Rua A", "1", null, "Centro", "São Paulo", "SP", " "));

        assertEquals("CEP é obrigatório", ex.getMessage());
    }
}
