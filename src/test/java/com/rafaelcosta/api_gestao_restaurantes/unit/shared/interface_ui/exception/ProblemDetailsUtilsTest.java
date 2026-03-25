package com.rafaelcosta.api_gestao_restaurantes.unit.shared.interface_ui.exception;

import com.rafaelcosta.api_gestao_restaurantes.shared.interface_ui.exception.ProblemDetailsUtils;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class ProblemDetailsUtilsTest {

    @Test
    @DisplayName("Deve construir problem detail padrão")
    void deveConstruirProblemDetailPadrao() {
        ProblemDetail problem = ProblemDetailsUtils.buildProblem(HttpStatus.NOT_FOUND, "Recurso não encontrado",
                "Usuário não encontrado", "/api/v1/usuarios/1");

        assertAll(
                () -> assertEquals(404, problem.getStatus()),
                () -> assertEquals("Recurso não encontrado", problem.getTitle()),
                () -> assertEquals("Usuário não encontrado", problem.getDetail()),
                () -> assertEquals("/api/v1/usuarios/1", problem.getInstance().toString()),
                () -> assertNotNull(problem.getProperties().get("timestamp")),
                () -> assertEquals("api-gestao-restaurantes", problem.getProperties().get("application")),
                () -> assertEquals("/api/v1/usuarios/1", problem.getProperties().get("path"))
        );
    }

    @Test
    @DisplayName("Deve construir problem detail de validação")
    void deveConstruirProblemDetailDeValidacao() {
        Map<String, String> errors = Map.of("nome", "Nome é obrigatório");

        ProblemDetail problem = ProblemDetailsUtils.buildValidationProblem("Um ou mais campos são inválidos",
                "/api/v1/usuarios", errors);

        assertAll(
                () -> assertEquals(400, problem.getStatus()),
                () -> assertEquals("Erro de validação", problem.getTitle()),
                () -> assertEquals("Um ou mais campos são inválidos", problem.getDetail()),
                () -> assertEquals(errors, problem.getProperties().get("errors"))
        );
    }
}
