package com.rafaelcosta.api_gestao_restaurantes.usuario.rest;

import com.rafaelcosta.api_gestao_restaurantes.auth.gateway.IAuthenticatedUserGateway;
import com.rafaelcosta.api_gestao_restaurantes.infrastructure.gateway.IPasswordHashGateway;
import com.rafaelcosta.api_gestao_restaurantes.shared.interface_ui.swagger.SwaggerExamples;
import com.rafaelcosta.api_gestao_restaurantes.usuario.controller.UsuarioController;
import com.rafaelcosta.api_gestao_restaurantes.usuario.gateway.IUsuarioGateway;
import com.rafaelcosta.api_gestao_restaurantes.usuario.rest.dto.request.AlterarSenhaRequest;
import com.rafaelcosta.api_gestao_restaurantes.usuario.rest.dto.request.AtualizarUsuarioRequest;
import com.rafaelcosta.api_gestao_restaurantes.usuario.rest.dto.request.CadastrarUsuarioRequest;
import com.rafaelcosta.api_gestao_restaurantes.usuario.rest.dto.request.SalvarEnderecoUsuarioRequest;
import com.rafaelcosta.api_gestao_restaurantes.usuario.rest.dto.response.UsuarioResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirements;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@AllArgsConstructor
@RequestMapping("/api/v1/usuarios")
public class UsuarioRestController {
    private final IUsuarioGateway usuarioGateway;
    private final IPasswordHashGateway passwordHashGateway;
    private final IAuthenticatedUserGateway authenticatedUserGateway;

    private UsuarioController controller() {
        return UsuarioController.create(
                usuarioGateway,
                passwordHashGateway,
                authenticatedUserGateway
        );
    }

    @Operation(summary = "Cadastra um novo usuário")
    @SecurityRequirements
    @ApiResponses({
            @ApiResponse(
                    responseCode = "201",
                    description = "Usuário cadastrado com sucesso",
                    content = @Content(
                            schema = @Schema(implementation = UsuarioResponse.class)
                    )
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
                    responseCode = "409",
                    description = "Email ou login já cadastrado",
                    content = @Content(
                            schema = @Schema(implementation = ProblemDetail.class),
                            examples = @ExampleObject(value = SwaggerExamples.PROBLEM_409)
                    )
            )
    })
    @PostMapping
    public ResponseEntity<UsuarioResponse> cadastrar(
            @RequestBody @Valid CadastrarUsuarioRequest request
    ) {
        return ResponseEntity.status(HttpStatus.CREATED).body(controller().cadastrar(request)); }

    @Operation(summary = "Busca usuário por id")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Usuário encontrado", content = @Content(schema = @Schema(implementation = UsuarioResponse.class))),
            @ApiResponse(responseCode = "401", description = "Não autenticado", content = @Content(schema = @Schema(implementation = ProblemDetail.class), examples = @ExampleObject(value = SwaggerExamples.PROBLEM_401))),
            @ApiResponse(responseCode = "404", description = "Usuário não encontrado", content = @Content(schema = @Schema(implementation = ProblemDetail.class), examples = @ExampleObject(value = SwaggerExamples.PROBLEM_404)))
    })
    @PreAuthorize("isAuthenticated()")
    @GetMapping("/{id}")
    public ResponseEntity<UsuarioResponse> buscarPorId(@PathVariable UUID id) { return ResponseEntity.ok(controller().buscarPorId(id)); }

    @Operation(summary = "Lista todos os usuários")
    @ApiResponses({@ApiResponse(responseCode = "200", description = "Usuários listados com sucesso")})
    @PreAuthorize("hasRole('DONO_RESTAURANTE')")
    @GetMapping
    public ResponseEntity<List<UsuarioResponse>> listarTodos() { return ResponseEntity.ok(controller().listarTodos()); }

    @Operation(summary = "Busca usuários por nome")
    @ApiResponses({@ApiResponse(responseCode = "200", description = "Usuários encontrados com sucesso")})
    @PreAuthorize("hasRole('DONO_RESTAURANTE')")
    @GetMapping("/busca")
    public ResponseEntity<List<UsuarioResponse>> buscarPorNome(@RequestParam String nome) { return ResponseEntity.ok(controller().buscarPorNome(nome)); }

    @Operation(summary = "Atualiza usuário")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Usuário atualizado com sucesso", content = @Content(schema = @Schema(implementation = UsuarioResponse.class))),
            @ApiResponse(responseCode = "403", description = "Sem permissão para atualizar", content = @Content(schema = @Schema(implementation = ProblemDetail.class), examples = @ExampleObject(value = SwaggerExamples.PROBLEM_403))),
            @ApiResponse(responseCode = "404", description = "Usuário não encontrado", content = @Content(schema = @Schema(implementation = ProblemDetail.class), examples = @ExampleObject(value = SwaggerExamples.PROBLEM_404))),
            @ApiResponse(responseCode = "409", description = "Email ou login já cadastrado", content = @Content(schema = @Schema(implementation = ProblemDetail.class), examples = @ExampleObject(value = SwaggerExamples.PROBLEM_409)))
    })
    @PreAuthorize("isAuthenticated()")
    @PutMapping("/{id}")
    public ResponseEntity<UsuarioResponse> atualizar(@PathVariable UUID id, @RequestBody @Valid AtualizarUsuarioRequest request) { return ResponseEntity.ok(controller().atualizar(id, request)); }

    @Operation(summary = "Altera senha do usuário")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Senha alterada com sucesso", content = @Content(schema = @Schema(implementation = UsuarioResponse.class))),
            @ApiResponse(responseCode = "403", description = "Sem permissão para alterar a senha", content = @Content(schema = @Schema(implementation = ProblemDetail.class), examples = @ExampleObject(value = SwaggerExamples.PROBLEM_403))),
            @ApiResponse(responseCode = "404", description = "Usuário não encontrado", content = @Content(schema = @Schema(implementation = ProblemDetail.class), examples = @ExampleObject(value = SwaggerExamples.PROBLEM_404)))
    })
    @PreAuthorize("isAuthenticated()")
    @PatchMapping("/{id}/senha")
    public ResponseEntity<UsuarioResponse> alterarSenha(@PathVariable UUID id, @RequestBody @Valid AlterarSenhaRequest request) { return ResponseEntity.ok(controller().alterarSenha(id, request)); }

    @Operation(summary = "Adiciona ou atualiza o endereço do usuário")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Endereço salvo com sucesso", content = @Content(schema = @Schema(implementation = UsuarioResponse.class))),
            @ApiResponse(responseCode = "403", description = "Sem permissão para alterar o endereço", content = @Content(schema = @Schema(implementation = ProblemDetail.class), examples = @ExampleObject(value = SwaggerExamples.PROBLEM_403))),
            @ApiResponse(responseCode = "404", description = "Usuário não encontrado", content = @Content(schema = @Schema(implementation = ProblemDetail.class), examples = @ExampleObject(value = SwaggerExamples.PROBLEM_404)))
    })
    @PreAuthorize("isAuthenticated()")
    @PutMapping("/{id}/endereco")
    public ResponseEntity<UsuarioResponse> salvarEndereco(@PathVariable UUID id, @RequestBody @Valid SalvarEnderecoUsuarioRequest request) { return ResponseEntity.ok(controller().salvarEndereco(id, request)); }

    @Operation(summary = "Exclui usuário")
    @ApiResponses({@ApiResponse(responseCode = "204", description = "Usuário excluído com sucesso")})
    @PreAuthorize("isAuthenticated()")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable UUID id) { controller().excluir(id); return ResponseEntity.noContent().build(); }
}
