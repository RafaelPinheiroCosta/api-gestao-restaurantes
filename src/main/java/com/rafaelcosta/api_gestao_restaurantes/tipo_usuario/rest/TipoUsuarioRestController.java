package com.rafaelcosta.api_gestao_restaurantes.tipo_usuario.rest;

import com.rafaelcosta.api_gestao_restaurantes.shared.interface_ui.swagger.SwaggerExamples;
import com.rafaelcosta.api_gestao_restaurantes.tipo_usuario.controller.TipoUsuarioController;
import com.rafaelcosta.api_gestao_restaurantes.tipo_usuario.gateway.ITipoUsuarioGateway;
import com.rafaelcosta.api_gestao_restaurantes.tipo_usuario.rest.dto.request.AtualizarTipoUsuarioRequest;
import com.rafaelcosta.api_gestao_restaurantes.tipo_usuario.rest.dto.request.CadastrarTipoUsuarioRequest;
import com.rafaelcosta.api_gestao_restaurantes.tipo_usuario.rest.dto.response.TipoUsuarioResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/tipos-usuario")
public class TipoUsuarioRestController {
    private final ITipoUsuarioGateway tipoUsuarioGateway;

    public TipoUsuarioRestController(ITipoUsuarioGateway tipoUsuarioGateway) {
        this.tipoUsuarioGateway = tipoUsuarioGateway;
    }

    private TipoUsuarioController controller() {
        return TipoUsuarioController.create(tipoUsuarioGateway);
    }

    @Operation(summary = "Cadastra um tipo de usuário")
    @ApiResponses({
            @ApiResponse(
                    responseCode = "201",
                    description = "Tipo de usuário cadastrado com sucesso",
                    content = @Content(
                            schema = @Schema(implementation = TipoUsuarioResponse.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "409",
                    description = "Tipo de usuário já cadastrado",
                    content = @Content(
                            schema = @Schema(implementation = ProblemDetail.class),
                            examples = @ExampleObject(value = SwaggerExamples.PROBLEM_409)
                    )
            )
    })
    @PreAuthorize("hasRole('DONO_RESTAURANTE')")
    @PostMapping
    public ResponseEntity<TipoUsuarioResponse> cadastrar(@RequestBody @Valid CadastrarTipoUsuarioRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(controller().cadastrar(request));
    }

    @Operation(summary = "Busca tipo de usuário por id")
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Tipo de usuário encontrado",
                    content = @Content(
                            schema = @Schema(implementation = TipoUsuarioResponse.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Tipo de usuário não encontrado",
                    content = @Content(
                            schema = @Schema(implementation = ProblemDetail.class),
                            examples = @ExampleObject(value = SwaggerExamples.PROBLEM_404)
                    )
            )
    })
    @PreAuthorize("isAuthenticated()")
    @GetMapping("/{id}")
    public ResponseEntity<TipoUsuarioResponse> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(controller().buscarPorId(id));
    }

    @Operation(summary = "Lista tipos de usuário")
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Tipos listados com sucesso"
            )
    })
    @PreAuthorize("isAuthenticated()")
    @GetMapping
    public ResponseEntity<List<TipoUsuarioResponse>> listarTodos() {
        return ResponseEntity.ok(controller().listarTodos());
    }

    @Operation(summary = "Atualiza tipo de usuário")
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Tipo de usuário atualizado com sucesso",
                    content = @Content(
                            schema = @Schema(implementation = TipoUsuarioResponse.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Tipo de usuário não encontrado",
                    content = @Content(schema = @Schema(implementation = ProblemDetail.class),
                            examples = @ExampleObject(value = SwaggerExamples.PROBLEM_404))),
            @ApiResponse(
                    responseCode = "409",
                    description = "Tipo de usuário já cadastrado",
                    content = @Content(
                            schema = @Schema(implementation = ProblemDetail.class),
                            examples = @ExampleObject(value = SwaggerExamples.PROBLEM_409)
                    )
            )
    })
    @PreAuthorize("hasRole('DONO_RESTAURANTE')")
    @PutMapping("/{id}")
    public ResponseEntity<TipoUsuarioResponse> atualizar(
            @PathVariable Long id,
            @RequestBody @Valid AtualizarTipoUsuarioRequest request
    ) {
        return ResponseEntity.ok(controller().atualizar(id, request));
    }

    @Operation(summary = "Exclui tipo de usuário")
    @ApiResponses({
            @ApiResponse(
                    responseCode = "204",
                    description = "Tipo de usuário excluído com sucesso"
            ), @ApiResponse(
                    responseCode = "409",
            description = "Tipo de usuário em uso",
            content = @Content(
                    schema = @Schema(implementation = ProblemDetail.class),
                    examples = @ExampleObject(value = SwaggerExamples.PROBLEM_409
                    )
            )
    )
    })
    @PreAuthorize("hasRole('DONO_RESTAURANTE')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        controller().excluir(id);
        return ResponseEntity.noContent().build();
    }
}
