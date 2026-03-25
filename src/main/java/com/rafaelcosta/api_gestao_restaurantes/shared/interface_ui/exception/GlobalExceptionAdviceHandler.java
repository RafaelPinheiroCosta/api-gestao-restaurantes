package com.rafaelcosta.api_gestao_restaurantes.shared.interface_ui.exception;

import com.rafaelcosta.api_gestao_restaurantes.auth.exception.CredenciaisInvalidasException;
import com.rafaelcosta.api_gestao_restaurantes.shared.domain.exception.ConflitoDeNegocioException;
import com.rafaelcosta.api_gestao_restaurantes.shared.domain.exception.NaoAutenticadoException;
import com.rafaelcosta.api_gestao_restaurantes.shared.domain.exception.OperacaoNaoPermitidaException;
import com.rafaelcosta.api_gestao_restaurantes.shared.domain.exception.RecursoNaoEncontradoException;
import com.rafaelcosta.api_gestao_restaurantes.usuario.exception.SenhaAtualInvalidaException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.ConstraintViolationException;
import org.springframework.core.convert.ConversionFailedException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.util.LinkedHashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionAdviceHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ProblemDetail handleMethodArgumentNotValid(MethodArgumentNotValidException ex, HttpServletRequest request) {
        Map<String, String> errors = new LinkedHashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(
                error -> errors.put(error.getField(), error.getDefaultMessage())
        );
        return ProblemDetailsUtils.buildValidationProblem(
                "Um ou mais campos são inválidos",
                request.getRequestURI(),
                errors
        );
    }

    @ExceptionHandler(ConstraintViolationException.class)
    public ProblemDetail handleConstraintViolation(ConstraintViolationException ex, HttpServletRequest request) {
        Map<String, String> errors = new LinkedHashMap<>();
        ex.getConstraintViolations().forEach(v -> errors.put(v.getPropertyPath().toString(), v.getMessage()));
        return ProblemDetailsUtils.buildValidationProblem(
                "Um ou mais parâmetros são inválidos",
                request.getRequestURI(),
                errors
        );
    }

    @ExceptionHandler({
            MethodArgumentTypeMismatchException.class,
            ConversionFailedException.class,
            IllegalArgumentException.class,
            SenhaAtualInvalidaException.class
    })
    public ProblemDetail handleBadRequest(Exception ex, HttpServletRequest request) {
        String title = ex instanceof MethodArgumentTypeMismatchException
                ? "Parâmetro inválido"
                : "Regra de validação violada";
        String detail = ex instanceof MethodArgumentTypeMismatchException
                ? "Um ou mais parâmetros possuem tipo inválido"
                : ex.getMessage();

        return ProblemDetailsUtils.buildProblem(
                HttpStatus.BAD_REQUEST,
                title,
                detail,
                request.getRequestURI()
        );
    }

    @ExceptionHandler({
            NaoAutenticadoException.class,
            BadCredentialsException.class,
            CredenciaisInvalidasException.class
    })
    public ProblemDetail handleUnauthorized(Exception ex, HttpServletRequest request) {
        String title = ex instanceof CredenciaisInvalidasException || ex instanceof BadCredentialsException
                ? "Credenciais inválidas"
                : "Não autenticado";
        return ProblemDetailsUtils.buildProblem(
                HttpStatus.UNAUTHORIZED,
                title,
                ex.getMessage(),
                request.getRequestURI()
        );
    }

    @ExceptionHandler({OperacaoNaoPermitidaException.class, AccessDeniedException.class})
    public ProblemDetail handleForbidden(Exception ex, HttpServletRequest request) {
        return ProblemDetailsUtils.buildProblem(
                HttpStatus.FORBIDDEN,
                "Acesso negado",
                ex.getMessage(),
                request.getRequestURI()
        );
    }

    @ExceptionHandler(RecursoNaoEncontradoException.class)
    public ProblemDetail handleNotFound(RecursoNaoEncontradoException ex, HttpServletRequest request) {
        return ProblemDetailsUtils.buildProblem(
                HttpStatus.NOT_FOUND,
                "Recurso não encontrado",
                ex.getMessage(),
                request.getRequestURI()
        );
    }

    @ExceptionHandler(ConflitoDeNegocioException.class)
    public ProblemDetail handleConflict(ConflitoDeNegocioException ex, HttpServletRequest request) {
        return ProblemDetailsUtils.buildProblem(
                HttpStatus.CONFLICT,
                "Conflito de negócio",
                ex.getMessage(),
                request.getRequestURI()
        );
    }

    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    public ProblemDetail handleMethodNotAllowed(HttpRequestMethodNotSupportedException ex, HttpServletRequest request) {
        return ProblemDetailsUtils.buildProblem(
                HttpStatus.METHOD_NOT_ALLOWED,
                "Método não permitido",
                ex.getMessage(),
                request.getRequestURI()
        );
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ProblemDetail handleDataIntegrity(DataIntegrityViolationException ex, HttpServletRequest request) {
        return ProblemDetailsUtils.buildProblem(
                HttpStatus.CONFLICT,
                "Violação de integridade",
                "A operação viola uma restrição de integridade do banco de dados.",
                request.getRequestURI()
        );
    }

    @ExceptionHandler(Exception.class)
    public ProblemDetail handleUnexpected(Exception ex, HttpServletRequest request, HttpServletResponse response) {
        // Se a resposta já foi comitada, não tente escrever novamente
        if (response.isCommitted()) {
            return null;
        }
        return ProblemDetailsUtils.buildProblem(
                HttpStatus.INTERNAL_SERVER_ERROR,
                "Erro interno do servidor",
                "Ocorreu um erro inesperado ao processar a requisição.",
                request.getRequestURI()
        );
    }
}
