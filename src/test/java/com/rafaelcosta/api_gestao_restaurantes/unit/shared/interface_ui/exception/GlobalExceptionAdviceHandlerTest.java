package com.rafaelcosta.api_gestao_restaurantes.unit.shared.interface_ui.exception;

import com.rafaelcosta.api_gestao_restaurantes.auth.exception.CredenciaisInvalidasException;
import com.rafaelcosta.api_gestao_restaurantes.shared.domain.exception.ConflitoDeNegocioException;
import com.rafaelcosta.api_gestao_restaurantes.shared.domain.exception.NaoAutenticadoException;
import com.rafaelcosta.api_gestao_restaurantes.shared.domain.exception.OperacaoNaoPermitidaException;
import com.rafaelcosta.api_gestao_restaurantes.shared.domain.exception.RecursoNaoEncontradoException;
import com.rafaelcosta.api_gestao_restaurantes.shared.interface_ui.exception.GlobalExceptionAdviceHandler;
import com.rafaelcosta.api_gestao_restaurantes.usuario.exception.SenhaAtualInvalidaException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import jakarta.validation.Path;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.TypeMismatchException;
import org.springframework.core.MethodParameter;
import org.springframework.core.convert.ConversionFailedException;
import org.springframework.core.convert.TypeDescriptor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.ProblemDetail;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.validation.BeanPropertyBindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.lang.reflect.Method;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class GlobalExceptionAdviceHandlerTest {

    private final GlobalExceptionAdviceHandler handler = new GlobalExceptionAdviceHandler();

    private HttpServletRequest request(String uri) {
        HttpServletRequest request = mock(HttpServletRequest.class);
        when(request.getRequestURI()).thenReturn(uri);
        return request;
    }

    static class DummyController {
        public void method(String nome) { }
    }

    @Test
    @DisplayName("Deve tratar erro de validação de corpo")
    void deveTratarErroDeValidacaoDeCorpo() throws Exception {
        Object target = new Object();
        BeanPropertyBindingResult bindingResult = new BeanPropertyBindingResult(target, "target");
        bindingResult.addError(new FieldError("target", "nome", "Nome é obrigatório"));
        Method method = DummyController.class.getDeclaredMethod("method", String.class);
        MethodParameter parameter = new MethodParameter(method, 0);
        MethodArgumentNotValidException ex = new MethodArgumentNotValidException(parameter, bindingResult);

        ProblemDetail problem = handler.handleMethodArgumentNotValid(ex, request("/api/v1/usuarios"));

        assertAll(
                () -> assertEquals(400, problem.getStatus()),
                () -> assertEquals("Erro de validação", problem.getTitle()),
                () -> assertEquals("Um ou mais campos são inválidos", problem.getDetail()),
                () -> assertTrue(problem.getProperties().containsKey("errors"))
        );
    }

    @Test
    @DisplayName("Deve tratar constraint violation")
    void deveTratarConstraintViolation() {
        ConstraintViolation<Object> violation = Mockito.mock(ConstraintViolation.class);
        Path path = mock(Path.class);
        when(path.toString()).thenReturn("listar.id");
        when(violation.getPropertyPath()).thenReturn(path);
        when(violation.getMessage()).thenReturn("deve ser positivo");

        ConstraintViolationException ex = new ConstraintViolationException(Set.of(violation));

        ProblemDetail problem = handler.handleConstraintViolation(ex, request("/api/v1/usuarios"));

        assertAll(
                () -> assertEquals(400, problem.getStatus()),
                () -> assertEquals("Erro de validação", problem.getTitle()),
                () -> assertEquals("Um ou mais parâmetros são inválidos", problem.getDetail())
        );
    }

    @Test
    @DisplayName("Deve tratar parâmetro inválido com type mismatch")
    void deveTratarParametroInvalidoComTypeMismatch() {
        MethodArgumentTypeMismatchException ex = new MethodArgumentTypeMismatchException(
                "abc", Integer.class, "id", null, new TypeMismatchException("abc", Integer.class));

        ProblemDetail problem = handler.handleBadRequest(ex, request("/api/v1/usuarios/abc"));

        assertAll(
                () -> assertEquals(400, problem.getStatus()),
                () -> assertEquals("Parâmetro inválido", problem.getTitle()),
                () -> assertEquals("Um ou mais parâmetros possuem tipo inválido", problem.getDetail())
        );
    }

    @Test
    @DisplayName("Deve tratar conversão inválida como bad request")
    void deveTratarConversaoInvalidaComoBadRequest() {
        ConversionFailedException ex = new ConversionFailedException(
                TypeDescriptor.valueOf(String.class),
                TypeDescriptor.valueOf(Integer.class),
                "abc",
                new IllegalArgumentException("erro"));

        ProblemDetail problem = handler.handleBadRequest(ex, request("/api/v1/usuarios/abc"));

        assertEquals("Regra de validação violada", problem.getTitle());
    }

    @Test
    @DisplayName("Deve tratar senha atual inválida como bad request")
    void deveTratarSenhaAtualInvalidaComoBadRequest() {
        ProblemDetail problem = handler.handleBadRequest(new SenhaAtualInvalidaException(), request("/api/v1/usuarios/1/senha"));

        assertAll(
                () -> assertEquals(400, problem.getStatus()),
                () -> assertEquals("Regra de validação violada", problem.getTitle()),
                () -> assertEquals("Senha atual inválida", problem.getDetail())
        );
    }

    @Test
    @DisplayName("Deve tratar credenciais inválidas como unauthorized")
    void deveTratarCredenciaisInvalidasComoUnauthorized() {
        ProblemDetail problem = handler.handleUnauthorized(new CredenciaisInvalidasException(), request("/api/v1/auth/login"));

        assertAll(
                () -> assertEquals(401, problem.getStatus()),
                () -> assertEquals("Credenciais inválidas", problem.getTitle()),
                () -> assertEquals("Credenciais inválidas", problem.getDetail())
        );
    }

    @Test
    @DisplayName("Deve tratar bad credentials como unauthorized")
    void deveTratarBadCredentialsComoUnauthorized() {
        ProblemDetail problem = handler.handleUnauthorized(new BadCredentialsException("falhou"), request("/api/v1/auth/login"));

        assertAll(
                () -> assertEquals(401, problem.getStatus()),
                () -> assertEquals("Credenciais inválidas", problem.getTitle()),
                () -> assertEquals("falhou", problem.getDetail())
        );
    }

    @Test
    @DisplayName("Deve tratar usuário não autenticado como unauthorized")
    void deveTratarUsuarioNaoAutenticadoComoUnauthorized() {
        ProblemDetail problem = handler.handleUnauthorized(new NaoAutenticadoException("Usuário não autenticado"), request("/api/v1/auth/me"));

        assertAll(
                () -> assertEquals(401, problem.getStatus()),
                () -> assertEquals("Não autenticado", problem.getTitle()),
                () -> assertEquals("Usuário não autenticado", problem.getDetail())
        );
    }

    @Test
    @DisplayName("Deve tratar operação não permitida como forbidden")
    void deveTratarOperacaoNaoPermitidaComoForbidden() {
        ProblemDetail problem = handler.handleForbidden(new OperacaoNaoPermitidaException("Negado"), request("/api/v1/usuarios"));

        assertAll(
                () -> assertEquals(403, problem.getStatus()),
                () -> assertEquals("Acesso negado", problem.getTitle()),
                () -> assertEquals("Negado", problem.getDetail())
        );
    }

    @Test
    @DisplayName("Deve tratar access denied como forbidden")
    void deveTratarAccessDeniedComoForbidden() {
        ProblemDetail problem = handler.handleForbidden(new AccessDeniedException("Sem permissão"), request("/api/v1/usuarios"));

        assertEquals(403, problem.getStatus());
    }

    @Test
    @DisplayName("Deve tratar recurso não encontrado")
    void deveTratarRecursoNaoEncontrado() {
        ProblemDetail problem = handler.handleNotFound(new RecursoNaoEncontradoException("Não encontrado"), request("/api/v1/usuarios/1"));

        assertAll(
                () -> assertEquals(404, problem.getStatus()),
                () -> assertEquals("Recurso não encontrado", problem.getTitle())
        );
    }

    @Test
    @DisplayName("Deve tratar conflito de negócio")
    void deveTratarConflitoDeNegocio() {
        ProblemDetail problem = handler.handleConflict(new ConflitoDeNegocioException("Conflito"), request("/api/v1/tipos-usuario"));

        assertAll(
                () -> assertEquals(409, problem.getStatus()),
                () -> assertEquals("Conflito de negócio", problem.getTitle())
        );
    }

    @Test
    @DisplayName("Deve tratar método não permitido")
    void deveTratarMetodoNaoPermitido() {
        HttpRequestMethodNotSupportedException ex = new HttpRequestMethodNotSupportedException("PATCH");

        ProblemDetail problem = handler.handleMethodNotAllowed(ex, request("/api/v1/auth/me"));

        assertAll(
                () -> assertEquals(405, problem.getStatus()),
                () -> assertEquals("Método não permitido", problem.getTitle())
        );
    }

    @Test
    @DisplayName("Deve tratar violação de integridade")
    void deveTratarViolacaoDeIntegridade() {
        ProblemDetail problem = handler.handleDataIntegrity(new DataIntegrityViolationException("violou"), request("/api/v1/usuarios"));

        assertAll(
                () -> assertEquals(409, problem.getStatus()),
                () -> assertEquals("Violação de integridade", problem.getTitle()),
                () -> assertEquals("A operação viola uma restrição de integridade do banco de dados.", problem.getDetail())
        );
    }

    @Test
    @DisplayName("Deve retornar null quando resposta já estiver comitada")
    void deveRetornarNullQuandoRespostaJaEstiverComitada() {
        HttpServletResponse response = mock(HttpServletResponse.class);
        when(response.isCommitted()).thenReturn(true);

        ProblemDetail problem = handler.handleUnexpected(new RuntimeException("erro"), request("/api/v1/usuarios"), response);

        assertNull(problem);
    }

    @Test
    @DisplayName("Deve tratar erro inesperado quando resposta não estiver comitada")
    void deveTratarErroInesperadoQuandoRespostaNaoEstiverComitada() {
        HttpServletResponse response = mock(HttpServletResponse.class);
        when(response.isCommitted()).thenReturn(false);

        ProblemDetail problem = handler.handleUnexpected(new RuntimeException("erro"), request("/api/v1/usuarios"), response);

        assertAll(
                () -> assertEquals(500, problem.getStatus()),
                () -> assertEquals("Erro interno do servidor", problem.getTitle()),
                () -> assertEquals("Ocorreu um erro inesperado ao processar a requisição.", problem.getDetail())
        );
    }
}
