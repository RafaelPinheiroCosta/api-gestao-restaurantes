package com.rafaelcosta.api_gestao_restaurantes.shared.interface_ui.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;

import java.net.URI;
import java.time.LocalDateTime;
import java.util.Map;

public class ProblemDetailsUtils {

    private static final String APPLICATION_NAME = "api-gestao-restaurantes";

    private ProblemDetailsUtils() {
    }

    public static ProblemDetail buildProblem(
            HttpStatus status,
            String title,
            String detail,
            String path
    ) {
        ProblemDetail problem = ProblemDetail.forStatus(status);
        problem.setTitle(title);
        problem.setDetail(detail);
        problem.setInstance(URI.create(path));
        problem.setProperty("timestamp", LocalDateTime.now());
        problem.setProperty("application", APPLICATION_NAME);
        problem.setProperty("path", path);
        return problem;
    }

    public static ProblemDetail buildValidationProblem(
            String detail,
            String path,
            Map<String, String> errors
    ) {
        ProblemDetail problem = buildProblem(HttpStatus.BAD_REQUEST, "Erro de validação", detail, path);
        problem.setProperty("errors", errors);
        return problem;
    }
}
