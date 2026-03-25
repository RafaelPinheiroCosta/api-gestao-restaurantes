package com.rafaelcosta.api_gestao_restaurantes.auth.rest;

import com.rafaelcosta.api_gestao_restaurantes.auth.controller.AuthController;
import com.rafaelcosta.api_gestao_restaurantes.auth.gateway.IAuthenticatedUserGateway;
import com.rafaelcosta.api_gestao_restaurantes.auth.gateway.IAuthGateway;
import com.rafaelcosta.api_gestao_restaurantes.auth.gateway.ITokenGateway;
import com.rafaelcosta.api_gestao_restaurantes.auth.rest.dto.request.LoginRequest;
import com.rafaelcosta.api_gestao_restaurantes.auth.rest.dto.response.AuthenticatedUserResponse;
import com.rafaelcosta.api_gestao_restaurantes.auth.rest.dto.response.LoginResponse;
import com.rafaelcosta.api_gestao_restaurantes.infrastructure.gateway.IPasswordHashGateway;
import com.rafaelcosta.api_gestao_restaurantes.shared.interface_ui.swagger.SwaggerExamples;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirements;
import jakarta.validation.Valid;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthRestController {
    private final IAuthGateway authGateway;
    private final IPasswordHashGateway passwordGateway;
    private final ITokenGateway tokenGateway;
    private final IAuthenticatedUserGateway authenticatedUserGateway;

    public AuthRestController(
            IAuthGateway authGateway,
            IPasswordHashGateway passwordGateway,
            ITokenGateway tokenGateway,
            IAuthenticatedUserGateway authenticatedUserGateway
    ) {
        this.authGateway = authGateway;
        this.passwordGateway = passwordGateway;
        this.tokenGateway = tokenGateway;
        this.authenticatedUserGateway = authenticatedUserGateway;
    }

    @Operation(summary = "Login", description = "Autentica usuário e retorna um JWT para usar nas rotas protegidas.")
    @SecurityRequirements
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Login realizado com sucesso",
                    content = @Content(schema = @Schema(implementation = LoginResponse.class))
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Erro de validação",
                    content = @Content(
                            schema = @Schema(implementation = ProblemDetail.class),
                            examples = @ExampleObject(value = SwaggerExamples.PROBLEM_400_VALIDACAO)
                    )
            ),
            @ApiResponse(
                    responseCode = "401",
                    description = "Credenciais inválidas",
                    content = @Content(
                            schema = @Schema(implementation = ProblemDetail.class),
                            examples = @ExampleObject(value = SwaggerExamples.PROBLEM_401)
                    )
            )
    })
    @PostMapping(
            path = "/login",
            consumes = "application/json",
            produces = "application/json"
    )
    public ResponseEntity<LoginResponse> login(@RequestBody @Valid LoginRequest request) {
        var controller = AuthController.create(
                authGateway,
                passwordGateway,
                tokenGateway,
                authenticatedUserGateway
        );
        return ResponseEntity.ok(controller.login(request));
    }

    @Operation(summary = "Retorna dados do usuário autenticado")
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Dados do usuário autenticado retornados com sucesso",
                    content = @Content(
                            schema = @Schema(implementation = AuthenticatedUserResponse.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "401",
                    description = "Usuário não autenticado",
                    content = @Content(
                            schema = @Schema(implementation = ProblemDetail.class),
                            examples = @ExampleObject(value = SwaggerExamples.PROBLEM_401)
                    )
            )
    })
    @GetMapping("/me")
    public ResponseEntity<AuthenticatedUserResponse> me() {
        var controller = AuthController.create(
                authGateway,
                passwordGateway,
                tokenGateway,
                authenticatedUserGateway
        );
        return ResponseEntity.ok(controller.me());
    }
}
